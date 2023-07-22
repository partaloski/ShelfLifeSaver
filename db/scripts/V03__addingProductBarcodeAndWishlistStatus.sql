UPDATE TABLE products
    ADD COLUMN barcode varchar not null unique,
    ADD COLUMN created_by uuid not null references users(user_id);

UPDATE TABLE user_product_expiries
    ADD COLUMN created_by uuid not null references users(user_id);

UPDATE TABLE user_product_wishlist
    ADD COLUMN status not null varchar default 'ACTIVE',
    ADD COLUMN created_by uuid not null references users(user_id);