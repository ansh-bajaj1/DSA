# Write your MySQL query statement below
select a.unique_id,e.name
from employees e
left join 
EmployeeUNI a
on e.id=a.id;