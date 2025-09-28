/*
 * The MIT License
 *
 * Copyright 2018 graeme.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package javaapp10.canvas.cartoon;
import  javaapp10.canvas.JavaApp10Canvas;
import javafx.scene.paint.Color;

/**
 *
 * @author graeme
 */
public class Cartoon extends JavaApp10Canvas{

    @Override
    public void init(){
        super.init();
        frameCount=10;
        delay = 1;
    }
    /**
     *
     */
    @Override
    protected void instructions(){
        for (int i = 0; i<frameCount; i++){
            scene = scenes[i];
            drawMan(i);
        }
    } // end of method istructions()

    private void drawMan(int i){
        int x = 50 + 20*i;
        int y = 400;
        // Draw the head and face
        drawArc(x,y,30,0,360);
        drawArc(x,y+10,5,210,120);
        drawPoint(x-10,y-5);
        drawPoint(x+10,y-5);
        drawArc(x,y+3,2,0,360);
        // Draw the body
        drawLine(x,y+30,x,y+90);
        // Draw the arms
        drawLine(x,y+40,x+20,y+50);
        drawLine(x,y+40,x-20,y+50);
        drawLine(x+20,y+50,x+30+(i%5*2),y+40+(i%5*2));
        drawLine(x-20,y+50,x-30+(i%5*2),y+50-(i%5*2));
        // draw the legs
        drawLine(x,y+90,x+30-(i%5*12),y+150);
        drawLine(x,y+90,x-30+(i%5*12),y+150);
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
