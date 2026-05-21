package br.com.fiap.projectdiamond.bookclub.dto;

import java.util.List;

public record BookRecommendation(
        String book,
        String reason,
        Integer intensity,
        List<String> talkingPoints
) {
}
