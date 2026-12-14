package service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import model.Media;

public class AnimeService {
    private final ArrayList<Media> library = new ArrayList<>();
    private final String fileName = "anime-library.dat";

    public AnimeService() {
        loadFromFile();
    }

    public boolean addMedia(Media media) {
        if (searchById(media.getId()) != null) return false;
        library.add(media);
        saveToFile();
        return true;
    }

    public ArrayList<Media> getAllMedia() {
        return new ArrayList<>(library);
    }

    public Media searchById(String id) {
        for (Media media : library) {
            if (media.getId().equalsIgnoreCase(id)) return media;
        }
        return null;
    }

    public ArrayList<Media> searchByTitle(String keyword) {
        ArrayList<Media> results = new ArrayList<>();
        for (Media media : library) {
            if (media.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(media);
            }
        }
        return results;
    }

    public boolean updateMedia(String id, Media updatedMedia) {
        Media existing = searchById(id);
        if (existing == null) return false;

        int index = library.indexOf(existing);
        library.set(index, updatedMedia);
        saveToFile();
        return true;
    }

    public boolean deleteMedia(String id) {
        Media media = searchById(id);
        if (media == null) return false;
        library.remove(media);
        saveToFile();
        return true;
    }

    public void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(fileName))) {
            out.writeObject(library);
        } catch (IOException e) {
            System.out.println("Could not save library: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(file))) {
            Object data = in.readObject();
            if (data instanceof ArrayList<?>) {
                library.clear();
                library.addAll((List<Media>) data);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load library: " + e.getMessage());
        }
    }
}
