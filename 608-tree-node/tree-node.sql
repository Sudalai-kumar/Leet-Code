# Write your MySQL query statement below
SELECT id,
    CASE 
        WHEN p_id IS null THEN 'Root'
        WHEN EXISTS(
            SELECT 1 
            FROM tree c
            WHERE c.p_id=p.id
        )THEN 'Inner'
        ELSE 'Leaf'
    END AS type
FROM tree p