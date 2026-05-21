package br.com.fiap.projectdiamond.bookclub.tools;

import br.com.fiap.projectdiamond.bookclub.model.ClubMeeting;
import br.com.fiap.projectdiamond.bookclub.repository.ClubMeetingRepository;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class BookClubTools {

    private final ClubMeetingRepository clubMeetingRepository;

    public BookClubTools(ClubMeetingRepository clubMeetingRepository) {
        this.clubMeetingRepository = clubMeetingRepository;
    }

    @Tool(description = "Informa qual é o próximo encontro do clube: data/hora, local e assunto.")
    public String getNextMeeting() {
        List<ClubMeeting> meetings = clubMeetingRepository.findByMeetingDateAfterOrderByMeetingDateAsc(LocalDateTime.now());

        return meetings.stream()
                .filter(m -> m.getMeetingDate() != null)
                .min(Comparator.comparing(ClubMeeting::getMeetingDate))
                .map(m -> "Próximo encontro: %s | %s | %s"
                        .formatted(
                                m.getMeetingDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm", java.util.Locale.forLanguageTag("pt-BR"))),
                                m.getLocation(),
                                m.getTopic()
                        ))
                .orElse("Ainda não temos um próximo encontro cadastrado.");
    }

    @Tool(description = "Lista os próximos encontros cadastrados, em ordem de data.")
    public String getUpcomingMeetings() {
        List<ClubMeeting> meetings = clubMeetingRepository.findByMeetingDateAfterOrderByMeetingDateAsc(LocalDateTime.now());

        if (meetings.isEmpty()) {
            return "Não há encontros futuros cadastrados.";
        }

        return meetings.stream()
                .map(m -> "%s - %s - %s"
                        .formatted(
                                m.getMeetingDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", java.util.Locale.forLanguageTag("pt-BR"))),
                                m.getLocation(),
                                m.getTopic()
                        ))
                .collect(Collectors.joining("\n"));
    }

    @Tool(description = "Procura encontros pelo assunto/tema e retorna data e local.")
    public String searchMeetingsByTopic(String query) {
        List<ClubMeeting> meetings = clubMeetingRepository.searchByTopic(query);

        if (meetings.isEmpty()) {
            return "Não encontrei encontros com algo parecido com: " + query;
        }

        return meetings.stream()
                .map(m -> "%s - %s - %s"
                        .formatted(
                                m.getMeetingDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", java.util.Locale.forLanguageTag("pt-BR"))),
                                m.getLocation(),
                                m.getTopic()
                        ))
                .collect(Collectors.joining("\n"));
    }
}
