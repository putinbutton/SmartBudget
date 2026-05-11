create table categories(
    id bigserial primary key,
    name varchar(80) not null unique
);