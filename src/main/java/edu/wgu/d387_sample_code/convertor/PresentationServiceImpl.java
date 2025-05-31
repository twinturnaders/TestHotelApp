package edu.wgu.d387_sample_code.convertor;

import edu.wgu.d387_sample_code.entity.Presentation;
import edu.wgu.d387_sample_code.repository.PresentationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PresentationServiceImpl implements PresentationService {

    private final PresentationRepository repo;
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Autowired
    public PresentationServiceImpl(PresentationRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<String> getAllPresentationTimes() {
        return repo.findAll().stream()
                .map(p -> {

                    String ldtString = p.getPresentationDateTime().format(FORMATTER);

                    String converted = timeZoneHelper.convertPresentationTime(ldtString);

                    return p.getTitle() + " → " + converted;
                })
                .collect(Collectors.toList());
    }


    @Override
    public Presentation findById(Long Id) {
        return repo.findById(Id).orElse(null);
    }
}