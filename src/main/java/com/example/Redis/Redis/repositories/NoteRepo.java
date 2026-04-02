package com.example.Redis.Redis.repositories;

import com.example.Redis.Redis.entities.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepo extends JpaRepository<Note,String> {


}
