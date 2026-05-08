package DBMS;

import java.io.Serializable;
import java.util.ArrayList;

public class Page implements Serializable
{
    ArrayList<String[]> arr;
    public Page(){
        arr = new ArrayList<>();
    }
    public void addrecord(String[] s) {
        arr.add(s);
    }
    public int size(){
        return arr.size();
    }
}
