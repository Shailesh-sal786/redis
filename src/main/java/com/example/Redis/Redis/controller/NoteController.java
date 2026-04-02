package com.example.Redis.Redis.controller;


import com.example.Redis.Redis.Service.NoteService;
import com.example.Redis.Redis.entities.Note;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;


    @PostMapping
    public ResponseEntity<Note> create(@RequestBody Note note){
        Note note2 =noteService.createNote(note);
        return  new ResponseEntity<>(note2,HttpStatus.CREATED);
    }

    @GetMapping("/{noteId}")
    public ResponseEntity<Note> getSingle(@RequestBody Note note){
        Note note2 =noteService.createNote(note);
        return  new ResponseEntity(note2,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Note>> getAll(@PathVariable String noteId){
        return ResponseEntity.ok(noteService.getAll());

    }
    @DeleteMapping
    public void deleteById(@PathVariable String noteId){

        noteService.deleteById(noteId);

    }
}
