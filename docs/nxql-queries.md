# NXQL queries

Replace `acme` and `SampleDocument` with your own names. Without a condition, a query also returns versions, trashed
documents and proxies: the first example leaves them out.

```sql
-- The live documents of a type, the last changed first
SELECT * FROM SampleDocument
WHERE ecm:isVersion = 0 AND ecm:isTrashed = 0 AND ecm:isProxy = 0
ORDER BY dc:modified DESC

-- Everything under a folder
SELECT * FROM Document
WHERE ecm:path STARTSWITH '/default-domain/workspaces/acme/' AND ecm:isTrashed = 0

-- The documents a user created since a date
SELECT * FROM Document
WHERE dc:creator = 'jdoe' AND dc:created >= DATE '2026-01-01' AND ecm:isVersion = 0

-- One value of a list
SELECT * FROM Document
WHERE dc:contributors = 'jdoe'

-- The documents in a state of their life cycle
SELECT * FROM Document
WHERE ecm:currentLifeCycleState = 'project' AND ecm:isVersion = 0

-- Full-text search
SELECT * FROM Document
WHERE ecm:fulltext = 'contract' AND ecm:isTrashed = 0

-- Only the ids and titles: lighter than whole documents
SELECT ecm:uuid, dc:title FROM SampleDocument
WHERE ecm:isVersion = 0
```

## What makes a query slow

- `LIKE '%text'`: a pattern that starts with a wildcard reads every row.
- `STARTSWITH` on another field than `ecm:path`.
- A sort on a list or on a complex property.
- A query in a loop: one request to the database for each turn.
- A full-text search on the database when a search index is there.

More in [Why is an NXQL query slow?](https://stratum.odzalasapp.fr/docs/slow-nxql-query.html)

## With the plugin

Pro: the **NXQL** tab runs a query on the active server, with completion of your types and fields, and **Explain** says
where it runs and what it costs or forgets.
