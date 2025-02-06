-- liquibase formatted sql
-- changeset Nazrul:006-add-logout-time-column-to-employee

ALTER TABLE employee
    ADD COLUMN employee_logout_time TIMESTAMP;
