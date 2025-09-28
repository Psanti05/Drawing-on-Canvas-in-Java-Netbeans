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
package javaapp10.canvas.working;
import  javaapp10.canvas.JavaApp10Canvas;
import javafx.scene.paint.Color;

public class Working1 extends JavaApp10Canvas{
    
  @Override
    public void init(){
        super.init();
        frameCount = 900; // 900 frames (15 minutes match)
        delay = 1; //1 seconds of delay in between each picture
    }

    @Override
    protected void instructions(){
        scene = scenes[0];          //drawing the first original scene
        pitch();
        ball(400,300);
        purpleTeam(215, 300);
        purpleTeam(300, 280);
        purpleTeam(300, 320);
        purpleTeam(350, 370);
        purpleTeam(350, 230);
        yellowTeam(585, 300);
        yellowTeam(500, 280);
        yellowTeam(500, 320);
        yellowTeam(450, 370);
        yellowTeam(450, 230);
        
        int x = 400;            //we are creating all the x and y values of the ball and the players
        int y = 300;
        int x1 = 585;
        int y1 = 300;
        int x2 = 500;
        int y2 = 280;
        int x3 = 500;
        int y3 = 320;
        int x4 = 450;
        int y4 = 370;
        int x5 = 450;
        int y5 = 230;
        int x6 = 215;
        int y6 = 300;
        int x7 = 300;
        int y7 = 280;
        int x8 = 300;
        int y8 = 320;
        int x9 = 350;
        int y9 = 370;
        int x10 = 350;
        int y10 = 230;
        
        int dx;                 //dx and dy are the difference movement the ball or the players are going to have
        int dy;
        int dy1;
        int dx2;
        int dy2;
        int dx3;
        int dy3;
        int dx4;
        int dy4;
        int dx5;
        int dy5;
        int dy6;
        int dx7;
        int dy7;
        int dx8;
        int dy8;
        int dx9;
        int dy9;
        int dx10;
        int dy10;
        
        for(int i = 1; i < 900; i++){
            scene = scenes[i];  //looping through all the pictures
            pitch();            //drawing the pitch for all the images
            int randomInteger = (int)(Math.random()*10);    //this will choose a number in between 0 and 7 
            switch (randomInteger) {                        // according to the number it lands on, it will make the ball move differently.
                case 0:
                    dx = 0;
                    dy = -20;
                    break;
                case 1:
                    dx = 20;
                    dy = -20;
                    break;
                case 2:
                    dx = 20;
                    dy = 0;
                    break;
                case 3:
                    dx = 20;
                    dy = 20;
                    break;
                case 4:
                    dx = 0;
                    dy = 20;
                    break;
                case 5:
                    dx = -20;
                    dy = 20;
                    break;
                case 6:
                    dx = -20;
                    dy= 0;
                    break;
                case 7:
                    dx = -20;
                    dy = -20;
                    break;
                case 8:
                    dx = 20;
                    dy = 0;
                    break;
                default:
                    dx = -20;
                    dy = 0;

            }
            if(x + dx > 600 && y + dy < 275){   //these are borders that are set for the ball or players for the range they can move in.
                dx = -5;
                dy = 5;
            }else if(y + dy < 200){             //for the ball, it is in the pitch and in the two goals
                dx = 0;
                dy = 5;
            }else if(x + dx  < 200 && y + dy < 275){    //for the players it will depend if they are goalkeeper, defender, or attacker
                dx = 5;
                dy = 5;
            }else if(x + dx < 200 && y + dy > 325){
                dx = 5;
                dy = -5;
            }else if(y + dy > 400){
                dx = 0;
                dy = -5;
            }else if(x + dx > 600 && y + dy > 325){
                dx = -5;
                dy = -5;
            }else if(x + dx > 600 && y + dy > 275 && y + dy < 325){     //this states that if there is a goal, the ball and every player needs to go back to its original position
                dx = 0;
                dy = 0;
                x = 400;
                y = 300;
                
                dy1 = 0;
                y1 = 300;
                
                dx2 = 0;
                dy2 = 0;
                x2 =500;
                y2 = 280;
                
                dx3 = 0;
                dy3 = 0;
                x3 = 500;
                y3 = 320;
                
                dx4 = 0;
                dy4 = 0;
                x4 = 450;
                y4 = 370;
                
                dx5 = 0;
                dy5 = 0;
                x5 = 450;
                y5 = 230;
                
                dy6 = 0;
                y6 = 300;
                
                dx7 = 0;
                dy7 = 0;
                x7 = 300;
                y7 = 280;
                
                dx8 = 0;
                dy8 = 0;
                x8 = 300;
                y8 = 320;
                
                dx9 = 0;
                dy9 = 0;
                x9 = 350;
                y9 = 370;
                
                dx10 = 0;
                dy10 = 0;
                x10 = 350;
                y10 = 230;
                
                setPenColour(Color.BLUEVIOLET);     //plus, a big beautiful message will pop up in the colour of the team who scored for them to celebrate
                setPenWidth(3.0);
                setFillColour(Color.SKYBLUE);
                drawArc(300, 50, 25, 45, 225);
                drawArc(300, 62.5, 12.5, 270, 90);
                drawLine(295, 60, 330, 60);
                drawArc(365, 50, 25, 0, 360);
                drawLine(405, 75, 420, 25);
                drawLine(420, 25, 435, 75);
                drawLine(410, 50, 430, 50);
                drawLine(450, 25, 450, 75);
                drawLine(450, 75, 470, 75);
                drawLine(485, 25, 485, 75);
                drawLine(485, 75, 505, 75);
                drawLine(520, 25, 520, 75);
                drawLine(520, 75, 540, 75);
                drawLine(555, 25, 555, 75);
                drawLine(555, 75, 575, 75);
                drawLine(590, 25, 590, 75);
                drawLine(590, 75, 610, 75);
                drawLine(625, 25, 625, 75);
                drawLine(625, 75, 645, 75);
                drawLine(660, 25, 660, 75);
                drawLine(660, 75, 680, 75);
                drawLine(695, 25, 695, 75);
                drawLine(695, 75, 715, 75);
                drawLine(730, 25, 730, 75);
                drawLine(730, 75, 750, 75);
                drawLine(765, 25, 765, 75);
                drawLine(765, 75, 785, 75);
                drawLine(798, 25, 798, 75);
                drawLine(798, 75, 800, 75);
                drawLine(775, 100, 775, 125);
                drawArc(775, 145, 3, 0, 360);
            }else if(x + dx < 200 && y + dy > 275 && y + dy < 325){
                dx = 0;
                dy = 0;
                x = 400;
                y = 300;
                
                dy1 = 0;
                y1 = 300;
                
                dx2 = 0;
                dy2 = 0;
                x2 =500;
                y2 = 280;
                
                dx3 = 0;
                dy3 = 0;
                x3 = 500;
                y3 = 320;
                
                dx4 = 0;
                dy4 = 0;
                x4 = 450;
                y4 = 370;
                
                dx5 = 0;
                dy5 = 0;
                x5 = 450;
                y5 = 230;
                
                dy6 = 0;
                y6 = 300;
                
                dx7 = 0;
                dy7 = 0;
                x7 = 300;
                y7 = 280;
                
                dx8 = 0;
                dy8 = 0;
                x8 = 300;
                y8 = 320;
                
                dx9 = 0;
                dy9 = 0;
                x9 = 350;
                y9 = 370;
                
                dx10 = 0;
                dy10 = 0;
                x10 = 350;
                y10 = 230;
                
                setPenColour(Color.YELLOW);
                setPenWidth(3.0);
                setFillColour(Color.SKYBLUE);
                drawArc(300, 50, 25, 45, 225);
                drawArc(300, 62.5, 12.5, 270, 90);
                drawLine(295, 60, 330, 60);
                drawArc(365, 50, 25, 0, 360);
                drawLine(405, 75, 420, 25);
                drawLine(420, 25, 435, 75);
                drawLine(410, 50, 430, 50);
                drawLine(450, 25, 450, 75);
                drawLine(450, 75, 470, 75);
                drawLine(485, 25, 485, 75);
                drawLine(485, 75, 505, 75);
                drawLine(520, 25, 520, 75);
                drawLine(520, 75, 540, 75);
                drawLine(555, 25, 555, 75);
                drawLine(555, 75, 575, 75);
                drawLine(590, 25, 590, 75);
                drawLine(590, 75, 610, 75);
                drawLine(625, 25, 625, 75);
                drawLine(625, 75, 645, 75);
                drawLine(660, 25, 660, 75);
                drawLine(660, 75, 680, 75);
                drawLine(695, 25, 695, 75);
                drawLine(695, 75, 715, 75);
                drawLine(730, 25, 730, 75);
                drawLine(730, 75, 750, 75);
                drawLine(765, 25, 765, 75);
                drawLine(765, 75, 785, 75);
                drawLine(798, 25, 798, 75);
                drawLine(798, 75, 800, 75);
                drawLine(775, 100, 775, 125);
                drawArc(775, 145, 3, 0, 360);
            }

            x = x + dx;                     //once all the new x and y values of each drawing are determined, we are going to draw it again at its new position
            y = y + dy;
            ball(x, y);

            int randomInteger1 = (int)(Math.random()*2);    //we are repeating this process of movement for every player so that they also move around.
            switch (randomInteger1) {
                case 0:
                    dy1 = -10;
                    break;
                default:
                    dy1 = 10;
                    break;
            }
            if(y1 + dy1 > 330){
                dy1 = -5;
            }else if(y1 + dy1 < 270){
                dy1 = 5;
            }

            y1 = y1 + dy1;
            yellowTeam(x1, y1);

            int randomInteger2 = (int)(Math.random()*8);
            switch (randomInteger2) {
                case 0:
                    dx2 = 0;
                    dy2 = -10;
                    break;
                case 1:
                    dx2 = 10;
                    dy2 = -10;
                    break;
                case 2:
                    dx2 = 10;
                    dy2 = 0;
                    break;
                case 3:
                    dx2 = 10;
                    dy2 = 10;
                    break;
                case 4:
                    dx2 = 0;
                    dy2 = 10;
                    break;
                case 5:
                    dx2 = -10;
                    dy2 = 10;
                    break;
                case 6:
                    dx2 = -10;
                    dy2 = 0;
                    break;
                default:
                    dx2 = -10;
                    dy2 = -10;
                    break;
            }
            if(y2 + dy2 > 300){
                dx2 = 0;
                dy2 = -5;

            }else if(x2 + dx2 < 385){
                dx2 = 5;
                dy2 = 0;
            }else if(y2 + dy2 < 200){
                dx2 = 0;
                dy2 = 5;
            }else if(x2 + dx2 > 600){
                dx2 = -5;
                dy2 = 0;
            }else if(x2 + dx2 > 550 && y2 + dy2 > 250){
                dx2 = -5;
                dy2 = -5;
            }
            x2 = x2 + dx2;
            y2 = y2 + dy2;
            yellowTeam(x2, y2);

            int randomInteger3 = (int)(Math.random()*8);
            switch (randomInteger3) {
                case 0:
                    dx3 = 0;
                    dy3 = -10;
                    break;
                case 1:
                    dx3 = 10;
                    dy3 = -10;
                    break;
                case 2:
                    dx3 = 10;
                    dy3 = 0;
                    break;
                case 3:
                    dx3 = 10;
                    dy3 = 10;
                    break;
                case 4:
                    dx3 = 0;
                    dy3 = 10;
                    break;
                case 5:
                    dx3 = -10;
                    dy3 = 10;
                    break;
                case 6:
                    dx3 = -10;
                    dy3 = 0;
                    break;
                default:
                    dx3 = -10;
                    dy3 = -10;
                    break;
            }
            if(y3 + dy3 < 300){
                dx3 = 0;
                dy3 = 5;
            }else if(x3 + dx3 < 385){
                dx3 = 5;
                dy3 = 0;
            }else if(y3 + dy3 > 400){
                dx3 = 0;
                dy3 = -5;
            }else if(x3 + dx3 > 600){
                dx3 = -5;
                dy3 = 0;
            }else if(x3 + dx3 > 550 && y3 + dy3 < 350){
                dx3 = -5;
                dy3 = 5;
            }
            x3 = x3 + dx3;
            y3 = y3 + dy3;
            yellowTeam(x3, y3);

            int randomInteger4 = (int)(Math.random()*10);
            switch (randomInteger4) {
                case 0:
                    dx4 = 0;
                    dy4 = -10;
                    break;
                case 1:
                    dx4 = 10;
                    dy4 = -10;
                    break;
                case 2:
                    dx4 = 10;
                    dy4 = 0;
                    break;
                case 3:
                    dx4 = 10;
                    dy4 = 10;
                    break;
                case 4:
                    dx4 = 0;
                    dy4 = 10;
                    break;
                case 5:
                    dx4 = -10;
                    dy4 = 10;
                    break;
                case 6:
                    dx4 = -10;
                    dy4 = 0;
                    break;
                case 7:
                    dx4 = -10;
                    dy4 = -10;
                    break;
                case 8:
                    dx4 = -10;
                    dy4 = -10;
                    break;
                default:
                    dx4 = -10;
                    dy4 = 0;
                    break;
            }
            if(x4 + dx4 > 500){
                dx4 = -5;
                dy4 = 0;
            }else if(y4 + dy4 < 300){
                dx4 = 0;
                dy4 = 5;
            }else if(x4 + dx4 < 250){
                dx4 = 5;
                dy4 = 0;
            }else if(y4 + dy4 > 400){
                dx4 = 0;
                dy4 = -5;
            }
            x4 = x4 + dx4;
            y4 = y4 + dy4;
            yellowTeam(x4, y4);

            int randomInteger5 = (int)(Math.random()*10);
            switch (randomInteger5) {
                case 0:
                    dx5 = 0;
                    dy5 = -10;
                    break;
                case 1:
                    dx5 = 10;
                    dy5 = -10;
                    break;
                case 2:
                    dx5 = 10;
                    dy5 = 0;
                    break;
                case 3:
                    dx5 = 10;
                    dy5 = 10;
                    break;
                case 4:
                    dx5 = 0;
                    dy5 = 10;
                    break;
                case 5:
                    dx5 = -10;
                    dy5 = 10;
                    break;
                case 6:
                    dx5 = -10;
                    dy5 = 0;
                    break;
                case 7:
                    dx5 = -10;
                    dy5 = -10;
                    break;
                case 8:
                    dx5 = -10;
                    dy5 = 10;
                    break;
                default:
                    dx5 = -10;
                    dy5 = 0;
                    break;
                
            }
            if(x5 + dx5 > 500){
                dx5 = -5;
                dy5 = 0;
            }else if(y5 + dy5 < 200){
                dx5 = 0;
                dy5 = 5;
            }else if(x5 + dx5 < 250){
                dx5 = 5;
                dy5 = 0;
            }else if(y5 + dy5 > 300){
                dx5 = 0;
                dy5 = -5;
            }
            x5 = x5 + dx5;
            y5 = y5 + dy5;
            yellowTeam(x5, y5);

            int randomInteger6 = (int)(Math.random()*2);
            switch (randomInteger6) {
                case 0:
                    dy6 = -10;
                    break;
                default:
                    dy6 = 10;
                    break;
            }
            if(y6 + dy6 > 330){
                dy6 = -5;
            }else if(y6 + dy6 < 270){
                dy6 = 5;
            }
            y6 = y6 + dy6;
            purpleTeam(x6, y6);

            int randomInteger7 = (int)(Math.random()*8);
            switch (randomInteger7) {
                case 0:
                    dx7 = 0;
                    dy7 = -10;
                    break;
                case 1:
                    dx7 = 10;
                    dy7 = -10;
                    break;
                case 2:
                    dx7 = 10;
                    dy7 = 0;
                    break;
                case 3:
                    dx7 = 10;
                    dy7 = 10;
                    break;
                case 4:
                    dx7 = 0;
                    dy7 = 10;
                    break;
                case 5:
                    dx7 = -10;
                    dy7 = 10;
                    break;
                case 6:
                    dx7 = -10;
                    dy7 = 0;
                    break;
                default:
                    dx7 = -10;
                    dy7 = -10;
                    break;
            }
            if(x7 + dx7 > 415){
                dx7 = -5;
                dy7 = 0;
            }else if(y7 + dy7 <200){
                dx7 = 0;
                dy7 = 5;
            }else if(x7 + dx7 < 200){
                dx7 = 5;
                dy7 = 0;
            }else if(x7 + dx7 < 250 && y7 + dy7 > 250){
                dx7 = 5;
                dy7 = -5;
            }else if(x7 + dx7 > 300){
                dx7 = 0;
                dy7 = -5;
            }else if(y7 + dy7 > 300){
                dx7 = 0;
                dy7 = -5;
            }
            x7 = x7 + dx7;
            y7 = y7 + dy7;
            purpleTeam(x7, y7);

            int randomInteger8 = (int)(Math.random()*8);
            switch (randomInteger8) {
                case 0:
                    dx8 = 0;
                    dy8 = -10;
                    break;
                case 1:
                    dx8 = 10;
                    dy8 = -10;
                    break;
                case 2:
                    dx8 = 10;
                    dy8 = 0;
                    break;
                case 3:
                    dx8 = 10;
                    dy8 = 10;
                    break;
                case 4:
                    dx8 = 0;
                    dy8 = 10;
                    break;
                case 5:
                    dx8 = -10;
                    dy8 = 10;
                    break;
                case 6:
                    dx8 = -10;
                    dy8 = 0;
                    break;
                default:
                    dx8 = -10;
                    dy8 = -10;
                    break;
            }
            if(x8 + dx8 > 415){
                dx8 = -5;
                dy8 = 0;
            }else if(y8 + dy8 > 400){
                dx8 = 0;
                dy8 = -5;
            }else if(x8 + dx8 < 200){
                dx8 = 5;
                dy8 = 0;
            }else if(x8 + dx8 < 250 && y8 + dy8 < 350){
                dx8 = 5;
                dy8 = 5;
            }else if(y8 + dy8 < 300){
                dx8 = 0;
                dy8 = 5;
            }
            x8 = x8 + dx8;
            y8 = y8 + dy8;
            purpleTeam(x8, y8);

            int randomInteger9 = (int)(Math.random()*10);
            switch (randomInteger9) {
                case 0:
                    dx9 = 0;
                    dy9 = -10;
                    break;
                case 1:
                    dx9 = 10;
                    dy9 = -10;
                    break;
                case 2:
                    dx9 = 10;
                    dy9 = 0;
                    break;
                case 3:
                    dx9 = 10;
                    dy9 = 10;
                    break;
                case 4:
                    dx9 = 0;
                    dy9 = 10;
                    break;
                case 5:
                    dx9 = -10;
                    dy9 = 10;
                    break;
                case 6:
                    dx9 = -10;
                    dy9 = 0;
                    break;
                case 7:
                    dx9 = -10;
                    dy9 = -10;
                    break;
                case 8:
                    dx9 = 10;
                    dy9 = -10;
                    break;
                default:
                    dx9 = 10;
                    dy9 = 0;
                    break;
            }
            if(x9 + dx9 < 300){
                dx9 = 5;
                dy9 = 0;
            }else if(y9 + dy9 < 300){
                dx9 = 0;
                dy9 = 5;
            }else if(x9 + dx9 > 550){
                dx9 = -5;
                dy9 = 0;
            }else if(y9 + dy9 > 400){
                dx9 = 0;
                dy9 = -5;
            }
            x9 = x9 + dx9;
            y9 = y9 + dy9;
            purpleTeam(x9, y9);

            int randomInteger10 = (int)(Math.random()*10);
            switch (randomInteger10) {
                case 0:
                    dx10 = 0;
                    dy10 = -10;
                    break;
                case 1:
                    dx10 = 10;
                    dy10 = -10;
                    break;
                case 2:
                    dx10 = 10;
                    dy10 = 0;
                    break;
                case 3:
                    dx10 = 10;
                    dy10 = 10;
                    break;
                case 4:
                    dx10 = 0;
                    dy10 = 10;
                    break;
                case 5:
                    dx10 = -10;
                    dy10 = 10;
                    break;
                case 6:
                    dx10 = -10;
                    dy10 = 0;
                    break;
                case 7:
                    dx10 = -10;
                    dy10 = -10;
                    break;
                case 8:
                    dx10 = 10;
                    dy10 = 10;
                    break;
                default:
                    dx10 = 10;
                    dy10 = 0;
                    break;
            }
            if (x10 + dx10 < 300){
                dx10 = 5;
                dy10 = 0;
            }else if(y10 + dy10 > 300){
                dx10 = 0;
                dy10 = -5;
            }else if(x10 + dx10 > 550){
                dx10 = -5;
                dy10 = 0;
            }else if(y10 + dy10 < 200){
                dx10 = 0;
                dy10 = 5;
            }
            x10 = x10 + dx10;
            y10 = y10 + dy10;
            purpleTeam(x10, y10);
        }
    }
    
    protected void pitch() {
        setFillColour(Color.SKYBLUE);                   //changing the colour to sky blue until a next change of colour
        setPenWidth(0.0);                               //setting the pen width to 0 so that we don't see the line
        drawPolygon(0,0, 800,0, 800,600, 0,600);        // represents the sky in the background
        setFillColour(Color.LIMEGREEN);  
        setPenWidth(2.0);                               //setting the pen width to 2 so that it is thicker
        setPenColour(Color.ALICEBLUE);   
        drawPolygon(400,200, 600,200, 600,400, 400,400);    //from here
        drawPolygon(400,200, 400,400, 200,400, 200,200);
        drawArc(400, 300, 50, 0, 360);
        drawPolygon(200,225, 275,225, 275,375, 200,375);
        drawPolygon(600,225, 525,225, 525,375, 600,375);
        drawArc(200, 300, 50, 270, 180);
        drawArc(600, 300, 50,90, 180);

        setPenWidth(2.0);
        setFillColour(Color.WHITE);
        drawArc(400, 300, 3, 0, 360);
        drawArc(265, 300, 3, 0, 360);
        drawArc(535, 300, 3, 0, 360);

        drawArc(200, 200, 7, 270, 90);
        drawArc(600, 200, 7, 180,90);
        drawArc(600, 400, 7, 90, 90);
        drawArc(200, 400, 7, 0, 90);                        //to here, it represents the football pitch

        setFillColour(Color.LIGHTGREY);
        drawArc(200, 200, 100, 90, 90);                         //from here
        drawArc(600, 200, 100, 0, 90);
        drawArc(600, 400, 100, 270, 90);
        drawArc(200, 400, 100, 180, 90);
        drawLine(200,100, 600,100);
        drawLine(200,500, 600,500);
        drawLine(100,200, 100, 400);
        drawLine(700,200, 700,400);

        setPenWidth(0.0);
        drawPolygon(100,200, 100,400, 200,400, 200, 200);
        drawPolygon(200,400, 200,500, 600,500, 600,400);
        drawPolygon(600,400, 700,400, 700,200, 600,200);
        drawPolygon(600,200, 600,100, 200,100, 200,200);        //to here, it represents the stadium

        setPenWidth(1.0);
        setFillColour(Color.WHITE);
        drawPolygon(200,275, 200,325, 190,325, 190,275);            // these two lines are the goals
        drawPolygon(600,275, 600,325, 610,325, 610,275);


        for(int x1 = 220; x1 < 600; x1 = x1 + 20){                  //this loops will draw the fans of the players playing
            for(int y1 = 110; y1 <205; y1 = y1 + 25){
                yellowFan(x1, y1);
            }
        }
        for(int x2 = 220; x2 < 600; x2 = x2 +20){
            for(int y2 = 410; y2 < 505; y2 = y2 + 25){
                purpleFan(x2, y2);
            }
        }
        for(int x3 = 620; x3 < 700; x3 = x3 + 20){
            for(int y3 = 210; y3 < 410; y3 = y3 + 25){
                purpleFan(x3, y3);
            }
        }
        for(int x4 = 120; x4 < 200; x4 = x4 + 20){
            for(int y4 = 210; y4 < 410; y4 = y4 + 25){
                yellowFan(x4, y4);
            }
        }
    }
    
    protected void purpleTeam(int j, int k) {               //this is the drawing we are using for every purple player in the team
        setPenColour(Color.BLACK);
        setFillColour(Color.ANTIQUEWHITE);
        drawArc(j, k, 5, 0, 360);
        setFillColour(Color.BLUEVIOLET);
        drawArc(j, k + 10, 7, 0, 180);
    }
    
    protected void yellowTeam(int j, int k) {               //this is the drawing we are using for every yellow player in the team
        setPenColour(Color.BLACK);
        setFillColour(Color.ANTIQUEWHITE);
        drawArc(j, k, 5, 0, 360);
        setFillColour(Color.YELLOW);
        drawArc(j, k + 10, 7, 0, 180);
    }
    
    protected void purpleFan(int j, int k) {                //this is the drawing we are using for every purple fan in the bleachers
        setPenColour(Color.WHITE);
        setFillColour(Color.ANTIQUEWHITE);
        drawArc(j, k, 5, 0, 360);
        setFillColour(Color.BLUEVIOLET);
        drawArc(j, k + 10, 7, 0, 180);
    }
    
    protected void yellowFan(int j, int k) {                //this is the drawing we are using for every yellow fan in the bleachers
        setPenColour(Color.WHITE);
        setFillColour(Color.ANTIQUEWHITE);
        drawArc(j, k, 5, 0, 360);
        setFillColour(Color.YELLOW);
        drawArc(j, k + 10, 7, 0, 180);
    }
    
    protected void ball(int j, int k) {                     //this is the drawing we are using for the ball
        setFillColour(Color.WHITE);
        setPenColour(Color.BLACK);
        drawArc(j, k, 4, 0, 360);
        setFillColour(Color.BLACK);
        drawArc(j+1, k+1, 0.1, 0, 360);
        drawArc(j+3, k+3, 0.1, 0, 360);
        drawArc(j, k+2, 0.1, 0, 360);
        drawArc(j-1, k+1, 0.1, 0, 360);
        drawArc(j-3, k+3, 0.1, 0, 360);
        drawArc(j-2, k, 0.1, 0, 360);
        drawArc(j-1, k-1, 0.1, 0, 360);
        drawArc(j-3, k-3, 0.1, 0, 360);
        drawArc(j, k-2, 0.1, 0, 360);
        drawArc(j+1, k-1, 0.1, 0, 360);
        drawArc(j+3, k+3, 0.1, 0, 360);
        drawArc(j+2, k, 0.1, 0, 360);
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
