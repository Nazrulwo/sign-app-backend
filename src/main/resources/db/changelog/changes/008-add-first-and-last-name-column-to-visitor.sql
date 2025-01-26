-- liquibase formatted sql
-- changeset Nazrul:008-create-and-remove-columns-in-visitor

-- Add new column first_name
ALTER TABLE softcode_sign_schema.visitor
    ADD COLUMN visitor_first_name VARCHAR(255);

-- Add new column last_name
ALTER TABLE softcode_sign_schema.visitor
    ADD COLUMN visitor_last_name VARCHAR(255);

-- Remove column visitor_name
ALTER TABLE softcode_sign_schema.visitor
    DROP COLUMN visitor_name;