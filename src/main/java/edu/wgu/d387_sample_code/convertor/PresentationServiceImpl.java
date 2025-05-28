package edu.wgu.d387_sample_code.convertor;

import edu.wgu.d387_sample_code.entity.Presentation;
import edu.wgu.d387_sample_code.repository.PresentationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PresentationServiceImpl implements PresentationService {
    private PresentationRepository presentationRepository;
    @Autowired
    private PresentationRepository repo;

    @Override
    public Presentation findById(long theId) {
        Optional<Presentation> result = repo.findById(theId);
        return result.orElse(null);
    }

    @Override
    public List<Presentation> findAll() {

        return repo.findAll();
    }

    @Override
    public Presentation findThisMonth(long id) {
        LocalDateTime startOfMonth = LocalDate.now().withDayOfMonth(1).atStartOfDay();
        LocalDateTime endOfMonth = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth()).atTime(23, 59);

        return (Presentation) presentationRepository.findAll().stream()
                .filter(p -> {
                    LocalDateTime date = p.getPresentationDateTime();
                    return date != null && !date.isBefore(startOfMonth) && !date.isAfter(endOfMonth);
                })
                .collect(Collectors.toList());
    }

}
