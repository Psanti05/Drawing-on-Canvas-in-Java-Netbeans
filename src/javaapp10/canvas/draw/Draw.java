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
package javaapp10.canvas.draw;
import  javaapp10.canvas.JavaApp10Canvas;
import javafx.scene.paint.Color;

/**
 *
 * @author graeme
 */
public class Draw extends JavaApp10Canvas{
    
    @Override
    public void init(){
        super.init();
        frameCount=4;
        delay = 6;
    }
    /**
     *
     */
    @Override
    protected void instructions(){
        scene = scenes[0];
        drawLine(10, 300, 790, 300);
        drawLine(400, 10, 400, 590, Color.CHOCOLATE);
        drawCurve(10, 50, 790, 550);
        drawCurve(10, 550, 790, 50, Color.CORAL);
        drawCurve(10, 300, 790, 300);
        drawCurve(400, 50, 400, 550);
        setPenColour(Color.ORCHID);
        setPenWidth(2);
        drawLine(10, 300, 790, 300);
        drawLine(400, 10, 400, 590, Color.CORAL);
        setPenWidth(0.1);
        scene = scenes[1];
        for (int x = 10; x<800; x+=10){
            for (int y = 10; y<600; y+=10){
                drawPoint(x, y, Color.BLACK);
            }
        }
        setPenWidth(0.5);
        drawArc(400,300,5,0,360);
        setPenWidth(1.5);
        drawArc(400,300,100,0,180,Color.BLUE);
        setPenWidth(2.5);
        drawArc(400,300,100,180,180,Color.RED);

        scene = scenes[2];
        setPenColour(Color.ORCHID);
        setPenWidth(2);
        drawGrid();
        setPenWidth(1.5);
        drawArc(400,300,100,0,180,Color.BLUE);
        setPenWidth(2.5);
        drawArc(400,300,100,180,180,Color.RED);

        scene = scenes[3];
        setPenColour(Color.SADDLEBROWN);
        setPenWidth(1);
        drawGrid();
        setPenColour(Color.GREEN);
        drawfunction();

    }

    private void drawGrid(){
        drawLine(10, 300, 790, 300);
        drawLine(400, 10, 400, 590);
        for (int x = 10; x<800; x+=10){
            for (int y = 10; y<600; y+=10){
                drawPoint(x, y, Color.BLACK);
            }
        }
        setPenWidth(0.5);
        drawArc(400,300,5,0,360);
    }
    
    private void drawfunction(){
        double lastx;
        double lasty;
        double currentx = 0;
        double currenty = -(400)*(400)/100.00+500;
        for (double x = 1; x< 800; x++){
            lastx = currentx;
            lasty = currenty;
            currentx = x;
            currenty = -(x-400)*(x-400)/100.00+500;
            drawLine(lastx,lasty,currentx, currenty);
        }
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
