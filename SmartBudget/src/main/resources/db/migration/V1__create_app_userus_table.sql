create table app_users (
    id bigserial primary key,
    email varchar(255) not null unique,
    password_hash varchar(255) not null,
    first_name varchar(50) not null,
    created_at timestamp with time zone not null default now()
);