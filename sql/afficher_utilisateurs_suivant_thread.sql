SELECT u.uno, u.nom, u.prenom
FROM suivre s
JOIN users u ON s.uno = u.uno
WHERE s.tno = 1;