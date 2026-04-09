SELECT m.mno, m.contenue, r.reaction
FROM messages m
JOIN reaction r ON m.mno = r.mno
WHERE r.uno = 2;
