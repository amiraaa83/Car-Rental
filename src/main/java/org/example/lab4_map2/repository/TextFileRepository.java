package org.example.lab4_map2.repository;

import org.example.lab4_map2.domain.Entity;
import org.example.lab4_map2.util.TransformerToArrayBasedOnString;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class TextFileRepository<T extends Entity> extends InMemoryRepository<T> {
    private InMemoryRepository<T> data;
    private final String file;

    public TextFileRepository(String file) {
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

    @Override
    public T find(Integer id) {
        return this.data.find(id);
    }

    @Override
    public ArrayList<T> getAll() {
        return this.data.getAll();
    }

    @Override
    public void add(T entity) {
        data.add(entity);
        saveFile();
    }

    @Override
    public void update(T upEntity) throws Exception {
        data.update(upEntity);
        saveFile();
    }

    @Override
    public void remove(T entity) throws Exception {
        data.remove(entity);
//            saveFile();
    }

    public void loadFile() {
        try (Scanner myReader = new Scanner(new File(file))) {
            if (!myReader.hasNextLine())
                return;
            var a = myReader.nextLine();
            TransformerToArrayBasedOnString<T> transformerToArrayBasedOnString = new TransformerToArrayBasedOnString<>();
            this.data.entities = transformerToArrayBasedOnString.doTransform(a.substring(a.indexOf("[")+1,a.lastIndexOf("]")));
        } catch (FileNotFoundException ignored) {
        }
    }


    public void saveFile(){
        try (FileWriter myWriter = new FileWriter(file);) {
            myWriter.write("[");
            int count = 0;
            for (var ent : this.data.entities) {
                myWriter.write(ent.getForDB());
                count++;
                if(this.data.entities.size() > count){
                    myWriter.write(",");
                }
            }
            myWriter.write("]");
        } catch (Exception e) {
        }
    }


//    public void loadFile() {
//        try (Scanner myReader = new Scanner(new File(file))) {
//            while (myReader.hasNextLine()) {
//                var line = myReader.nextLine();
//                if (file.substring(file.lastIndexOf('/') + 1).equals("masini.txt")) {
//                    var b = line.strip().split(";");
//                    this.data.add((T) new Masina(line.strip().split(";")));
//                }
//                if (file.substring(file.lastIndexOf('/') + 1).equals("inchirieri.txt"))
//                    this.data.add((T) new Inchiriere(line.strip().split(";")));
//            }
//        } catch (FileNotFoundException ignored) {
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//
//    public void saveFile() {
//        try (FileWriter myWriter = new FileWriter(file);) {
//            for (var ent : this.data.entities) {
//                myWriter.write(ent.getForDB());
//            }
//        } catch (Exception e) {
//            System.out.println(e);
//        }
//    }
}


