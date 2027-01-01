# Write your MySQL query statement below
SELECT id, COUNT(*) as num
from(
    SELECT accepter_id as id
    from RequestAccepted
    UNION ALL
    SELECT requester_id as id
    from RequestAccepted
) as friends
GROUP BY id
ORDER BY num DESC
LIMIT 1