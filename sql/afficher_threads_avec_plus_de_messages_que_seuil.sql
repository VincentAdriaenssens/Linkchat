SELECT t.tno, t.nomthread, COUNT(m.mno) AS nb_messages
FROM thread t
JOIN messages m ON t.tno = m.tno
GROUP BY t.tno, t.nomthread
HAVING COUNT(m.mno) > 10;
