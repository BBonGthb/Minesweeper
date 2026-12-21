package com.example.minesweeper;

public class Sqr {
    public int x;
    public int y;
    public boolean isBomb;
    public Sqr(int x,int y,boolean isBomb){
        this.x = x;
        this.y = y;
        this.isBomb = false;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isBomb() {
        return isBomb;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setBomb(boolean bomb) {
        isBomb = bomb;
    }
}
