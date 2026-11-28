-- Links each user to their internal-auth account.
ALTER TABLE users
    ADD COLUMN internal_auth_id VARCHAR(255);

CREATE UNIQUE INDEX idx_users_internal_auth_id
    ON users (internal_auth_id);
