package com.example.Redis.Redis.Service;

import com.example.Redis.Redis.entities.Note;
import com.example.Redis.Redis.repositories.NoteRepo;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;



@Service
public class NoteService {

    private NoteRepo noteRepo;

    public NoteService(NoteRepo noteRepo) {
        this.noteRepo = noteRepo;
    }


    @CachePut(value = "notes", key ="#note.id")
    public Note createNote(Note note){
        note.setId(UUID.randomUUID().toString());
        return noteRepo.save(note);
    }

    public List<Note> getAll(){
        return  noteRepo.findAll();

    }

    //Here value is name of redis and key is primary key
    @Cacheable(value = "notes",key ="#noteId")
  public  Note getById(String noteId){
        return  noteRepo.findById(noteId).orElseThrow(()-> new RuntimeException("id not found"));

 }

 public Note updateNote(String noteId, Note note){

        Note note1 = noteRepo.findById(noteId).orElseThrow(()-> new RuntimeException("id not found"));

        note1.setTitle(note.getTitle());
        note1.setContent(note.getContent());
        note1.setLive(note.isLive());

       return noteRepo.save(note1);
    }
    @CacheEvict(value = "notes", key = "#noteId")
 public void deleteById(String noteId){
     Note note1 = noteRepo.findById(noteId).orElseThrow(()-> new RuntimeException("id not found"));
     noteRepo.deleteById(noteId);

 }


}
