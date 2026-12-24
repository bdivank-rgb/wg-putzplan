package com.divank.wgputzplan.repository;

import com.divank.wgputzplan.entity.PushSubscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PushSubscriptionRepository extends JpaRepository<PushSubscription,Long>{
    List<PushSubscription> findByFlatmateId(Long flatmateId);
    Optional<PushSubscription> findByEndpoint(String endpoint);
    void deleteByEndpoint(String endpoint);

}
