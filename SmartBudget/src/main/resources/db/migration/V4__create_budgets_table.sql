create table budgets (
    id bigserial primary key,
    category_id bigint not null references categories(id),
    year integer not null,
    month integer not null,
    limit_amount numeric(12, 2) not null,
    created_at timestamp with time zone not null,
    unique (category_id, year, month)
);