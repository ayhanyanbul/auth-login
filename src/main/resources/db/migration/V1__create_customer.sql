create table customer (
  id uuid primary key,
  national_id varchar(11) not null unique,
  first_name varchar(100) not null,
  last_name varchar(100) not null,
  email varchar(255) not null unique,
  phone varchar(20),
  birth_date date not null,
  status varchar(20) not null,
  created_at timestamptz not null
);