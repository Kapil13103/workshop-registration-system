package edu.yourschool.repository;

import edu.yourschool.entity.Registration;
import edu.yourschool.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    boolean existsByUserIdAndWorkshopId(Long userId, Long workshopId);

    List<Registration> findByUser(User user);
}