package repository;

import src.Note;
import java.util.List;

public interface NoteRepository {
    Note saveNote(Note note);
    List<Note> getAllNotes();
    void removeNote(String name);
}