-- liquibase formatted sql
-- changeset Nazrul:015-add-employee-last-name-column-to-employee

ALTER TABLE employee
    ADD COLUMN employee_last_name VARCHAR(255);
