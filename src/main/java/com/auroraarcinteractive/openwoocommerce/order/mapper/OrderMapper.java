package com.auroraarcinteractive.openwoocommerce.order.mapper;

import com.auroraarcinteractive.openwoocommerce.order.domain.Order;
import com.auroraarcinteractive.openwoocommerce.order.domain.OrderItem;
import com.auroraarcinteractive.openwoocommerce.order.domain.OrderStatus;
import com.auroraarcinteractive.openwoocommerce.order.dto.OrderCreateRequest;
import com.auroraarcinteractive.openwoocommerce.order.dto.OrderDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    default Order toEntity(OrderCreateRequest req) {
        Order order = Order.builder()
            .customerId(req.customerId())
            .status(OrderStatus.PENDING)
            .subtotal(req.subtotal())
            .tax(req.tax())
            .shippingCost(req.shippingCost())
            .total(req.total())
            .build();
        if (req.items() != null) {
            for (OrderCreateRequest.Item i : req.items()) {
                OrderItem item = OrderItem.builder()
                    .order(order)
                    .productId(i.productId())
                    .productName(i.productName())
                    .quantity(i.quantity())
                    .price(i.price())
                    .build();
                order.getItems().add(item);
            }
        }
        return order;
    }

    default OrderDto toDto(Order order) {
        List<OrderDto.OrderItemDto> items = order.getItems().stream().map(i -> new OrderDto.OrderItemDto(
            i.getId(), i.getProductId(), i.getProductName(), i.getQuantity(), i.getPrice()
        )).toList();
        return new OrderDto(
            order.getId(),
            order.getCustomerId(),
            order.getStatus(),
            order.getSubtotal(),
            order.getTax(),
            order.getShippingCost(),
            order.getTotal(),
            order.getCreatedAt(),
            order.getUpdatedAt(),
            items
        );
    }

    List<OrderDto> toDtoList(List<Order> orders);
}





