package br.com.fiap.projectdiamond.bookclub.service;

import br.com.fiap.projectdiamond.bookclub.model.ClubMeeting;
import br.com.fiap.projectdiamond.bookclub.repository.ClubMeetingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClubMeetingService {

    private final ClubMeetingRepository clubMeetingRepository;

    @Transactional(readOnly = true)
    public Page<ClubMeeting> findAll(Pageable pageable) {
        return clubMeetingRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public ClubMeeting findById(Long id) {
        return clubMeetingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Encontro não encontrado com id: " + id));
    }

    @Transactional(readOnly = true)
    public List<ClubMeeting> findUpcoming() {
        return clubMeetingRepository.findByMeetingDateAfterOrderByMeetingDateAsc(LocalDateTime.now());
    }

    @Transactional(readOnly = true)
    public List<ClubMeeting> searchByTopic(String topic) {
        return clubMeetingRepository.searchByTopic(topic);
    }

    @Transactional
    public ClubMeeting create(String topic, String location, LocalDateTime meetingDate) {
        ClubMeeting meeting = new ClubMeeting();
        meeting.setTopic(topic);
        meeting.setLocation(location);
        meeting.setMeetingDate(meetingDate);
        
        return clubMeetingRepository.save(meeting);
    }

    @Transactional
    public ClubMeeting update(Long id, String topic, String location, LocalDateTime meetingDate) {
        ClubMeeting meeting = findById(id);
        
        meeting.setTopic(topic);
        meeting.setLocation(location);
        meeting.setMeetingDate(meetingDate);
        
        return clubMeetingRepository.save(meeting);
    }

    @Transactional
    public void delete(Long id) {
        if (!clubMeetingRepository.existsById(id)) {
            throw new RuntimeException("Encontro não encontrado com id: " + id);
        }
        clubMeetingRepository.deleteById(id);
    }
}
