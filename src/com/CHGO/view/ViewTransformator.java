package com.CHGO.view;


import com.CHGO.model.Edge;
import com.CHGO.model.Point;
import com.CHGO.model.Quadrangle;
import com.CHGO.model.Triangle;

import java.util.ArrayList;

public class ViewTransformator {

    private double zoom = 1;

    private int panelHeight;

    private int panelWidth;

    public ViewTransformator(int panelHeight, int panelWidth) {
        this.panelHeight = panelHeight;
        this.panelWidth = panelWidth;
    }

    public ViewTransformator(double zoom, int panelHeight, int panelWidth) {
        this.zoom = zoom;
        this.panelHeight = panelHeight;
        this.panelWidth = panelWidth;
    }

     public Point transformToView(Point p) {
        int xView = p.getX() + panelWidth/2;
        int yView = panelHeight + (p.getY() - panelHeight/2);
        return new Point(xView, yView);
    }

    public ArrayList<Point> transformPointListToView(ArrayList<Point> pointList) {
        ArrayList<Point> viewPointList = new ArrayList<>();
        for (Point p:pointList) {
            viewPointList.add(transformToView(p));
        }
        return viewPointList;
    }

    public ArrayList<Edge> transformEdgeListToView( ArrayList<Edge> edgeList) {
        ArrayList<Edge> viewEdgeList = new ArrayList<>();
        for (Edge e: edgeList) {
            viewEdgeList.add(new Edge(transformToView(e.getFrom()), transformToView(e.getTo())));
        }
        return viewEdgeList;
    }

    public Edge transformEdgeToView( Edge e){
        return new Edge(transformToView(e.getFrom()),
                        transformToView(e.getTo()));
    }

    public Triangle transformTriangleToView( Triangle t){
        return new Triangle(transformToView(t.getA()),
                            transformToView(t.getB()),
                            transformToView(t.getC()));
    }

    public Quadrangle transformQuadrangleToView( Quadrangle q){
        return new Quadrangle(transformToView(q.getA()),
                              transformToView(q.getB()),
                              transformToView(q.getC()),
                              transformToView(q.getD()));
    }

    public Point transformToData( Point p) {
        int xView = p.getX() - panelWidth/2;
        int yView = panelHeight - (p.getY() + panelHeight/2);
        return new Point(xView, yView);
    }

     public ArrayList<Point> transformPointListToData( ArrayList<Point> pointList) {
        ArrayList<Point> dataPointList = new ArrayList<>();
        for (Point p:pointList) {
            dataPointList.add(transformToData(p));
        }
        return dataPointList;
    }

    public ArrayList<Edge> transformEdgeListToData( ArrayList<Edge> edgeList) {
        ArrayList<Edge> dataEdgeList = new ArrayList<>();
        for (Edge e: edgeList) {
            dataEdgeList.add(new Edge(transformToData(e.getFrom()), transformToData(e.getTo())));
        }
        return dataEdgeList;
    }

    public Edge transformEdgeToData( Edge e){
        return new Edge(transformToData(e.getFrom()),
                        transformToData(e.getTo()));
    }

    public Triangle transformTriangleToData( Triangle t){
        return new Triangle(transformToData(t.getA()),
                            transformToData(t.getB()),
                            transformToData(t.getC()));
    }

    public Quadrangle transformQuadrangleToData( Quadrangle q) {
        return new Quadrangle(transformToData(q.getA()),
                              transformToData(q.getB()),
                              transformToData(q.getC()),
                              transformToData(q.getD()));
    }

}
