package in.utility.repo;

 
import org.springframework.data.jpa.repository.JpaRepository;

import in.utility.entity.ContactEntity;

public interface ContactRepository extends JpaRepository<ContactEntity, Long> {

	boolean existsByEmailIdAndStatusFalse(String emailId);

}

