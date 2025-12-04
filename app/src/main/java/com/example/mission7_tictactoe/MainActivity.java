package com.example.mission7_tictactoe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
private  static final int[] IDArray={R.id.imageView1,R.id.imageView2,R.id.imageView3,R.id.imageView4
        ,R.id.imageView5,R.id.imageView6,R.id.imageView7,R.id.imageView8,R.id.imageView9};
private ImageView[] imageViews;
private int turn=0;
private Win[] wins;
private  Square[] squares;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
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
        Intent intent = getIntent();
        Bundle data = intent.getExtras();
        assert data != null;
        String player1 = intent.getStringExtra("player1");
        String player2 = intent.getStringExtra("player2");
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
                    }
                    else{
                        imageViews[j].setImageResource(R.drawable.o);
                        squares[j] = Square.O;
                    }

                    if(CheckWin(j)){
                        if(turn%2==0){
                            Toast.makeText(MainActivity.this,player1 + " won", Toast.LENGTH_SHORT).show();
                            for (int k = 0; k < 9; k++) {
                                imageViews[k].setImageResource(R.drawable.x);
                                squares[k] = Square.X;
                            }
                        }
                        else{
                            Toast.makeText(MainActivity.this, player2 + " won", Toast.LENGTH_SHORT).show();
                            for (int k = 0; k < 9; k++) {
                                imageViews[k].setImageResource(R.drawable.o);
                                squares[k] = Square.O;
                            }
                        }
                    }


                    turn++;
                }
              }
            });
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