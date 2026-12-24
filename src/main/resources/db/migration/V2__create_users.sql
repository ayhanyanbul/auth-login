create table users (
   id uuid primary key,
   username varchar(50) not null unique,
   first_name varchar(100) not null,
   last_name varchar(100) not null,
   email varchar(255) not null unique,
   password_hash varchar(100) not null,
   role varchar(20) not null,
   enabled boolean not null default true,
   created_at timestamptz not null
);