package org.example.graphicstask2_2;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class EllipseDrawer {
    private Canvas canvas;
    private GraphicsContext gc;

    public EllipseDrawer(double width, double height) {
        this.canvas = new Canvas(width, height);
        this.gc = canvas.getGraphicsContext2D();
        clearCanvas();
    }

    public Canvas getCanvas() {
        return canvas;
    }

    public void clearCanvas() {
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }


    public void drawEllipse(double centerX, double centerY, double axisX, double axisY, Color color) {
        if (axisX <= 0 || axisY <= 0) {
            throw new IllegalArgumentException("Длины осей должны быть положительными");
        }

        gc.setStroke(color);
        gc.setLineWidth(1);


        int cx = (int) Math.round(centerX);
        int cy = (int) Math.round(centerY);
        int a = (int) Math.round(axisX / 2);
        int b = (int) Math.round(axisY / 2);

        drawEllipseBresenham(cx, cy, a, b);
    }


    private void drawEllipseBresenham(int cx, int cy, int a, int b) {
        int x = 0;
        int y = b;


        int a2 = a * a;
        int b2 = b * b;
        int twoA2 = 2 * a2;
        int twoB2 = 2 * b2;


        int p = (int) Math.round(b2 - a2 * b + 0.25 * a2);


        int dx = twoB2 * x;
        int dy = twoA2 * y;

        while (dx < dy) {
            plot4Points(cx, cy, x, y);

            x++;
            dx += twoB2;

            if (p < 0) {
                p += b2 + dx;
            } else {
                y--;
                dy -= twoA2;
                p += b2 + dx - dy;
            }
        }


        p = (int) Math.round(b2 * (x + 0.5) * (x + 0.5) + a2 * (y - 1) * (y - 1) - a2 * b2);


        while (y >= 0) {
            plot4Points(cx, cy, x, y);
            y--;
            dy -= twoA2;

            if (p > 0) {
                p += a2 - dy;
            } else {
                x++;
                dx += twoB2;
                p += a2 - dy + dx;
            }
        }
    }


    private void plot4Points(int cx, int cy, int x, int y) {
        if (x == 0 && y == 0) {

            plotPoint(cx, cy);
        } else if (x == 0) {

            plotPoint(cx, cy + y);
            plotPoint(cx, cy - y);
        } else if (y == 0) {

            plotPoint(cx + x, cy);
            plotPoint(cx - x, cy);
        } else {

            plotPoint(cx + x, cy + y);
            plotPoint(cx - x, cy + y);
            plotPoint(cx + x, cy - y);
            plotPoint(cx - x, cy - y);
        }
    }

    private void plotPoint(int x, int y) {
        gc.strokeLine(x, y, x, y);
    }
}