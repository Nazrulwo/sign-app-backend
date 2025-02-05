-- liquibase formatted sql
-- changeset Nazrul:011-alter-visitor-organizaiton-and-email-to-optional

-- Alter column organization to optional
ALTER TABLE IF EXISTS softcode_sign_schema.visitor
    ALTER COLUMN visitor_organization_id DROP NOT NULL;

-- Alter column email to optional
ALTER TABLE IF EXISTS softcode_sign_schema.visitor
    ALTER COLUMN visitor_email DROP NOT NULL;