-- Musteri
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

-- Kullanici, rol ve yetki
create table users (
   id uuid primary key,
   username varchar(50) not null unique,
   first_name varchar(100) not null,
   last_name varchar(100) not null,
   email varchar(255) not null unique,
   password_hash varchar(100) not null,
   enabled boolean not null default true,
   created_at timestamptz not null
);

create table roles (
    id uuid primary key default gen_random_uuid(),
    name varchar(100) not null unique
);

create table permissions (
    id uuid primary key default gen_random_uuid(),
    name varchar(100) not null unique
);

create table role_permissions (
    role_id uuid not null references roles,
    permission_id uuid not null references permissions,
    primary key (role_id, permission_id)
);

create table user_roles (
    user_id uuid not null references users,
    role_id uuid not null references roles,
    primary key (user_id, role_id)
);

-- Hesap
create table account (
    id uuid primary key,
    customer_id uuid not null references customer,
    iban varchar(26) not null unique,
    currency varchar(3) not null,
    balance numeric(19,4) not null default 0 check (balance >= 0),
    status varchar(20) not null,
    version bigint not null default 0,
    created_at timestamptz not null
);

create index idx_account_customer_id on account (customer_id);

-- Para transferi
create table transfer (
  id uuid primary key,
  idempotency_key varchar(64) not null unique,
  from_account_id uuid not null references account,
  to_account_id uuid not null references account,
  amount numeric(19,4) not null check (amount > 0),
  currency varchar(3) not null,
  description varchar(255),
  created_by varchar(50) not null,
  created_at timestamptz not null,
  check (from_account_id <> to_account_id)
);

-- Hesap hareketleri
create table account_transaction (
    id uuid primary key,
    account_id uuid not null references account,
    transfer_id uuid references transfer,
    type varchar(20) not null,
    amount numeric(19,4) not null check (amount > 0),
    balance_after numeric(19,4) not null,
    description varchar(255),
    created_by varchar(50) not null,
    created_at timestamptz not null
);

create index idx_account_transaction_account_id on account_transaction (account_id, created_at);
