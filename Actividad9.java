package ud7_3;
import java.io.*;
public class Actividad9 {
	public static void main(String[] args) {
		String archivo = "C:\\Users\\josem\\Downloads\\trenes.dat";
		
		 Tren tren1 = new Tren("Ave", 500);
		    Tren tren2 = new Tren("Cercanias", 150);
		    Tren tren3 = new Tren("Metro", 100);
		    
		    try(ObjectOutputStream oos= new ObjectOutputStream(new FileOutputStream(archivo))){
		    	
		    	oos.writeObject(tren1);
		    	oos.writeObject(tren2);
		    	oos.writeObject(tren3);
		    	System.out.println("Trenes guardados");
		    }catch(IOException er) {
		    	System.out.println("Error: " + er.getMessage());
		    }
		    
		    try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))){
		    	
		    	fin = false;
		    	try {
		    		while(!fin) {
		    			Tren trenLeido = (Tren) ois.readObject();
		    			System.out.println(trenLeido);
		    		}
		    	} catch(EOFException e) {
		    		fin = true;
		    	} catch (ClassNotFoundException e) {
					System.out.println("Error: " + e.getMessage());
				}
		    }catch(IOException er) {
		    	System.out.println("Error: " + er.getMessage());
		    }
	}
}
