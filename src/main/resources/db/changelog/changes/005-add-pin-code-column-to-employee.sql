-- liquibase formatted sql
-- changeset Nazrul:005-add-pin-code-column-to-employee

ALTER TABLE employee
    ADD COLUMN employee_pin VARCHAR(4);
