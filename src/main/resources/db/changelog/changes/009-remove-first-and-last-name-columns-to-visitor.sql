-- liquibase formatted sql
-- changeset Nazrul:009-remove-first-and-last-name-columns

-- Remove column visitor_first_name
ALTER TABLE visitor
    DROP COLUMN first_name;

-- Remove column visitor_last_name
ALTER TABLE visitor
    DROP COLUMN last_name;
