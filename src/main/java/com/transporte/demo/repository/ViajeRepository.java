
package com.transporte.demo.repository;

import com.transporte.demo.model.Viaje;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ViajeRepository extends MongoRepository<Viaje, String> {
}
