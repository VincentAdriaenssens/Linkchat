package fr.iutinfo.linkchat.dto;

import java.time.LocalDateTime;

public record Message(int mno, int uno, int tno, String contenue, LocalDateTime dateCreation, LocalDateTime dateFin, String image) {}
