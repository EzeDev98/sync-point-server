-- Adds the wallet's public key used to verify offline transfer signatures.
ALTER TABLE wallets
    ADD COLUMN signing_public_key VARCHAR(512);
