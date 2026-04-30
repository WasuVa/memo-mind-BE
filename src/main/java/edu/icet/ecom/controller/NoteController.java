package edu.icet.ecom.controller;

import edu.icet.ecom.dto.CreateNoteRequestDto;
import edu.icet.ecom.dto.NoteResponseDto;
import edu.icet.ecom.service.NoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@Tag(name = "Notes", description = "REST APIs for Note Management (CRUD operations)")
public class NoteController {
    private final NoteService noteService;

    /**
     * Create a new note
     * @param request CreateNoteRequestDto containing title and content
     * @return ResponseEntity with created note and 201 status
     */
    @PostMapping
    @Operation(summary = "Create a new note", description = "Creates a new note with the provided title and content")
    public ResponseEntity<NoteResponseDto> createNote(@Valid @RequestBody CreateNoteRequestDto request) {
        NoteResponseDto note = noteService.createNote(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(note);
    }

    /**
     * Get all notes
     * @return ResponseEntity with list of all notes
     */
    @GetMapping
    @Operation(summary = "Get all notes", description = "Retrieves a list of all notes in the database")
    public ResponseEntity<List<NoteResponseDto>> getAllNotes() {
        List<NoteResponseDto> notes = noteService.getAllNotes();
        return ResponseEntity.ok(notes);
    }

    /**
     * Get a note by ID
     * @param id The note ID
     * @return ResponseEntity with the note
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get note by ID", description = "Retrieves a specific note by its ID")
    public ResponseEntity<NoteResponseDto> getNoteById(
            @Parameter(description = "Note ID") @PathVariable String id) {
        NoteResponseDto note = noteService.getNoteById(id);
        return ResponseEntity.ok(note);
    }

    /**
     * Update a note
     * @param id The note ID
     * @param request CreateNoteRequestDto with updated title and content
     * @return ResponseEntity with updated note
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update a note", description = "Updates an existing note with new title and content")
    public ResponseEntity<NoteResponseDto> updateNote(
            @Parameter(description = "Note ID") @PathVariable String id,
            @Valid @RequestBody CreateNoteRequestDto request) {
        NoteResponseDto note = noteService.updateNote(id, request);
        return ResponseEntity.ok(note);
    }

    /**
     * Delete a note
     * @param id The note ID
     * @return ResponseEntity with 204 status (No Content)
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a note", description = "Deletes a note by its ID")
    public ResponseEntity<Void> deleteNote(
            @Parameter(description = "Note ID") @PathVariable String id) {
        noteService.deleteNote(id);
        return ResponseEntity.noContent().build();
    }
}


