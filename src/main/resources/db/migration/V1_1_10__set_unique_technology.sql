WITH vars AS (
    SELECT name, MIN(id) AS mid, COUNT(*) AS c
    FROM technologies
    GROUP BY name
    HAVING COUNT(*) > 1
)
UPDATE vacancy
SET technology_id = v.newid
    FROM (
    SELECT t.id AS oldid, vars.mid AS newid
    FROM technologies t
    JOIN vars ON t.name = vars.name AND t.id != vars.mid
) AS v
WHERE vacancy.technology_id = v.oldid;


delete from technologies where id in (
    WITH vars as (
        SELECT name, MIN(id) as mid, COUNT(*) as c FROM technologies GROUP BY name having  COUNT(*)>1
    )
    select t.id as oldid from technologies t JOIN vars on t.name=vars.name and t.id!=vars.mid
    );



ALTER TABLE technologies ADD UNIQUE (name);
