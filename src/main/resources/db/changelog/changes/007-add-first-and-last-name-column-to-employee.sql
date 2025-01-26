-- liquibase formatted sql
-- changeset Nazrul:007-rename-and-add-columns-to-employee

-- Rename column employee_name to first_name
ALTER TABLE softcode_sign_schema.employee
    RENAME COLUMN employee_name TO first_name;

-- Add new column last_name
ALTER TABLE softcode_sign_schema.employee
    ADD COLUMN last_name VARCHAR(255);
