ALTER TABLE manufacturers
    ADD COLUMN created_by uuid not null references users(id);
    
ALTER TABLE user_product_expiries
    REMOVE COLUMN created_by;

ALTER TABLE user_product_wishlist
    REMOVE COLUMN created_by;