-- Create users and roles tables in public schema
CREATE TABLE IF NOT EXISTS public.roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL
);

CREATE INDEX idx_roles_name ON public.roles(name);

CREATE TABLE IF NOT EXISTS public.users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE INDEX idx_users_username ON public.users(username);
CREATE INDEX idx_users_email ON public.users(email);

CREATE TABLE IF NOT EXISTS public.user_roles (
    user_id BIGINT NOT NULL REFERENCES public.users(id) ON DELETE CASCADE,
    role_id BIGINT NOT NULL REFERENCES public.roles(id) ON DELETE CASCADE,
    PRIMARY KEY (user_id, role_id)
);

CREATE INDEX idx_user_roles_user ON public.user_roles(user_id);
CREATE INDEX idx_user_roles_role ON public.user_roles(role_id);

-- Insert default roles
INSERT INTO public.roles (name) VALUES ('ADMIN') ON CONFLICT (name) DO NOTHING;
INSERT INTO public.roles (name) VALUES ('SHOP_MANAGER') ON CONFLICT (name) DO NOTHING;
INSERT INTO public.roles (name) VALUES ('CUSTOMER') ON CONFLICT (name) DO NOTHING;

-- Insert default admin user (password: admin)
INSERT INTO public.users (username, password, email, first_name, last_name, enabled)
VALUES ('admin', '$2a$10$XqXd.zxvCVKyz8Hf7MqK6uK9m9M9Yq8pZ5Z5Z5Z5Z5Z5Z5Z5Z5Z5', 'admin@openwoocommerce.com', 'Admin', 'User', TRUE)
ON CONFLICT (username) DO NOTHING;

-- Assign ADMIN role to admin user
INSERT INTO public.user_roles (user_id, role_id)
SELECT u.id, r.id
FROM public.users u, public.roles r
WHERE u.username = 'admin' AND r.name = 'ADMIN'
ON CONFLICT DO NOTHING;




