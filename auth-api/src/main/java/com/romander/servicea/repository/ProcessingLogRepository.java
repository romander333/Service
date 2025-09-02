package com.romander.servicea.repository;

import com.romander.servicea.model.ProcessingLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessingLogRepository extends JpaRepository<ProcessingLog, Long> {
}
