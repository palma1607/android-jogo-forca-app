package br.unicuritiba.jogoforcaapp;

import java.util.ArrayList;
import java.util.Random;

public class WordRepository {

    private static WordRepository instance = null;

    public static WordRepository getInstance() {
        if(instance == null){
            instance = new WordRepository();
        }

        return instance;
    }

    private WordRepository(){}

    public ArrayList<String> getAvailableWords(){

        ArrayList<String> words = new ArrayList<>();

        words.add("ABACATE");
        words.add("LIMAO");
        words.add("MANGA");

        return words;

    }

    public String getSelectedWord(){
        ArrayList<String> words = getAvailableWords();
        return words.get(new Random().nextInt(words.size() - 1));
    }
}
