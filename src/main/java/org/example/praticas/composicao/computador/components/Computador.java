package org.example.praticas.composicao.computador.components;

import org.example.praticas.composicao.computador.factory.IComputador;
import org.example.praticas.composicao.computador.factory.SistemOperacional;

public class Computador implements IComputador {
    private PlacaMae placaMae;
    private PlacaDeVideo placaDeVideo;
    private MemoriaRam memoriaRam;
    private Cooler cooler;
    private Processador processador;

    public Computador(PlacaMae placaMae, PlacaDeVideo placaDeVideo, MemoriaRam memoriaRam, Cooler cooler, Processador processador) {
        this.placaMae = placaMae;
        this.placaDeVideo = placaDeVideo;
        this.memoriaRam = memoriaRam;
        this.cooler = cooler;
        this.processador = processador;
    }

    public PlacaMae getPlacaMae() {
        return placaMae;
    }

    public void setPlacaMae(PlacaMae placaMae) {
        this.placaMae = placaMae;
    }

    public PlacaDeVideo getPlacaDeVideo() {
        return placaDeVideo;
    }

    public void setPlacaDeVideo(PlacaDeVideo placaDeVideo) {
        this.placaDeVideo = placaDeVideo;
    }

    public MemoriaRam getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(MemoriaRam memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public Cooler getCooler() {
        return cooler;
    }

    public void setCooler(Cooler cooler) {
        this.cooler = cooler;
    }

    public Processador getProcessador() {
        return processador;
    }

    public void setProcessador(Processador processador) {
        this.processador = processador;
    }

    @Override
    public void exbibirConfiguracao() {
        System.out.println("Configuração do Computador:");
        System.out.println("Placa Mãe: " + placaMae.getModelo());
        System.out.println("Placa de Vídeo: " + (placaDeVideo != null ? placaDeVideo.getModelo() : "Não possui"));
        System.out.println("Memória RAM: " + memoriaRam.getCapacidade() + "GB");
        System.out.println("Cooler: " + cooler.getModelo());
        System.out.println("Processador: " + processador.getModelo());
    }

    @Override
    public void ligar() {
        System.out.println("Computador ligado.");
    }

    @Override
    public void desligar() {
        System.out.println("Computador desligado.");
    }

    @Override
    public void sistemaOperacional(SistemOperacional sistemOperacional) {
        System.out.println("Sistema Operacional: " + sistemOperacional.getNome());
    }
}
