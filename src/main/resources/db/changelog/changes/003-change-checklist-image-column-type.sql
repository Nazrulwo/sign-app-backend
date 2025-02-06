-- liquibase formatted sql
--changeset Nazrul:003-change-checklist-image-column-type

alter table checklists
drop column check_list_image;

alter table checklists
add column check_list_image_blob bytea;

