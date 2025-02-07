-- liquibase formatted sql
-- changeset Shibli:019-alter-employee-pin-varchar

ALTER TABLE employee
    ALTER COLUMN employee_pin TYPE VARCHAR;
