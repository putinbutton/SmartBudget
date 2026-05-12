create table transactions (
    id bigserial primary key,
    type varchar(20) not null,
    amount numeric(12, 2) not null,
    description varchar(255),
    transaction_date date not null,
    category_id bigint not null references categories(id),
    created_at timestamp with time zone not null
);