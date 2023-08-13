ALTER TABLE manufacturers
    ADD COLUMN created_at timestamp not null default NOW();

ALTER TABLE user_product_expiries
    ADD COLUMN created_at timestamp not null default NOW();

ALTER TABLE user_product_wishlist
    ADD COLUMN created_at timestamp not null default NOW();
