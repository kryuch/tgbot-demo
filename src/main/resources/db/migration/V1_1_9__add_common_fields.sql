alter table responce add column updated_at TIMESTAMP WITHOUT TIME ZONE default NOW();
alter table feedback add column updated_at TIMESTAMP WITHOUT TIME ZONE default NOW();
alter table users add column updated_at TIMESTAMP WITHOUT TIME ZONE default NOW();
alter table news add column updated_at TIMESTAMP WITHOUT TIME ZONE default NOW();
alter table vacancy add column updated_at TIMESTAMP WITHOUT TIME ZONE default NOW();
alter table responce add column actual boolean default true;
alter table feedback add column actual boolean default true;
alter table users add column actual boolean default true;
alter table news add column actual boolean default true;