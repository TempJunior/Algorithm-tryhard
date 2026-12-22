package org.example.praticas.composicao.computador.factory;

import org.example.praticas.composicao.computador.components.*;

public class ComputadorBasicFactory implements MontaComputadorFactory{
    @Override
    public IComputador criar() {
        return new Computador(
                new PlacaMae("Lenovo", "L556", "Intel"),
                new PlacaDeVideo(null, null),
                new MemoriaRam(4L, "Generica"),
                new Cooler("DeepCool", ModeloCooler.COOLER_MASTER),
                new Processador("AMD", "Ryzen 5 3600")
        );
    }
}
