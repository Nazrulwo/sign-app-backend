-- liquibase formatted sql
-- changeset Shibli:020-employee-soft-delete
ALTER TABLE employee
    ADD COLUMN deleted_at TIMESTAMP;

ALTER TABLE employee DROP CONSTRAINT uq_employee_email;

CREATE UNIQUE INDEX uq_employee_email
    ON employee (employee_email, deleted_at);