create extension if not exists "uuid-ossp";

create table families (
	id uuid primary key,
	name varchar not null,
	code varchar not null unique
);

create table users (
	id uuid primary key,
	first_name varchar not null,
	last_name varchar not null,
	username varchar not null unique,
	email varchar not null unique,
	password varchar(256) not null,
	family_id uuid references families(id)
);

create table manufacturers (
	id uuid primary key,
	name varchar not null unique
);

create table products (
	id uuid primary key,
	name varchar not null,
	description varchar not null,
	image_url varchar,
	manufacturer_id uuid not null references manufacturers(id)
);

create table user_product_expiries (
	id uuid primary key,
	product_id uuid not null references products(id),
	user_id uuid not null references users(id),
	expiry_date date not null
);

create table user_product_wishlist (
	id uuid primary key,
	product_id uuid not null references products(id),
	user_id uuid not null references users(id),
	quantity int not null
);