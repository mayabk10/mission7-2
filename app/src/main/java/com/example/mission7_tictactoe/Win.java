package com.example.mission7_tictactoe;

public class Win {
    private int[] wins = new int[3];

    public Win(int win1,int win2,int win3) {
        this.wins[0] = win1;
        this.wins[1] = win2;
        this.wins[2] = win3;
    }

    public int[] getWins() {
        return this.wins;
    }

    public boolean IsIncluded(int num){
        for(int i=0;i<3;i++){
            if(num==this.wins[i]){
                return true;
            }
        }
        return false;
    }
}
