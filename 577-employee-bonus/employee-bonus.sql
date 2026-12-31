# Write your MySQL query statement below
SELECT a.name,b.bonus FROM employee a LEFT JOIN bonus b 
ON a.empid=b.empid 
WHERE b.bonus<1000 OR isnull(b.bonus)

