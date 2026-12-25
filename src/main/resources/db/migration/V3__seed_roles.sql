insert into permissions (name) values ('CUSTOMER_VIEW'), ('CUSTOMER_MODERATE'), ('USER_VIEW'), ('USER_MODERATE');
insert into roles (name) values ('ROLE_ADMIN'), ('ROLE_SUBE');
insert into role_permissions (role_id, permission_id)
select r.id, p.id from roles r, permissions p where r.name = 'ROLE_ADMIN';
insert into role_permissions (role_id, permission_id)
select r.id, p.id from roles r, permissions p
where r.name = 'ROLE_SUBE' and p.name like 'CUSTOMER_%';