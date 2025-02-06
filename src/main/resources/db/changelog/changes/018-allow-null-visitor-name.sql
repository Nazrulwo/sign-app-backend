-- liquibase formatted sql
-- changeset Nazrul:018-allow-null-visitor-name

ALTER TABLE visitor
    ALTER COLUMN visitor_name DROP NOT NULL;
