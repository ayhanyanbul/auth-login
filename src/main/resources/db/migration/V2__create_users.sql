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