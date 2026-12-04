-- Upgrade databases created before entrant withdrawal tracking was added.
ALTER TABLE entrant ADD COLUMN IF NOT EXISTS withdrawn BOOLEAN NOT NULL DEFAULT FALSE;

-- Upgrade existing tournaments for the bracket and group-play format.
-- Older Hibernate versions created native H2 enums that reject newer game types.
ALTER TABLE tournament ALTER COLUMN game_type SET DATA TYPE VARCHAR(255);
ALTER TABLE tournament ADD COLUMN IF NOT EXISTS tournament_format VARCHAR(255) NOT NULL DEFAULT 'KNOCKOUT';
ALTER TABLE tournament ADD COLUMN IF NOT EXISTS group_count INTEGER NOT NULL DEFAULT 2;
ALTER TABLE tournament ADD COLUMN IF NOT EXISTS qualifiers_per_group INTEGER NOT NULL DEFAULT 1;
ALTER TABLE entrant ADD COLUMN IF NOT EXISTS group_number INTEGER NOT NULL DEFAULT 0;
