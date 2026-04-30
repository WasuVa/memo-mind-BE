package edu.icet.ecom.repository;

import edu.icet.ecom.entity.NoteEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NoteRepository extends MongoRepository<NoteEntity, String> {
    List<NoteEntity> findByUserId(String userId);
    Optional<NoteEntity> findByIdAndUserId(String id, String userId);
    boolean existsById(String id);
}

