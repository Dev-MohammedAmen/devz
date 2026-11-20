-- Keep the oldest report (lowest id) for each reporter + target triple so the
-- migration is safe even when the client-side check previously let duplicates through.
DELETE FROM "Report" a
USING "Report" b
WHERE a.id > b.id
  AND a.reporter_id = b.reporter_id
  AND a.reported_type = b.reported_type
  AND a.reported_id = b.reported_id;

CREATE UNIQUE INDEX IF NOT EXISTS idx_report_reporter_target
  ON "Report" (reporter_id, reported_type, reported_id);
