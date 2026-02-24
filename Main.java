import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Folder first = new FolderImpl("first", "SMALL");
        Folder second = new FolderImpl("second", "LARGE");
        Folder third = new FolderImpl("third", "MEDIUM");

        MultiFolderImpl subFolder = new MultiFolderImpl("subFolder", "LARGE", Arrays.asList(first, second));

        MultiFolderImpl root =  new MultiFolderImpl("root", "LARGE", Arrays.asList(subFolder, third));

        FileCabinet cabinet = new FileCabinet(Arrays.asList(root));

        /*\root
        *   \subFolder
        *       \first
        *       \second
        *   \third
        */

        System.out.println("count = " + cabinet.count());
        System.out.println("find 'first' -> " + cabinet.findFolderByName("first"));
        System.out.println("find 'nonExistent' -> " + cabinet.findFolderByName("nonExistent"));
        System.out.println("find 'subFolder' -> " + cabinet.findFolderByName("subFolder"));
        System.out.println("SMALL folders -> " + cabinet.findFoldersBySize("SMALL"));
    }
}