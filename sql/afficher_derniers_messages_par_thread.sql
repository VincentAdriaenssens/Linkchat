SELECT m.mno, m.contenue, m.datecreation, u.nom, u.prenom
FROM messages m
JOIN users u ON m.uno = u.uno
WHERE m.tno = 1 -- ID du thread
ORDER BY m.datecreation DESC
LIMIT 5;
