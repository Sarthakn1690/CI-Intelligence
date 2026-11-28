ALTER TABLE ci_runs
ADD COLUMN logs_text TEXT,
ADD COLUMN diff_text TEXT,
ADD COLUMN changed_files_text TEXT;