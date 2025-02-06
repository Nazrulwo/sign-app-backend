-- liquibase formatted sql
-- changeset Nazrul:014-add-employee-first-name-column-to-employee

ALTER TABLE employee
    ADD COLUMN employee_first_name VARCHAR(255);
