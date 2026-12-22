package org.example.praticas.composicao.computador.factory;

import org.example.praticas.composicao.computador.components.*;

public class ComputadorGamerFactory implements MontaComputadorFactory {
    @Override
    public IComputador criar() {
        return new Computador(
                new PlacaMae("ASUS", "B450M-A", "AM4"),
                new PlacaDeVideo("NVIDIA", "GTX 1650"),
                new MemoriaRam(8L, "Corsair Vengeance LPX"),
                new Cooler("Cooler Master", ModeloCooler.COOLER_MASTER),
                new Processador("AMD", "Ryzen 5 3600")
        );
    }
}
