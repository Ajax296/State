package com.Pruebas;

public class Main {
    public static void main(String[] args) {
        ReproductorMusica mp3 = new ReproductorMusica(new Detenido());
        mp3.play();
        mp3.pause();
        mp3.next();
        mp3.play();
        mp3.stop();
        mp3.next();
    }
}