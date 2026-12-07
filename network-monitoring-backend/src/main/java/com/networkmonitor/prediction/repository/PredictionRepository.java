
package com.networkmonitor.prediction.repository;

import com.networkmonitor.prediction.entity.OutagePrediction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
@Repository
public interface PredictionRepository
        extends JpaRepository<OutagePrediction, Long> {

    Optional<OutagePrediction> findByNetworkMetricId(Long networkMetricId);

    @Query("""
    SELECT p FROM OutagePrediction p
    JOIN FETCH p.networkMetric
    """)
    List<OutagePrediction> findAllWithNetworkMetric();
}
