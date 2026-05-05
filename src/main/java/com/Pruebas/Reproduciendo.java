package com.Pruebas;

public class Reproduciendo implements State {

    private ReproductorMusica context;

    public void setContext(ReproductorMusica context) {
        this.context = context;
    }

    @Override public void play() {
        System.out.println("⚠️  Ya se está reproduciendo.");
    }
    @Override public void pause() {
        System.out.println("⏸️  Pausando…");
        context.changeState(new Pausado());
    }
    @Override public void stop() {
        System.out.println("⏹️  Deteniendo…");
        context.changeState(new Detenido());
    }
    @Override public void next() {
        System.out.println("⏭️  Siguiente pista…");
    }
}
