-- liquibase formatted sql
--changeset Nazrul:003-change-checklist-image-column-type

alter table softcode_sign_schema.checklists
drop column check_list_image;

alter table softcode_sign_schema.checklists
add column check_list_image_blob bytea;

