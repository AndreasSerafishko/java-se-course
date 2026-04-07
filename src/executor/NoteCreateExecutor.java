package executor;

import command.CommandType;
import repository.NoteRepository;
import src.Note;

public class NoteCreateExecutor implements Executor {

    private final NoteRepository noteRepository;

    public NoteCreateExecutor(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Override
    public int execute(String command) {
        // Ожидаемый формат: create note <name> <text...>
        String[] words = command.split(" ", 4);

        if (words.length < 4) {
            System.out.println("Invalid format. Use: create note <name> <text>");
            return -1;
        }

        String noteName = words[2].trim();
        String noteText = words[3].trim();
        String author = auth.Authentification.getCurrentUser();
        if (author == null) author = "anonymous";

        try {
            Note newNote = new Note(noteName, noteText, author);
            noteRepository.saveNote(newNote);
            System.out.println("✓ Note '" + noteName + "' created successfully.");
            return 0;
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating note: " + e.getMessage());
            return -1;
        }
    }
}