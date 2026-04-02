package com.skillexchange.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skillexchange.model.Connection;

public interface ConnectionRepository extends JpaRepository<Connection, Long> {
}