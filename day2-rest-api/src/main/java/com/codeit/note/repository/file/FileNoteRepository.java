package com.codeit.note.repository.file;

import com.codeit.note.config.NoteRepositoryProperties;
import com.codeit.note.domain.Note;
import com.codeit.note.repository.NoteRepository;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

// note.repository.type이 file일 때만 이 구현체를 등록합니다.
@ConditionalOnProperty(name = "note.repository.type", havingValue = "file")
@Repository
@RequiredArgsConstructor
public class FileNoteRepository implements NoteRepository {

    private final NoteRepositoryProperties properties;
    private Path directory;

    // 의존성 주입이 끝난 뒤 한 번 호출됩니다. 저장 폴더가 없으면 만듭니다.
    @PostConstruct
    void init() throws IOException {
        directory = Path.of(properties.fileDirectory());
        Files.createDirectories(directory);
    }

    private Path pathOf(UUID id) {
        return directory.resolve(id + ".ser");
    }

    @Override
    public Note save(Note note) {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(pathOf(note.getId())))) {
            out.writeObject(note);
            return note;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Optional<Note> findById(UUID id) {
        Path path = pathOf(id);
        return Files.exists(path) ? Optional.of(read(path)) : Optional.empty();
    }

    @Override
    public List<Note> findAll() {
        try (Stream<Path> paths = Files.list(directory)) {
            return paths.filter(p -> p.toString().endsWith(".ser"))
                    .map(this::read)
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void deleteById(UUID id) {
        try {
            Files.deleteIfExists(pathOf(id));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Note read(Path path) {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {
            return (Note) in.readObject();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }
}
