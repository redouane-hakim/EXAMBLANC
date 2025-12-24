package ma.xproce.exam.dao.repositories;

import ma.xproce.exam.dao.entities.Conference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConferenceRepository extends JpaRepository<Conference, Long> {
}