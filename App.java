import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class App {
    public static void main(String[] args) throws Exception {
 
        Set<String> set = new TreeSet<>();//se muestra la lista en orden 
        set.add("verde");//row
        set.add("rojo");//row
        set.add("azul");//row
        set.add("verde");// ignora duplicados

        System.out.println(set);//print, logra imprimir los datos debido a la interfaz

        boolean existeVerde = set.contains("verde");//verifica si existe x objeto dentro del set
        set.remove("azul");//remover por objeto (recuerda que es por l tipo de dato)

        int tam= set.size();//tamaño de set de datos

        for(String data: set){//recorrido manual, puede ser tambien en fori o iterator, etc
            System.out.println("dato en row es: "  + data);//row cada dato

        }
        System.out.println("existe verde?" + existeVerde);
        System.out.println("el tamaño final es de: " + tam);
    }
}
 
