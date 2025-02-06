-- liquibase formatted sql
--changeset Nazrul:002-add-foreign-key-constraint

-- Add foreign key constraints for visitor table
ALTER TABLE visitor
    ADD CONSTRAINT fk_visitor_organization
        FOREIGN KEY (visitor_organization_id)
            REFERENCES visitor_organization(organization_id)
            ON DELETE CASCADE;

-- Add foreign key constraints for visit table
ALTER TABLE visit
    ADD CONSTRAINT fk_visitor
        FOREIGN KEY (visitor_id)
            REFERENCES visitor(visitor_id)
            ON DELETE CASCADE;

ALTER TABLE visit
    ADD CONSTRAINT fk_visit_organization
        FOREIGN KEY (visitor_organization_id)
            REFERENCES visitor_organization(organization_id)
            ON DELETE CASCADE;

ALTER TABLE visit
    ADD CONSTRAINT fk_visitor_host
        FOREIGN KEY (visitor_host)
            REFERENCES employee(employee_id)
            ON DELETE CASCADE;


ALTER TABLE employee
    ADD CONSTRAINT uq_employee_email
        UNIQUE (employee_email);
