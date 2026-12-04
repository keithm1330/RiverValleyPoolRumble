-- Upgrade databases created before entrant withdrawal tracking was added.
ALTER TABLE entrant ADD COLUMN IF NOT EXISTS withdrawn BOOLEAN NOT NULL DEFAULT FALSE;
