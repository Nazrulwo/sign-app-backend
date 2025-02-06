-- liquibase formatted sql
-- changeset Nazrul:016-add-visitor-columns-to-visitor-table

ALTER TABLE visitor
    ADD COLUMN visitor_first_name VARCHAR(255);

ALTER TABLE visitor
    ADD COLUMN visitor_last_name VARCHAR(255);

ALTER TABLE visitor
    ADD COLUMN visitor_organization_name VARCHAR(255);

ALTER TABLE visitor
    ADD COLUMN visitor_phone_number VARCHAR(20);

ALTER TABLE visitor
    ADD COLUMN visitor_host_id INT;
