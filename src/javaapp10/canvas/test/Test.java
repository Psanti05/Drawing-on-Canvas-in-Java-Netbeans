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
package javaapp10.canvas.test;
import java.util.concurrent.ThreadLocalRandom;
import  javaapp10.canvas.JavaApp10Canvas;
import javafx.scene.paint.Color;

/**
 *
 * @author graeme
 */
public class Test extends JavaApp10Canvas{

    boolean sketchTest = false;
    
    @Override
    public void init(){
        super.init();
        frameCount=7;
        delay = 1;
    }
    /**
     *
     */
    @Override
    protected void instructions(){
        scene = scenes[0];
        setFillColour(Color.BLUEVIOLET);
        drawPolygon(0,0,800,0,800,600,0,600);
        int limit;
        limit = 250;
        for (int i = 0; i < limit; i++){
            shape(300, 300, limit, i, limit, Color.LIGHTCORAL, Color.LIGHTYELLOW);
        }
        limit = 100;
        for (int i = 0; i < limit; i++){
            shape(200, 200, limit, i, limit, Color.RED, Color.ORANGE);
        }
        limit = 40;
        for (int i = 0; i < limit; i++){
            shape(300, 300, limit, i, limit, Color.ORANGE, Color.BLUEVIOLET);
        }
        limit = 80;
        for (int i = 0; i < limit; i++){
            shape(210, 390, limit, i, limit, Color.GREEN, Color.BLUE);
        }
        limit = 80;
        for (int i = 0; i < limit; i++){
            shape(390, 210, limit, i, limit, Color.BLUE, Color.RED);
        }
        limit = 100;
        for (int i = 0; i < limit; i++){
            shape(400, 400, limit, i, limit, Color.BLUE, Color.ORANGE);
        }
        scene = scenes[1];
        setPenWidth(9);
        setPenColour(Color.BLACK);
        for (int i = 0; i < 800; i+=30){
            for (int j = 0; j < 600; j += 30){
                if (i%120 == 30 && j%150==30){
                    setPenColour(Color.RED);
                } else {
                    setPenColour(Color.BLACK);
                }
                drawPoint(i,j);
            }
        }
        scene = scenes[2];
        setPenWidth(16);
        drawLine(100,100,700,500);
        drawLine(100,50,700,450);
        setPenColour(Color.RED);
        drawLine(700,100,100,500);
        drawLine(700,50,100,450);
        scene = scenes[3];
        setOpaque(.1);
        drawLine(100,100,700,500);
        drawLine(100,50,700,450);
        setOpaque(1);
        setPenColour(Color.BLACK);
        sketchLine(100,100,700,500,16);
        sketchLine(100,50,700,450,9);
        setPenColour(Color.RED);
        sketchLine(700,100,100,500,16);
        sketchLine(700,50,100,450,1);
        scene = scenes[4];
        drawHexagon();
        scene = scenes[5];
        drawHexagon();
        drawEyes();
        scene = scenes[6];
        drawHexagon();
        drawEyes();
        drawNose();
        
    }

    public void drawNose(){
        setPenColour(Color.RED);
        sketchLine(340,200,350,205,4);
        sketchLine(350,205,400,210,4);
        sketchLine(400,210,405,250,4);
        sketchLine(405,250,360,330,4);
        sketchLine(360,330,355,335,4);
        sketchLine(355,335,380,345,4);
        sketchLine(380,345,425,340,4);

    }
    
    public void drawEyes(){
        // left eye
        sketchLine(320,200,330,200,4);
        sketchLine(330,200,335,205,4);
        sketchLine(335,205,330,210,4);
        sketchLine(320,210,330,210,4);
        sketchLine(320,210,305,205,4);
        sketchLine(305,205,320,200,4);
        
        // right eye
        sketchLine(480,200,470,200,4);
        sketchLine(470,200,465,205,4);
        sketchLine(465,205,470,210,4);
        sketchLine(480,210,470,210,4);
        sketchLine(480,210,505,205,4);
        sketchLine(505,205,480,200,4);
    }
    
    public void drawHexagon(){
        setPenColour(Color.RED);
        sketchLine(300,150,500,150,16);
        setPenColour(Color.BLUE);
        sketchLine(300,150,188,300,16);
        setPenColour(Color.RED);
        sketchLine(300,450,188,300,16);
        setPenColour(Color.BLUE);
        sketchLine(500,150,622,300,16);
        setPenColour(Color.RED);
        sketchLine(500,450,622,300,16);
        setPenColour(Color.BLUE);
        sketchLine(300,450,500,450,16);
    }
    
    // This method will connect two points with lots of very small lines
    // The 
    public void sketchLine(int xStart, int yStart, int xEnd, int yEnd, int width){
        // This will draw a line before the sketch to indicate the path of the sketch
        // Mainly used for testing this method
        if (sketchTest){
            setPenWidth(6);
            drawLine(xStart, yStart, xEnd, yEnd);
        }
        // If necessary switch the start and end x points so that the sketch is
        // drawn in the increasing x direction
        setPenWidth(1);
        if (xStart > xEnd){
            int temp = xStart;
            xStart = xEnd;
            xEnd = temp;
            temp = yStart;
            yStart = yEnd;
            yEnd = temp;
        }
        // Find out the largest y value
        int yMax = yEnd;
        if (yStart > yEnd) {yMax = yStart;}
        
        // Calculate the slope of the line being drawn
        // TODO: if xEnd == xStart a zero divide occurs
        double ratio = ((double)(yEnd - yStart)/(double)(xEnd-xStart));
        int xS, yS, xE, yE;
        // offset is based on the required line width
        int offset = (int)(width / 4.0);
        if (offset < 2) offset = 2;
        // Loop around the width of the line required 
        for (int w = 0; w < offset; w++){
            // Loop through the x coordinates of the line
            // TODO: this is not very good for steep lines
            for (int x = xStart; x < xEnd; x+=offset){
                xS = x+ThreadLocalRandom.current().nextInt(-offset, offset + 1);
                yS = yStart+ (int) ((x-xStart) * ratio)+ThreadLocalRandom.current().nextInt(-offset, offset + 1);
                xE = xS+ThreadLocalRandom.current().nextInt(3, 10 + 1);
                yE = yStart+(int)((xE-xStart)*ratio)+ThreadLocalRandom.current().nextInt(-offset, offset + 1);
                if (yE - yMax > width){
                    yE = yMax;
                }
                drawLine(xS,yS,xE,yE);
            }
        }
    }
    
    public void shape(int cx, int cy, int radius, int count, int limit, Color c1, Color c2){
        int sx = cx - (int)(radius*Math.cos(count * Math.PI / limit));
        int sy = cy - (int)(radius*Math.sin(count * Math.PI / limit));
        int ex = cx + (int)(radius*Math.cos(count * Math.PI / limit));
        int ey = cy + (int)(radius*Math.sin(count * Math.PI / limit));
        drawLine(sx,sy,ex,ey, c1);
        drawCurve(sx,sy,ex,ey, c2);
        
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
