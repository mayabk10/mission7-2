package com.example.mission7_tictactoe;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class AgainstComputer extends AppCompatActivity {
    private  static final int[] IDArray={R.id.imageView1,R.id.imageView2,R.id.imageView3,R.id.imageView4
            ,R.id.imageView5,R.id.imageView6,R.id.imageView7,R.id.imageView8,R.id.imageView9};
    private ImageView[] imageViews;
    private int turn;
    private Win[] wins;
    private  Square[] squares;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_against_computer);
        imageViews = new ImageView[9];
        squares = new Square[9];
        wins = new Win[8];
        wins[0] = new Win(0,1,2);
        wins[1] = new Win(0,3,6);
        wins[2] = new Win(0,4,8);
        wins[3] = new Win(1,4,7);
        wins[4] = new Win(2,5,8);
        wins[5] = new Win(2,4,6);
        wins[6] = new Win(3,4,5);
        wins[7] = new Win(6,7,8);
        turn=0;
        for(int i=0;i<9;i++){
            imageViews[i] = findViewById(IDArray[i]);
            squares[i] = Square.EMPTY;
        }



        for(int i=0;i<9;i++){
            int j=i;
            imageViews[i].setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    if (squares[j]==Square.EMPTY){
                        if(turn %2==0){
                            imageViews[j].setImageResource(R.drawable.x);
                            squares[j] = Square.X;
                            if(CheckWin(j)){
                                Toast.makeText(AgainstComputer.this,"player x won", Toast.LENGTH_SHORT).show();
                                for (int k = 0; k < 9; k++) {
                                    imageViews[k].setImageResource(R.drawable.x);
                                    squares[k] = Square.X;
                                }
                            }else{
                            turn++;
                            Play();}
                        }
                        else{
                            imageViews[j].setImageResource(R.drawable.o);
                            squares[j] = Square.O;
                            if(CheckWin(j)){
                                Toast.makeText(AgainstComputer.this,"player o won", Toast.LENGTH_SHORT).show();
                                for (int l = 0; l < 9; l++) {
                                    imageViews[l].setImageResource(R.drawable.o);
                                    squares[l] = Square.O;
                                }
                            }
                            turn++;
                        }

                    }




                }
            });
        }

    }
    public void Play(){

        Random random = new Random();
        int number = random.nextInt(9);
        if (squares[number]==Square.EMPTY)
        imageViews[number].performClick();
        else {
            Play();
        }

    }
    public boolean CheckWin(int j){
        for(int i=0;i<8;i++){
            if(wins[i].IsIncluded(j)){
                if(squares[wins[i].getWins()[0]]==squares[wins[i].getWins()[1]] &&
                        squares[wins[i].getWins()[0]]==squares[wins[i].getWins()[2]]){
                    return true;
                }
            }
        }
        return false;
    }
}