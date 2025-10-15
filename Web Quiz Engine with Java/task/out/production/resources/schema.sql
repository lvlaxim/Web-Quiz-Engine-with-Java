create table if not exists users(
    username varchar(50) not null primary key,
    password varchar(100) not null,
    enabled boolean not null
);

create table if not exists authorities (
    username varchar(50) not null,
    authority varchar(50) not null,
    constraint fk_auth_users foreign key(username) references users(username),
    constraint pk_auth primary key (username, authority)
);

create index if not exists ix_auth_username on authorities (username);