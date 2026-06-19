--Employee Id with Salary greater than his manager
select e.id from Emp e
    join Emp m on e.managerId=m.id where e.sal > m.sal;

select e.id from Emp e
    where e.sal > (select m.sal from Emp m where m.id=e.managedId);

--Nth Highest Salary
SELECT DISTINCT Salary
FROM Employee
ORDER BY Salary DESC
OFFSET N-1 ROWS
FETCH FIRST 1 ROW ONLY;
