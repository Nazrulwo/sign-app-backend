-- liquibase formatted sql
-- changeset Nazrul:004-add-active-column-to-visitor

ALTER TABLE visitor
    ADD COLUMN active BOOLEAN NOT NULL DEFAULT TRUE;
