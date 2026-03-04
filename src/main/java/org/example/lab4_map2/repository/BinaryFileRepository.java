package org.example.lab4_map2.repository;


import org.example.lab4_map2.domain.Entity;

import java.io.*;
import java.util.ArrayList;

public class BinaryFileRepository <T extends Entity> extends InMemoryRepository<T> {
    private InMemoryRepository<T> data;
    private final String file;


    public BinaryFileRepository(String file) throws Exception {
        this.file = file;
        this.data = new InMemoryRepository<T>();
        loadFile();
    }

    @Override
    public int size() {
        return this.data.size();
    }

    @Override
    public T get(int poz) {
        return this.data.get(poz);
    }

//    @Override
//    public T getById(Integer id) {
//        return null;
//    }

    @Override
    public ArrayList<T> getAll() {
        return this.data.getAll();
    }

    @Override
    public void add(T entity) {
        data.add(entity);
        try {
            saveFile();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void update(T upEntity) throws Exception {
        data.update(upEntity);
        saveFile();
    }

    @Override
    public void remove(T entity) throws Exception {
        data.remove(entity);
        saveFile();
    }

    public void loadFile() throws Exception {
        try (ObjectInputStream oos = new ObjectInputStream(new FileInputStream(file))) {
            var a = (ArrayList<T>) oos.readObject();
            this.data.setArray(a);
        } catch (IOException e) {
            System.out.println(e);
        } catch (Exception e) {}
    }


    public void saveFile() throws Exception {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(this.data.getAll());
        } catch (IOException e) {
        }
    }

}

//    private final String filepath;
//
//    public BinaryFileRepository(String filepath) {
//        this.filepath = filepath;
//        loadEntities();
//    }
//
//    private void loadEntities() {
//        File file = new File(filepath);
//        if (!file.exists()) {
//            System.out.println("File " + filepath + " does not exist");
//            this.entities = new ArrayList<>();
//            return;
//        }
//        if(!file.canRead()) {
//            throw new RepositoryException("Cannot read file " + filepath);
//        }
//        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filepath))) {
//            Object obj = ois.readObject();
//            this.entities = (ArrayList<T>) obj;
//        } catch (FileNotFoundException e) {
//            throw new RuntimeException(e);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        } catch (ClassNotFoundException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    private void saveToFile() throws RepositoryException {
//        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filepath))) {
//            oos.writeObject(this.entities);
//        } catch (IOException e) {
//            throw new RepositoryException("Eroare la salvarea în fișierul binar: " + filepath + e.getMessage());
//        }
//    }
//
//    @Override
//    public void add(T entity) {
//        super.add(entity);
//        saveToFile();
//    }
//
//    @Override
//    public void update(T entity) throws Exception {
//        super.update(entity);
//        saveToFile();
//    }
//
//    @Override
//    public void remove(int id) throws Exception {
//        super.remove(id);
//        saveToFile();
//    }
//
//    @Override
//    public Collection<T> getAll() {
//        return super.getAll();
//    }
//
//}
