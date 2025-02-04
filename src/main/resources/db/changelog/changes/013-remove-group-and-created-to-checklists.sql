-- liquibase formatted sql
-- changeset Nazrul:013-remove-group-and-created-to-checklists

-- Remove column group_by_name and created_by
ALTER TABLE checklists DROP COLUMN group_by_name;
ALTER TABLE checklists DROP COLUMN created_by;