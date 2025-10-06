package com.Integartion.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.Integartion.Model.Sign;

@Repository
public interface SignRepository extends JpaRepository<Sign, Integer> {

	@Query("SELECT s FROM Sign s WHERE s.email_id = :email_id AND s.pass = :pass")
	Sign getByEmailAndPassword(String email_id, String pass);

	// Optional<Sign> findByEmailId(String emailId);

}
