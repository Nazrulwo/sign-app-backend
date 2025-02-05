-- liquibase formatted sql
-- changeset Nazrul:012-alter-visit-organizaiton-to-optional

-- Alter column organization to optional
ALTER TABLE IF EXISTS softcode_sign_schema.visit
    ALTER COLUMN visitor_organization_id DROP NOT NULL;