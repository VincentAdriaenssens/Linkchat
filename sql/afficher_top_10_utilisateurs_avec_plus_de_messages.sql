SELECT u.uno, u.nom, u.prenom, COUNT(m.mno) AS nb_messages
FROM users u
JOIN messages m ON u.uno = m.uno
GROUP BY u.uno, u.nom, u.prenom
ORDER BY nb_messages DESC
LIMIT 10;
