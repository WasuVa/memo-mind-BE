package edu.icet.ecom.service.impl;

import edu.icet.ecom.dto.CreateNoteRequestDto;
import edu.icet.ecom.dto.NoteResponseDto;
import edu.icet.ecom.entity.NoteEntity;
import edu.icet.ecom.exception.NoteNotFoundException;
import edu.icet.ecom.repository.NoteRepository;
import edu.icet.ecom.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {
    private final NoteRepository noteRepository;

    @Override
    public NoteResponseDto createNote(CreateNoteRequestDto request) {
        NoteEntity note = new NoteEntity();
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setCreatedAt(LocalDateTime.now());
        note.setUpdatedAt(LocalDateTime.now());

        NoteEntity savedNote = noteRepository.save(note);
        return mapToResponseDto(savedNote);
    }

    @Override
    public NoteResponseDto getNoteById(String id) {
        NoteEntity note = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException("Note with id " + id + " not found"));
        return mapToResponseDto(note);
    }

    @Override
    public List<NoteResponseDto> getAllNotes() {
        List<NoteEntity> notes = noteRepository.findAll();
        return notes.stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public NoteResponseDto updateNote(String id, CreateNoteRequestDto request) {
        NoteEntity note = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException("Note with id " + id + " not found"));

        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setUpdatedAt(LocalDateTime.now());

        NoteEntity updatedNote = noteRepository.save(note);
        return mapToResponseDto(updatedNote);
    }

    @Override
    public void deleteNote(String id) {
        if (!noteRepository.existsById(id)) {
            throw new NoteNotFoundException("Note with id " + id + " not found");
        }
        noteRepository.deleteById(id);
    }

    private NoteResponseDto mapToResponseDto(NoteEntity note) {
        NoteResponseDto dto = new NoteResponseDto();
        dto.setId(note.getId());
        dto.setTitle(note.getTitle());
        dto.setContent(note.getContent());
        dto.setCreatedAt(note.getCreatedAt());
        dto.setUpdatedAt(note.getUpdatedAt());
        return dto;
    }
}

