package com.auroraarcinteractive.openwoocommerce.order.service;

import com.auroraarcinteractive.openwoocommerce.common.events.OrderCompletedEvent;
import com.auroraarcinteractive.openwoocommerce.common.events.OrderCreatedEvent;
import com.auroraarcinteractive.openwoocommerce.common.events.OrderRefundedEvent;
import com.auroraarcinteractive.openwoocommerce.common.exceptions.ResourceNotFoundException;
import com.auroraarcinteractive.openwoocommerce.order.domain.Order;
import com.auroraarcinteractive.openwoocommerce.order.domain.OrderItem;
import com.auroraarcinteractive.openwoocommerce.order.domain.OrderStatus;
import com.auroraarcinteractive.openwoocommerce.order.domain.Refund;
import com.auroraarcinteractive.openwoocommerce.order.dto.OrderCreateRequest;
import com.auroraarcinteractive.openwoocommerce.order.dto.OrderDto;
import com.auroraarcinteractive.openwoocommerce.order.dto.RefundRequest;
import com.auroraarcinteractive.openwoocommerce.order.mapper.OrderMapper;
import com.auroraarcinteractive.openwoocommerce.order.repository.OrderRepository;
import com.auroraarcinteractive.openwoocommerce.order.repository.RefundRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;
    private final RefundRepository refundRepository;
    private final OrderMapper orderMapper;
    private final ApplicationEventPublisher eventPublisher;

    public Page<OrderDto> findAll(OrderStatus status, Pageable pageable) {
        Page<Order> page = status != null ? orderRepository.findByStatus(status, pageable) : orderRepository.findAll(pageable);
        return page.map(orderMapper::toDto);
    }

    public OrderDto findById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
        return orderMapper.toDto(order);
    }

    @Transactional
    public OrderDto create(OrderCreateRequest request) {
        Order order = orderMapper.toEntity(request);
        Order saved = orderRepository.save(order);
        eventPublisher.publishEvent(new OrderCreatedEvent(
            saved.getId(),
            saved.getCustomerId(),
            saved.getStatus().name(),
            saved.getTotal(),
            saved.getCreatedAt(),
            saved.getItems().stream().map(i -> new OrderCreatedEvent.OrderItemDto(i.getProductId(), i.getProductName(), i.getQuantity(), i.getPrice())).toList()
        ));
        log.info("Order created: {}", saved.getId());
        return orderMapper.toDto(saved);
    }

    @Transactional
    public void complete(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
        if (order.getStatus() == OrderStatus.COMPLETED) return;
        order.setStatus(OrderStatus.COMPLETED);
        orderRepository.save(order);
        List<OrderCompletedEvent.OrderItemDto> items = order.getItems().stream()
            .map(i -> new OrderCompletedEvent.OrderItemDto(i.getProductId(), i.getQuantity()))
            .toList();
        eventPublisher.publishEvent(new OrderCompletedEvent(order.getId(), order.getCustomerId(), order.getTotal(), items));
        log.info("Order completed: {}", id);
    }

    @Transactional
    public void refund(Long id, RefundRequest request) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
        // Save refund record
        Refund refund = Refund.builder()
            .order(order)
            .amount(request.amount())
            .reason(request.reason())
            .createdAt(LocalDateTime.now())
            .build();
        refundRepository.save(refund);
        order.setStatus(OrderStatus.REFUNDED);
        orderRepository.save(order);
        List<OrderRefundedEvent.OrderItemDto> items = order.getItems().stream()
            .map(i -> new OrderRefundedEvent.OrderItemDto(i.getProductId(), i.getQuantity()))
            .toList();
        eventPublisher.publishEvent(new OrderRefundedEvent(order.getId(), request.amount(), request.reason(), items));
        log.info("Order refunded: {} - {}", id, request.amount());
    }
}





