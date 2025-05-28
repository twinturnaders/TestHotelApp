package edu.wgu.d387_sample_code.convertor;

import edu.wgu.d387_sample_code.entity.Presentation;

import java.util.List;

public interface PresentationService {

    public Presentation findById(long theId);
    public List<Presentation> findAll();

    Presentation findThisMonth(long id);
}
