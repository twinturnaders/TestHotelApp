
package edu.wgu.d387_sample_code.convertor;

import edu.wgu.d387_sample_code.entity.Presentation;
import java.util.List;

public interface PresentationService {

    List<String> getAllPresentationTimes();


    Presentation findById(Long Id);
}
