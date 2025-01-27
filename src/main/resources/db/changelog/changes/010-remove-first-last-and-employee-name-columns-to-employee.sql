-- liquibase formatted sql
-- changeset Nazrul:010-remove-first-last-and-employee-name-columns

-- Remove column first_name
ALTER TABLE softcode_sign_schema.employee
    DROP COLUMN first_name;

-- Remove column last_name
ALTER TABLE softcode_sign_schema.employee
    DROP COLUMN last_name;

-- Remove column employee_name
ALTER TABLE softcode_sign_schema.employee
    DROP COLUMN employee_name;
