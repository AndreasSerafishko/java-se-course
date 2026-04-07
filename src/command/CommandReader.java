package command;

import repository.NoteRepository;
import src.Note;

public class CommandReader {

    private final NoteRepository noteRepository;

    public CommandReader(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    /**
     * Обработчик команд:
     * - create note <name> <text...>
     * - notes
     * - remove note <name>
     */
    public CommandType readCommand(String command) {
        if (command.startsWith("create note")) {
            return createNote(command);
        } else if (command.equals("notes") || command.startsWith("notes")) {
            return viewAllNotes();
        } else if (command.startsWith("remove note")) {
            return removeNote(command);
        } else if (command.equals("exit")) {
            return CommandType.EXIT;
        }
        return CommandType.UNDEFINED;
    }

    private CommandType createNote(String command) {
        String[] words = command.split(" ", 4); // Разделяем максимум на 4 части

        if (words.length < 4) {
            System.out.println("Invalid format. Use: create note <name> <text>");
            return CommandType.UNDEFINED;
        }

        String noteName = words[2].trim();
        String noteText = words[3].trim();
        String author = auth.Authentification.getCurrentUser(); // Берем автора из аутентификации

        if (author == null) {
            author = "anonymous";
        }

        Note note = new Note(noteName, noteText, author);
        noteRepository.saveNote(note);
        System.out.println("✓ Заметка '" + noteName + "' создана.");
        return CommandType.CREATE_NOTE;
    }

    private CommandType viewAllNotes() {
        var notes = noteRepository.getAllNotes();
        if (notes.isEmpty()) {
            System.out.println("📭 Заметок нет.");
        } else {
            System.out.println("\n📋 Список заметок:");
            for (var note : notes) {
                System.out.printf("• %s (автор: %s)%n", note.getName(), note.getAuthor());
            }
        }
        return CommandType.WRITE_ALL_NOTES;
    }

    private CommandType removeNote(String command) {
        String[] words = command.split(" ", 3);
        if (words.length < 3) {
            System.out.println("Invalid format. Use: remove note <name>");
            return CommandType.UNDEFINED;
        }
        String noteName = words[2].trim();
        noteRepository.removeNote(noteName);
        System.out.println("✓ Заметка '" + noteName + "' удалена.");
        return CommandType.DELETE_NOTE;
    }
}