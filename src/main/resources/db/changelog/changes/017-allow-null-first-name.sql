-- liquibase formatted sql
-- changeset Nazrul:017-allow-null-first-name

ALTER TABLE employee
    ALTER COLUMN first_name DROP NOT NULL;
