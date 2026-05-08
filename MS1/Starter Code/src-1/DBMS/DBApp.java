package DBMS;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

import org.junit.Test;

public class DBApp
{
	static int dataPageSize = 2;
	public static void createTable(String tableName, String[] columnsNames)
	{
		ArrayList<String> cols_names = new ArrayList<>();
		for(String s : columnsNames){
			cols_names.add(s);
		}
		Table t = new Table(tableName,cols_names);
		String s = "Table created name: " + tableName + " ,columnsNames:"+ Arrays.toString(columnsNames);
		t.trace.add(s);
		FileManager.storeTable(tableName,t);
	}

	public static void insert(String tableName, String[] record)
	{
		long starttime = System.currentTimeMillis();
		Table t = FileManager.loadTable(tableName);
		Page lastPage = FileManager.loadTablePage(tableName, t.pagecount - 1);

		if(lastPage == null || lastPage.size() >= dataPageSize){
			Page newpage = new Page();
			newpage.addrecord(record);
			t.recordcount++;
			t.pagecount++;
			FileManager.storeTablePage(tableName, t.pagecount - 1, newpage);
		} else {
			lastPage.addrecord(record);
			t.recordcount++;
			FileManager.storeTablePage(tableName, t.pagecount - 1, lastPage);
		}
		long exectime = System.currentTimeMillis() - starttime;
		String s = "Inserted:" + Arrays.toString(record) + ", at page number:"
				+ (t.pagecount - 1) + ", execution time (mil):" + exectime;
		t.trace.add(s);
		FileManager.storeTable(tableName, t);
	}
	public static ArrayList<String []> select(String tableName)
	{
		long starttime = System.currentTimeMillis();
		Table t = FileManager.loadTable(tableName);
		int n = t.pagecount;
		ArrayList<String[]> data = new ArrayList<>();
		for(int i = 0;i<n;i++){
			Page p = FileManager.loadTablePage(tableName,i);
			data.addAll(p.arr);
		}
		long exectime = System.currentTimeMillis() - starttime;
		String s = "Select all pages:"+t.pagecount+", records:"+t.recordcount+", execution time (mil):"+exectime;
		t.trace.add(s);
		FileManager.storeTable(tableName,t);
		return data;
	}

	public static ArrayList<String []> select(String tableName, int pageNumber, int recordNumber)
	{
		long starttime = System.currentTimeMillis();
		Table t = FileManager.loadTable(tableName);
		Page p = FileManager.loadTablePage(tableName,pageNumber);
		String[] s =  p.arr.get(recordNumber);
		ArrayList<String[]> arr = new ArrayList<>();
		arr.add(s);
		long exectime = System.currentTimeMillis() - starttime;
		String s1 = "Select pointer page:"+pageNumber+", record:"+recordNumber+", total output count:1, execution time (mil):"+exectime;
		t.trace.add(s1);
		FileManager.storeTable(tableName,t);
		return arr;
	}

	public static ArrayList<String []> select(String tableName, String[] cols, String[] vals)
	{
		long starttime = System.currentTimeMillis();
		Table t = FileManager.loadTable(tableName);
		ArrayList<String[]> pagerecord = new ArrayList<>();
		int n = t.pagecount;
		ArrayList<String[]> data = new ArrayList<>();
		for(int i = 0;i<n;i++){
			Page p = FileManager.loadTablePage(tableName,i);
			int c = 0;
			for(String[] pagearr : p.arr) {
				boolean acc = true;
				int j = 0;
				for (String s : cols) {
					int idx = t.col_names.indexOf(s);
					if(!pagearr[idx].equals(vals[j])){
						acc = false;
						break;
					}
					j++;
				}
				if(acc){
					data.add(pagearr);
					c++;
				}
			}
			if(c!=0) {
				String[] pr = {i + "", c + ""};
				pagerecord.add(pr);
			}
		}
		String ans = "[";
		for(int i = 0;i<pagerecord.size();i++){
			if(i<pagerecord.size()-1)
				ans+=Arrays.toString(pagerecord.get(i)) + ", ";
			else
				ans+=Arrays.toString(pagerecord.get(i))+"]";
		}
		long exectime = System.currentTimeMillis() - starttime;
		String s = "Select condition:"+Arrays.toString(cols)+"->" + Arrays.toString(vals)+", Records per page:"+ans+", records:"+data.size()+ ",execution time (mil):"+ exectime;
		t.trace.add(s);
		FileManager.storeTable(tableName,t);
		return data;
	}

	public static String getFullTrace(String tableName)
	{
		Table t = FileManager.loadTable(tableName);
		String s = "";
		for(String s1 : t.trace){
			s += s1 + "\n";
		}
		s +="Pages Count: " + t.pagecount + ", Records Count: " + t.recordcount;
		return s;
	}

	public static String getLastTrace(String tableName)
	{
		Table t = FileManager.loadTable(tableName);
		if(t.trace.isEmpty())
			return "";
		return t.trace.getLast();
	}


	public static void main(String []args) throws IOException
	{


	}



}
