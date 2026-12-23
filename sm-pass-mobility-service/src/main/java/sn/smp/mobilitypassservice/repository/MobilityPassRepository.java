package sn.smp.mobilitypassservice.repository;

import sn.smp.mobilitypassservice.entity.*;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MobilityPassRepository extends JpaRepository<MobilityPass, Long> {
    boolean existsByUserIdAndPassTypeAndStatusAndExpirationDateGreaterThanEqual(
            Long userId, PassType passType, PassStatus status, LocalDate date);
}
