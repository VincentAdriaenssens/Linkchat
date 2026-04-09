package fr.iutinfo.linkchat.dto;

import java.time.LocalDate;

public record User (int uno, String nom, String prenom, String mail, LocalDate datenaise, String pseudo, String mdp) {}