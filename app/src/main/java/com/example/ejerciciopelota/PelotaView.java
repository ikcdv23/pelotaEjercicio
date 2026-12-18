package com.example.ejerciciopelota;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;


public class PelotaView extends View {
    /*
    * Los pos son las posiciones*/
    private float posX = 50;
    private float posY = 50;
    private float radio = 40;
    private float velocidad = 30;

    public PelotaView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    protected void onDraw(Canvas canvas) {

        //Canvas es el lienzo donde voy a pintar en este caso la pelota
        super.onDraw(canvas);

        // me auyda a darle estilo a mi dibujo
        Paint pincel = new Paint();

        // Dibujo de primitiva geométrica
        pincel.setColor(Color.RED);
        pincel.setAntiAlias(true); //evita bordes dentados

        // Color de fondo de la superficie
        canvas.drawColor(Color.RED);
        canvas.drawCircle(posX, posY, radio, pincel);


    }

    /*
    Math.min() y Math.max()
    Sirven para evitar que la pelota se salga.
    */
    //Cómo determinar su posY
    /*
     * - getHeight() → altura de la vista.
     * - getWidth() → anchura de la vista.
     * - Math.min() → elige el número menor.
     * */
    public void moverArriba() {
        posY = Math.min(getHeight() - radio, posY + velocidad);
        //velocidad: cuantos pixels mover cada vez
        invalidate();
    }

    public void moverAbajo() {
        posY = Math.min(getHeight() - radio, posY - velocidad);
        //velocidad: cuantos pixels mover cada vez
        invalidate();
    }

    public void moverDerecha() {
        posX = Math.min(getHeight() - radio, posY + velocidad);
        //velocidad: cuantos pixels mover cada vez
        invalidate();
    }

    public void moverIzquierda() {
        posX = Math.min(getHeight() - radio, posX - velocidad);
        //velocidad: cuantos pixels mover cada vez
        invalidate();
    }

}
