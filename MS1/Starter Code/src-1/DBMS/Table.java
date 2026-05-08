package DBMS;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

public class Table implements Serializable
{
    String table_name;
    ArrayList<String> col_names;
    int pagecount;
    int recordcount;
    ArrayList<String> trace;
    public Table(String table_name,ArrayList<String> col_names){
        this.table_name = table_name;
        this.col_names = new ArrayList<>();
        this.col_names = col_names;
        pagecount = 0;
        recordcount = 0;
        trace = new ArrayList<>();
    }
}
