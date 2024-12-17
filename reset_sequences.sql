DO $$
BEGIN
   -- Réinitialiser la séquence transaction_ref_seq à 1
   IF EXISTS (SELECT 1 FROM pg_class WHERE relkind = 'S' AND relname = 'transaction_ref_seq') THEN
       EXECUTE 'ALTER SEQUENCE transaction_ref_seq RESTART WITH 1;';
   END IF;

   -- Réinitialiser la séquence repatriation_ref_seq à 1
   IF EXISTS (SELECT 1 FROM pg_class WHERE relkind = 'S' AND relname = 'repatriation_ref_seq') THEN
       EXECUTE 'ALTER SEQUENCE repatriation_ref_seq RESTART WITH 1;';
   END IF;

   -- Réinitialiser la séquence transaction_url_ref_seq à 1
   IF EXISTS (SELECT 1 FROM pg_class WHERE relkind = 'S' AND relname = 'transaction_url_ref_seq') THEN
       EXECUTE 'ALTER SEQUENCE transaction_url_ref_seq RESTART WITH 1;';
   END IF;
END $$;x    