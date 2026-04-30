package edu.icet.ecom.service;

import edu.icet.ecom.dto.CreateNoteRequestDto;
import edu.icet.ecom.dto.NoteResponseDto;

import java.util.List;

public interface NoteService {
    NoteResponseDto createNote(CreateNoteRequestDto request);
    NoteResponseDto getNoteById(String id);
    List<NoteResponseDto> getAllNotes();
    NoteResponseDto updateNote(String id, CreateNoteRequestDto request);
    void deleteNote(String id);
}

