import boissons.Boisson;
import boissons.Deca;
import boissons.Espresso;
import boissons.decorateur.Caramel;
import boissons.decorateur.Chocolat;
import boissons.decorateur.Noisette;

public class Test {
    public static void main(String[] args) {
        Boisson boisson;
        boisson = new Espresso();
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
        System.out.println("*********************");
        boisson = new Noisette(new Chocolat(new Caramel(new Deca())));
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
    }
}
