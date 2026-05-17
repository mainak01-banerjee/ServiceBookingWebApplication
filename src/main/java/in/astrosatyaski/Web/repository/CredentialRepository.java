package in.astrosatyaski.Web.repository;

import in.astrosatyaski.Web.module.Credentials;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CredentialRepository extends JpaRepository<Credentials, Integer> {


  Optional<Credentials> findByUsername(String username);
}
