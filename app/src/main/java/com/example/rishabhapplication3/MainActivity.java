package com.example.rishabhapplication3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText text;

    Button btnadd, btnsub, btnmul, btndiv, btnequal, btnclear;
    Button btn0, btn1, btn2, btn3, btn4;
    Button btn5, btn6, btn7, btn8, btn9;

    int ans = 0, curr = 0;
    char ope = ' ';

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        text = findViewById(R.id.textbox1);

        btnclear = findViewById(R.id.buttonClear);
        btnequal = findViewById(R.id.buttonEqual);

        btnadd = findViewById(R.id.buttonAddition);
        btnsub = findViewById(R.id.buttonSubtraction);
        btnmul = findViewById(R.id.buttonMultiply);
        btndiv = findViewById(R.id.buttonDivide);

        btn0 = findViewById(R.id.button0);
        btn1 = findViewById(R.id.button1);
        btn2 = findViewById(R.id.button2);
        btn3 = findViewById(R.id.button3);
        btn4 = findViewById(R.id.button4);
        btn5 = findViewById(R.id.button5);
        btn6 = findViewById(R.id.button6);
        btn7 = findViewById(R.id.button7);
        btn8 = findViewById(R.id.button8);
        btn9 = findViewById(R.id.button9);

        btn0.setOnClickListener(v -> addNumber(0));
        btn1.setOnClickListener(v -> addNumber(1));
        btn2.setOnClickListener(v -> addNumber(2));
        btn3.setOnClickListener(v -> addNumber(3));
        btn4.setOnClickListener(v -> addNumber(4));
        btn5.setOnClickListener(v -> addNumber(5));
        btn6.setOnClickListener(v -> addNumber(6));
        btn7.setOnClickListener(v -> addNumber(7));
        btn8.setOnClickListener(v -> addNumber(8));
        btn9.setOnClickListener(v -> addNumber(9));

        btnadd.setOnClickListener(v -> setOperator('+'));
        btnsub.setOnClickListener(v -> setOperator('-'));
        btnmul.setOnClickListener(v -> setOperator('*'));
        btndiv.setOnClickListener(v -> setOperator('/'));

        btnequal.setOnClickListener(v -> calculate());

        btnclear.setOnClickListener(v -> {
            text.setText("");
            ans = 0;
            curr = 0;
            ope = ' ';
        });
    }

    private void addNumber(int num) {
        curr = curr * 10 + num;
        text.setText(String.valueOf(curr));
    }

    void setOperator(char op) {
        if (ope != ' ') {
            calculate();
        } else {
            ans = curr;
        }

        ope = op;
        curr = 0;

        text.setText(String.valueOf(op));
    }

    private void calculate() {

        switch (ope) {

            case '+':
                ans = ans + curr;
                break;

            case '-':
                ans = ans - curr;
                break;

            case '*':
                ans = ans * curr;
                break;

            case '/':
                if (curr == 0) {
                    text.setText("Cannot divide by 0");
                    ans = 0;
                    curr = 0;
                    ope = ' ';
                    return;
                }
                ans = ans / curr;
                break;

            default:
                return;
        }

        text.setText(String.valueOf(ans));

        curr = ans;
        ope = ' ';
    }
}

