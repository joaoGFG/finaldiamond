package br.com.fiap.projectdiamond.bookclub.repository;

import br.com.fiap.projectdiamond.bookclub.model.ClubMeeting;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClubMeetingRepository extends JpaRepository<ClubMeeting, Long> {

    List<ClubMeeting> findByMeetingDateAfterOrderByMeetingDateAsc(LocalDateTime dateTime);

    @Query("""
        select m
        from ClubMeeting m
        where lower(m.topic) like lower(concat('%', :query, '%'))
        order by m.meetingDate asc
    """)
    List<ClubMeeting> searchByTopic(String query);
}
