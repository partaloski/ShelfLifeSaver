ALTER TABLE user_product_wishlist
    ADD CONSTRAINT chk_status CHECK (status = 'ACTIVE' or status = 'EXPIRED');