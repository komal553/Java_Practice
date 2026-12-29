CREATE DATABASE School;
USE School;

CREATE TABLE test_runs(
id INT,
TEST_NAME VARCHAR(50),
MODULE VARCHAR(30),
STATUS VARCHAR(30),
DURATION_MS INT,
RUN_DATE  DATETIME
);
SELECT * FROM test_runs;
INSERT INTO test_runs
(id, TEST_NAME, MODULE, STATUS, DURATION_MS, RUN_DATE)
VALUES
(1, 'Login Test', 'Authentication', 'PASS', 1200, '2026-12-20'),
(2, 'Signup Test', 'Authentication', 'PASS', 1500, '2026-12-20'),
(3, 'Payment Test', 'Payment', 'FAIL', 2500, '2026-12-21'),
(4, 'Logout Test', 'Authentication', 'PASS', 800, '2026-12-21'),
(5, 'Search Test', 'Search', 'PASS', 1800, '2026-12-22'),
(6, 'Filter Test', 'Search', 'FAIL', 2200, '2026-12-22'),
(7, 'Order Test', 'Orders', 'PASS', 3000, '2026-12-23'),
(8, 'Cancel Order Test', 'Orders', 'SKIPPED', 0, '2026-12-23'),
(9, 'Refund Test', 'Payment', 'PASS', 2700, '2026-12-24'),
(10, 'Profile Test', 'User Profile', 'PASS', 1100, '2026-12-24');
SELECT * FROM test_runs;

-- list all the status fail
SELECT * FROM test_runs
WHERE status='FAIL'
ORDER BY RUN_DATe DESC;
-- test in case
SELECT * FROM test_runs
WHERE MODULE IN('login', 'cart')
AND duration_ms>2000;

SELECT * FROM test_runs
WHERE test_name LIKE 'Login%';

SELECT test_name
FROM test_runs;

SELECT * FROM test_runs
ORDER BY duration_ms DESC
LIMIT 3;


SET SQL_SAFE_UPDATES = 0;

UPDATE test_runs
SET status = 'PASS'
WHERE id = 4;

SET SQL_SAFE_UPDATES = 1;
SELECT * FROM test_runs;
