SELECT * FROM users;

SELECT * FROM departments;

SELECT * FROM employees;

SELECT
    e.employee_id,
    e.first_name,
    d.department_name
FROM employees e
         JOIN departments d
              ON e.department_id=d.department_id;