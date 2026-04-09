SELECT m.mno, m.contenue, m.datecreation, t.nomthread
FROM messages m
JOIN thread t ON m.tno = t.tno
WHERE m.uno = 2;
