import java.util.ArrayList;

public class clovek {
    private String name;
    private String surname;
    private int age;
    private boolean pohlavi;
    private ArrayList<String> sourozenci;

    public clovek(String name, String surname, int age, boolean pohlavi) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.pohlavi = pohlavi;
        this.sourozenci = new ArrayList<>();
    }
    public void AddSourozence(String sourozenec){
        sourozenci.add(sourozenec);
    }
    public int getNumSourozence(){
        return sourozenci.size();
    }
}
