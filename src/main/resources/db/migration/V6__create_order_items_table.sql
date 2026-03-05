CREATE TABLE order_items (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT,
    product_id BIGINT,
    quantity INTEGER,
    price NUMERIC(10,2),

    CONSTRAINT fk_order
    FOREIGN KEY (order_id)
    REFERENCES orders(id),

    CONSTRAINT fk_product
    FOREIGN KEY (product_id)
    REFERENCES products(id)
);