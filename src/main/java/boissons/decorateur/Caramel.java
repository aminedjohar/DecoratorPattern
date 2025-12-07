package boissons.decorateur;

import boissons.Boisson;

public class Caramel extends DecorateurBoisson {

    public Caramel(Boisson boisson) {
        super(boisson);
    }

    @Override
    public double cout() {
        return 2.1 + boisson.cout();
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au caramel";
    }
}
