package repository.impl;

import repository.NoteRepository;
import src.Note;

import java.util.LinkedList;
import java.util.List;

public class NoteRepositoryImpl implements NoteRepository {

    private static final List<Note> NOTES = new LinkedList<>();

    @Override
    public Note saveNote(Note note) {
        NOTES.add(note);
        return note; // ✅ Возвращаем сохранённую заметку
    }

    @Override
    public List<Note> getAllNotes() {
        return new LinkedList<>(NOTES); // ✅ Возвращаем копию, чтобы инкапсуляция не нарушалась
    }

    @Override
    public void removeNote(String name) {
        NOTES.removeIf(note -> note.getName().equals(name));
    }
}