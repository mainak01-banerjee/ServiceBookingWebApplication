package in.astrosatyaski.Web.services;

import in.astrosatyaski.Web.module.AstroService;
import in.astrosatyaski.Web.repository.AstroServiceRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@AllArgsConstructor
public class AstroServiceService {
    private AstroServiceRepository astroServiceRepository;

    public List<AstroService> findAll() {
        return astroServiceRepository.findAll();
    }

    public void save(AstroService astroService) {
        astroServiceRepository.save(astroService);
    }

    public AstroService findById(long id) {
        return astroServiceRepository.findById(id).orElse(null);
    }

    public void deleteById(long id) {
        astroServiceRepository.deleteById(id);
    }


}
