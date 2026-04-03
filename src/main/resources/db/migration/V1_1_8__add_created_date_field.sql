alter table responce add column created_at TIMESTAMP WITHOUT TIME ZONE default NOW();
alter table news add column created_at TIMESTAMP WITHOUT TIME ZONE default NOW();
alter table news add column published_at TIMESTAMP WITHOUT TIME ZONE default NOW();
alter table users add column created_at TIMESTAMP WITHOUT TIME ZONE default NOW();
alter table feedback  add column created_at TIMESTAMP WITHOUT TIME ZONE default NOW();
alter table vacancy  add column created_at TIMESTAMP WITHOUT TIME ZONE default NOW();
ALTER TABLE news ALTER COLUMN text SET DATA type text;
ALTER TABLE vacancy ALTER COLUMN text SET DATA type text;
