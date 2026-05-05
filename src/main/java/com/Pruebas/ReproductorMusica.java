package com.Pruebas;

public class ReproductorMusica {

    private State state;

    public ReproductorMusica(State initialState) {
        changeState(initialState);
    }

    public void changeState(State state) {
        this.state = state;
        if (state instanceof Detenido d)      d.setContext(this);
        else if (state instanceof Reproduciendo r) r.setContext(this);
        else if (state instanceof Pausado p)  p.setContext(this);
    }

    public void play()  { state.play();  }
    public void pause() { state.pause(); }
    public void stop()  { state.stop();  }
    public void next()  { state.next();  }
}

