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
package javaapp10.canvas;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.paint.Color; 
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.shape.Arc;
import javafx.scene.shape.Circle;
import javafx.scene.shape.CubicCurve;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Shape;
import javafx.stage.Stage;
import javafx.util.Duration;


/**
 * The JavaApp10Canvas is a class that provides basic drawing routines.
 * Typically this class is extended with an example of how given by the Draw class.
 * 
 * @property theStage   This is where all the scenes will be placed
 * @property scenes     An array of scenes which will be shown in order
 * @property scene      The currently active scene
 * 
 * @property defaultColour  The pen colour if none is provided
 * @property fillColour     The fill colour used for closed shapes, the default is null
 * @property theWidth       The width of the pen
 * @property opaque         The opacity of the colour used for both pen and fill
 *                          A value of 0.0 is transparent
 *                          A value of 1.0 is fully opaque
 * 
 * @property delay          The time delay in seconds between scenes
 * @property frameCount     The number of scenes that exist
 * @property frameCounter   The current scene
 * 
 * @author graeme
 * @editor Santiago Piovesanel Lain
 * Grade 9, ISY
 * Feb. 14, 2020
 */
public class JavaApp10Canvas extends Application {
    Stage theStage;
    protected Scene scenes[];
    protected Scene scene;
    // pen styling
    Color defaultColour;
    double theWidth;
    Color fillColour;
    double opaque;
    // Slides and transition time
    protected int delay;
    protected int frameCount;
    int frameCounter;

    /**
     * 
     * After launching the application this is the first method that will be called
     * This call is done automatically and should be used to set the values for the 
     * frame count and delay
     */
    @Override
    public void init(){
        frameCount=1;
        delay = 5;
    }
    

    /**
     * @param primaryStage the stage upon which everything will be displayed
     * @throws java.lang.InterruptedException
     * 
     * This will be called after the init() method and will initialise the 
     * properties that are not set up by init().
     * 
     * It will create and initialise each of the scenes that are required, and set 
     * the active scene to the first one in the list.
     * 
     * It will then call the method instructions() which should be overridden
     * in the application.
     * 
     * Next it will set up a timer for each scene to be triggered based on 
     * the delay time.
     * 
     * Finally it will place the first scene on the stage and show that scene.
     */
    @Override
    public final void start(Stage primaryStage) throws InterruptedException {
        theStage = primaryStage;
        primaryStage.setTitle("Canvas");
        defaultColour = Color.BURLYWOOD;
        theWidth = 1.0;
        fillColour = null;
        opaque = 1.0;

        scenes = new Scene[frameCount];
        for (int i=0; i<frameCount; i++){
            Group root = new Group();
            scenes[i] = new Scene(root, 800, 600, Color.IVORY);
        }
        scene = scenes[0];

        instructions();
        if (frameCount > 1){
            frameCounter=1;
            Timeline timeline = setTimeLine();
            timeline.play();
        }
        primaryStage.setScene(scenes[0]);
        primaryStage.show();
    }

    /**
     * Method to set up the time for each scene. It calls itself recursively
     * so that when the delay time for once scene has completed then the next 
     * scene is displayed and the timer starts for that scene.
     * @return the Timeline for all the scenes
     */
    private Timeline setTimeLine(){
        Timeline timeline = new Timeline();
            timeline.getKeyFrames().addAll(
                new KeyFrame(new Duration(delay*1000)) // set increments of delay seconds
            );
            timeline.setOnFinished((ActionEvent event) -> {
                Scene nextScene;
                nextScene = scenes[frameCounter];
                theStage.setScene(nextScene);
                frameCounter++;
                if (frameCounter<frameCount){
                    setTimeLine().play();
                }
        });
        return timeline;
        
    }
    
    /**
     * An example of what the instructions method could look like. For a more 
     * detailed example see the Draw class.
     */
    protected void instructions(){
        setPenWidth(1);
        setPenColour(Color.BURLYWOOD);
        drawLine(10, 50, 790, 550);
        drawLine(10, 550, 790, 50, Color.CORAL);
        drawLine(10, 300, 790, 300);
        drawLine(400, 10, 400, 590);
        drawCurve(10, 50, 790, 550, Color.BURLYWOOD);
        drawCurve(10, 550, 790, 50, Color.CORAL);
        drawCurve(10, 300, 790, 300, Color.BLUE);
        drawCurve(400, 50, 400, 550, Color.GREEN);
        for (int x = 10; x<800; x+=10){
            for (int y = 10; y<600; y+=10){
                drawPoint(x, y, Color.BLACK);
            }
        }
        setPenWidth(0.5);
        setFillColour(Color.BLUEVIOLET);
        drawArc(400,300,5,0,360);
        setPenColour(Color.ORANGE);
        setPenWidth(2);
        setOpaque(0.4);
        setFillColour(Color.PERU);
        drawPolygon(400,400,
                    430,330,
                    500,300,
                    430,270,
                    400,200,
                    370,270,
                    300,300,
                    370,330);
    }
    
    /**
     * Method that will draw a straight line between the start and end coordinates.
     * This line will be added to the current scene and it will be drawn using
     * the default pen colour and width.
     * @param xStart    The x-coordinate of the starting position
     * @param yStart    The y-coordinate of the starting position
     * @param xEnd      The x-coordinate of the ending position
     * @param yEnd      The y-coordinate of the ending position
     * @return          The line that has been created
     */
    protected Shape drawLine(double xStart, double yStart, double xEnd, double yEnd){
        return drawLine(xStart, yStart, xEnd, yEnd, defaultColour);
    }
    /**
     * Method that will draw a straight line between the start and end coordinates.
     * This line will be added to the current scene and it will be drawn using
     * the pen colour passed in, but will use the default pen width.
     * @param xStart    The x-coordinate of the starting position
     * @param yStart    The y-coordinate of the starting position
     * @param xEnd      The x-coordinate of the ending position
     * @param yEnd      The y-coordinate of the ending position
     * @param colour    The pen colour that is to be used
     * @return          The line that has been created
     */
    protected Shape drawLine(double xStart, double yStart, double xEnd, double yEnd, Color colour){
        Line line = new Line(xStart, yStart, xEnd, yEnd);
        line.setStroke(getColour(colour));
        line.setStrokeWidth(theWidth);
        Group canvas = (Group) scene.getRoot();
        canvas.getChildren().add(line);
        return line;
    }
    
    /**
     * Method that will draw a curved line between the start and end coordinates.
     * This curve will be added to the current scene and it will be drawn using
     * the default pen colour and width. The fill is explicitely set to null.
     * @param xStart    The x-coordinate of the starting position
     * @param yStart    The y-coordinate of the starting position
     * @param xEnd      The x-coordinate of the ending position
     * @param yEnd      The y-coordinate of the ending position
     * @return          The line that has been created
     */
    protected Shape drawCurve(double xStart, double yStart, double xEnd, double yEnd){
        return drawCurve(xStart, yStart, xEnd, yEnd, defaultColour);
    }
    /**
     * Method that will draw a curved line between the start and end coordinates.
     * This curve will be added to the current scene and it will be drawn using
     * the pen colour passed in, but will use the default pen width. The fill is
     * explicitely set to null.
     * @param xStart    The x-coordinate of the starting position
     * @param yStart    The y-coordinate of the starting position
     * @param xEnd      The x-coordinate of the ending position
     * @param yEnd      The y-coordinate of the ending position
     * @param colour    The pen colour that is to be used
     * @return          The line that has been created
     */
    protected Shape drawCurve(double xStart, double yStart, double xEnd, double yEnd, Color colour){
        double xOffset, yOffset;
        xOffset = (xEnd-xStart)*.25;
        if ((xOffset< 50)&&(xOffset>=0)){xOffset=50;}
        if ((xOffset> -50)&&(xOffset<0)){xOffset=-50;}
        yOffset = (yEnd-yStart)*.25;
        if ((yOffset< 50)&&(yOffset>=0)){yOffset=50;}
        if ((yOffset> -50)&&(yOffset<0)){yOffset=-50;}
        CubicCurve cubic = new CubicCurve(xStart,
                                          yStart,
                                          xStart + xOffset,
                                          yEnd - yOffset,
                                          xEnd - xOffset,
                                          yStart + yOffset,
                                          xEnd,
                                          yEnd);
        cubic.setStroke(getColour(colour));
        cubic.setStrokeWidth(theWidth);
        cubic.setFill(null);
        Group canvas = (Group) scene.getRoot();
        canvas.getChildren().add(cubic);
        return cubic;
    }
    
    /**
     * This will create a circle of a radius of 0.2 at the coordinates passed in.
     * This point will be added to the current scene and it will be drawn using
     * the default pen colour and width.
     * @param x    The x-coordinate of the point
     * @param y    The y-coordinate of the point
     * @return     The point that has been created
     */
    protected Shape drawPoint(double x, double y){
        return drawPoint(x, y, defaultColour);
    }
    /**
     * This will create a circle of a radius of 0.2 at the coordinates passed in.
     * This point will be added to the current scene and it will be drawn using
     * the default pen colour and width.
     * @param x         The x-coordinate of the point
     * @param y         The y-coordinate of the point
     * @param colour    The pen colour that is to be used
     * @return          The point that has been created
     */
    protected Shape drawPoint(double x, double y, Color colour){
        Circle circle = new Circle(x, y, 0.2);
        circle.setStroke(getColour(colour));
        circle.setStrokeWidth(theWidth);
        Group canvas = (Group) scene.getRoot();
        canvas.getChildren().add(circle);
        return circle;
    }
    
    /**
     * This will create an arc centred on the coordinates with a given radius.
     * The arc is of a circle and starts pointing East and turns anticlockwise.
     * This arc will be added to the current scene and it will be drawn using
     * the default pen colour and width.
     * @param xCentre    The x-coordinate of the centre
     * @param yCentre    The y-coordinate of the centre
     * @param radius     The radius of the arc
     * @param angleStart The starting angle
     * @param angle      The angle or turn
     * @return           The arc that has been created
     */
    protected Shape drawArc(double xCentre, double yCentre, double radius, double angleStart, double angle){
        return drawArc(xCentre, yCentre, radius, angleStart, angle, defaultColour);
    }
    /**
     * This will create an arc centred on the coordinates with a given radius.
     * The arc is of a circle and starts pointing East and turns anticlockwise.
     * This arc will be added to the current scene and it will be drawn using
     * the pen colour passed in, but will use the default pen width.
     * @param xCentre    The x-coordinate of the centre
     * @param yCentre    The y-coordinate of the centre
     * @param radius     The radius of the arc
     * @param angleStart The starting angle
     * @param angle      The angle or turn
     * @param colour     The point that has been created
     * @return           The arc that has been created
     */
    protected Shape drawArc(double xCentre, double yCentre, double radius, double angleStart, double angle, Color colour){
        Arc arc = new Arc(xCentre, yCentre, radius, radius, angleStart, angle);
        arc.setStroke(getColour(colour));
        arc.setStrokeWidth(theWidth);
        
        arc.setFill(getColour(fillColour));
        Group canvas = (Group) scene.getRoot();
        canvas.getChildren().add(arc);
        return arc;
    }
    
    /**
     * This will create a polygon using the group of coordinates passed in.
     * The polygon will be closed, so a line will be drawn between the first
     * and last coordinates. This polygon will be added to the current scene
     * and it will be drawn using the default pen colour and width.
     * 
     * @param points    A list of coordinates, these should be given in pairs
     *                  first the x coordinate and then the y-coordinate
     * @return          The polygon that has been created
     */
    protected Shape drawPolygon(double... points){
        Polygon polygon = new Polygon(points);
        polygon.setStroke(getColour(defaultColour));
        polygon.setStrokeWidth(theWidth);
        
        polygon.setFill(getColour(fillColour));
        Group canvas = (Group) scene.getRoot();
        canvas.getChildren().add(polygon);
        return polygon;
    }
    
   
    /**
     * Set the default pen colour to the colour passed in.
     * @param colour 
     */
    protected void setPenColour(Color colour){
        defaultColour = colour;
    }
    /**
     * Set the pen width to the width passed in.
     * @param width 
     */
    protected void setPenWidth(double width){
        theWidth = width;
    }
    /**
     * Set the default fill colour to the colour passed in
     * @param colour 
     */
    protected void setFillColour(Color colour){
        fillColour = colour;
    }
    /**
     * Set the opaque level to the value passed.
     * The Opacity should be between 0.0 (fully transparent) 
     *                           and 1.0 (fully opaque)
     * @param opaqueLevel 
     */
    protected void setOpaque(double opaqueLevel){
        opaque = opaqueLevel;
    }
    /**
     * Method used to get the colour if necessary add an opaque value to it
     * @param colour
     * @return      The opaque colour
     */
    private Color getColour(Color colour){
        if (opaque == 1.0){
            return colour;
        } else {
            return Color.color(colour.getRed(),colour.getGreen(), colour.getBlue(), opaque);
        }
    }
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
