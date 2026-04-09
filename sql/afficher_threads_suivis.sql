SELECT t.tno, t.nomthread
FROM suivre s
JOIN thread t ON s.tno = t.tno
WHERE s.uno = 2;