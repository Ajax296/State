package com.Pruebas;

public class Pausado implements State {

    private ReproductorMusica context;

    public void setContext(ReproductorMusica context) {
        this.context = context;
    }

    @Override public void play() {
        System.out.println("▶️  Reanudando desde pausa…");
        context.changeState(new Reproduciendo());
    }
    @Override public void pause() {
        System.out.println("⚠️  Ya estaba en pausa.");
    }
    @Override public void stop() {
        System.out.println("⏹️  Deteniendo…");
        context.changeState(new Detenido());
    }
    @Override public void next() {
        System.out.println("⏭️  Siguiente pista (seguirá en pausa)...");
    }
}