package br.edu.fateczl.ex2;

import android.util.Log;

public class Controle {
    public double eqBhaskara(double a, double b, double c) {
        double delta = Math.pow(b, 2) - (4 * a * c);
        Log.v("delta", String.valueOf(delta));
        return delta;
    }

    public double root1(double a, double b, double delta) {
        return ((b * -1) + Math.sqrt(delta)) / (2 * a);
    }

    public double root2(double a, double b, double delta) {
        return ((b * -1) - Math.sqrt(delta)) / (2 * a);
    }
}
