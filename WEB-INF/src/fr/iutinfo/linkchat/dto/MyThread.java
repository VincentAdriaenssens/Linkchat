package fr.iutinfo.linkchat.dto;

import java.time.LocalDate;

public record MyThread(int tno, String nom, String description, LocalDate dateCreation, int uno, boolean priver, String keyThread) {}
