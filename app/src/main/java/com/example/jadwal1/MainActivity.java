package com.example.jadwal1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.jadwal1.R;

public class MainActivity extends AppCompatActivity {
    private TextView right,mark;
    private int rightCount;

    private int streak;
    private int markc;
    private TextView wrong;
    private int wrongCount;
    //------------------
    private TextView num1;
    private TextView num2;
    //------------------
    private Button single;
    private Button till20;
    private Button challenge;
    private Button check;
    //------------------
private boolean t=false,c=false,k=false;
    private EditText answer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        rightCount=0;
        wrongCount=0;
        mark=findViewById(R.id.mark);
        right=findViewById(R.id.rightId);
        wrong=findViewById(R.id.wrongId);
        num1=findViewById(R.id.num1Id);
        num2=findViewById(R.id.num2Id);
        single=findViewById(R.id.singleId);
        till20=findViewById(R.id.till20Id);
        challenge=findViewById(R.id.chalngeId);
        check=findViewById(R.id.checkId);
        answer=findViewById(R.id.answerId);
        single.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int Num10 =  (int)(Math.random() * 10)+1;
                num1.setText(String.valueOf(Num10));
                int Num01 =  (int)(Math.random() * 10)+1;
                num2.setText(String.valueOf(Num01));
                c=true;}
        });
        till20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(markc>=10){
                int Num10 =  (int)(Math.random() * (20-10) + 10);
                num1.setText((Num10+""));
                int Num01 =  (int)(Math.random() * (10) + 10);
                num2.setText(Num01+"");
                    t=true;}
                else{
                Toast.makeText(MainActivity.this, "You have to get atleast 10 right to play", Toast.LENGTH_LONG).show();}}
        });
        challenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(markc>=20){
                int Num10 =  (int)(Math.random() * 81)+20;
                num1.setText(Num10+"");
                int Num01 =  (int)(Math.random() * 81)+20;
                num2.setText(Num01+"");
                    k=true;}
            else{
                Toast.makeText(MainActivity.this, "You have to get atleast 20 right to play", Toast.LENGTH_LONG).show();
            }}
        });
        check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String answerText=answer.getText().toString();
                if (answerText.isEmpty()){
                    Toast.makeText(MainActivity.this, "Please Enter Answer", Toast.LENGTH_LONG).show();
                    return;
                }
                if (num1.getText().toString().isEmpty() || num2.getText().toString().isEmpty()){
                    Toast.makeText(MainActivity.this, "Please Select Mode", Toast.LENGTH_LONG).show();
                    return;
                }
                    if ((Integer.parseInt(num1.getText().toString()) * Integer.parseInt(num2.getText().toString())) == Integer.parseInt(answer.getText().toString())) {
                    rightCount += 1;
                    right.setText(String.valueOf("Right Count: " + rightCount));
                    answer.setText("");
                    Toast.makeText(MainActivity.this, "Correct", Toast.LENGTH_LONG).show();
                    num1.setText("Random Number 1");
                    num2.setText("Random Number 2");
                    if (c==true)
                        markc+=2;
                    if (t==true)
                        markc+=5;
                    if(k==true)
                        markc+=10;
                    mark.setText(String.valueOf("Mark : " + markc));
                    }
                 else {
                    wrongCount++;
                    rightCount=0;
                    right.setText(String.valueOf("Right Count: " + rightCount));
                    wrong.setText(String.valueOf("Wrong Count: " + wrongCount));
                        num1.setText("Random Number 1");
                        num2.setText("Random Number 2");
                    Toast.makeText(MainActivity.this, "Wrong", Toast.LENGTH_LONG).show();
                    answer.setText("");
                 }
            }
        });

    }}