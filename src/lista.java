import java.util.ArrayList;

public class git init
        git add .
git commit -m "Primer commit"
git branch -M main
git remote add origin https://github.com/tuusuario/lista.git
git push -u origin main
git init
git add .
git commit -m "Primer commit"
git branch -M main
git remote add origin https://github.com/tuusuario/lista.git
git push -u origin main
git init
lista {
    public static void main(String[] args) {
        ArrayList<Integer> valores = new ArrayList<>();

        valores.add(7);
        valores.add(15);
        valores.add(9);
        valores.add(12);
        valores.add(25);
        valores.add(6);

        int total = 0;
        for (int v : valores) {
            total += v;
        }
        System.out.println("El resultado de la suma es: " + total);

        ArrayList<String> personas = new ArrayList<>();

        personas.add("Laura");
        personas.add("Mateo");
        personas.add("Diana");
        personas.add("Camilo");

        System.out.println("Recorriendo con for");
        for (int i = 0; i < personas.size(); i++) {
            System.out.println(personas.get(i));
        }

        System.out.println("Recorriendo con foreach");
        for (String persona : personas) {
            System.out.println(persona);
        }

        System.out.println("Recorriendo con while");
        int j = 0;
        while (j < personas.size()) {
            System.out.println(personas.get(j));
            j++;
        }
    }
}
