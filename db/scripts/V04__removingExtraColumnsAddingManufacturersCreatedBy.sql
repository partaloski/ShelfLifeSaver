ALTER TABLE manufacturers
    ADD COLUMN created_by uuid not null references users(id);
    
ALTER TABLE user_product_expiries
    DROP COLUMN created_by;

ALTER TABLE user_product_wishlist
    DROP COLUMN created_by;