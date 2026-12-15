ALTER TABLE person
    ADD COLUMN card_code VARCHAR(36) NULL DEFAULT NULL AFTER dni,
    ADD CONSTRAINT uk_person_card_code UNIQUE (card_code);