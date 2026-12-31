# Write your MySQL query statement below
SELECT b.unique_id,a.name FROM employees a LEFT JOIN employeeUNI b
ON a.id=b.id 