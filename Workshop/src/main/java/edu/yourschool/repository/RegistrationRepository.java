package edu.yourschool.repository;

import edu.yourschool.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    boolean existsByUserIdAndWorkshopId(Long userId, Long workshopId);
}