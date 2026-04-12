-- liquibase formatted sql

--changeset ivan:1
create table notification_task (
    id_notification serial primary key,
    date date not null,
    time time not null,
    description text,
    chat_id text not  null
    );
--changeset  ivan:2
alter table notification_task add execution boolean default false;
--changeset ivan:3
alter table notification_task alter column id_notification type bigint
--changeset ivan:4
alter table notification_task alter column date type text;
alter table notification_task alter column time type text;
--changeset ivan:5
alter table notification_task add  username  text
--changeset ivan:6
alter table notification_task add date_time timestamp not null;
alter table notification_task alter column chat_id type bigint using (chat_id::bigint);
--changeset ivan:7
alter table notification_task drop chat_id;
alter table notification_task add chat_id bigint;

