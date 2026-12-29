# Write your MySQL query statement below
SELECT c.name as Customers FROM customers c
LEFT JOIN orders o on c.id=o.customerId
WHERE o.id IS NULL