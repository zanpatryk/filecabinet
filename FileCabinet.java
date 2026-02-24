import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

interface Folder {
    String getName();
    String getSize();
}

interface MultiFolder extends Folder {
    List<Folder> getFolders();
}

class FolderImpl implements Folder {
    private final String name;
    private final String size;

    public FolderImpl(String name, String size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getSize() {
        return size;
    }

    @Override
    public String toString() {
        return "FolderImpl{" + name + "," + size + "}";
    }
}

class MultiFolderImpl implements MultiFolder {
    private final String name;
    private final String size;
    private final List<Folder> folders;

    public MultiFolderImpl(String name, String size, List<Folder> folders) {
        this.name = name;
        this.size = size;
        this.folders = folders;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getSize() {
        return size;
    }

    @Override
    public List<Folder> getFolders() {
        return folders;
    }

    public void addFolder(Folder folder) {
        folders.add(folder);
    }

    @Override
    public String toString() {
        return "MultiFolder{" + name + "," + size + ",children=" + folders.size() + "}";
    }
}

interface Cabinet {
    // zwraca dowolny element o podanej nazwie
    Optional<Folder>
    findFolderByName(String name);

    // zwraca wszystkie foldery podanego rozmiaru SMALL/MEDIUM/LARGE
    List<Folder> findFoldersBySize(String size);

    //zwraca liczbę wszystkich obiektów tworzących strukturę
    int count();
}

public class FileCabinet implements Cabinet {
    private List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return getAllFolders().filter(e -> e.getName().equals(name)).findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return getAllFolders().filter(f -> f.getSize().equals(size)).collect(Collectors.toList());
    }

    @Override
    public int count() {
        return (int) getAllFolders().count();
    }

    private Stream<Folder> getAllFolders() {
        return folders == null ? Stream.empty() : folders.stream().flatMap(this::flatten);
    }

    private Stream<Folder> flatten(Folder folder) {
        if( folder instanceof MultiFolder ) {
            MultiFolder multiFolder = (MultiFolder) folder;
            Stream<Folder> stream = multiFolder.getFolders().stream().flatMap(this::flatten);

            return Stream.concat(Stream.of(folder), stream);
        }
        return Stream.of(folder);
    }
}
