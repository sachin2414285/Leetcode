# Write your MySQL query statement below
Select e.name As Employee
from  Employee e JOIN  Employee m
ON e.managerID = m.ID
WHERE e.salary > m.salary;