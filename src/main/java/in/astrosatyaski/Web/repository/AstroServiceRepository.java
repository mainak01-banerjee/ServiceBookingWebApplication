package in.astrosatyaski.Web.repository;

import in.astrosatyaski.Web.module.AstroService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AstroServiceRepository extends JpaRepository<AstroService, Long> {
}
