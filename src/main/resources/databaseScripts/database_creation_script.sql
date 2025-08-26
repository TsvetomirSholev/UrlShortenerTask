create table url_mapping(
id bigserial primary key,
code varchar unique not null,
short_code varchar unique not null,
original_url varchar not null,
creation_date timestamp not null,
expiration_date timestamp not null
)