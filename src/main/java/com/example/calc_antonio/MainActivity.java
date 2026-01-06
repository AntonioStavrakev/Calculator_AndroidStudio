package com.example.calc_antonio;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import org.mariuszgromada.math.mxparser.*;

public class MainActivity extends AppCompatActivity {

    private EditText display;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.textView);
        display.setShowSoftInputOnFocus(false);

        display.setOnClickListener(v -> {
            if(getString(R.string.display).equals(display.getText().toString())){
                display.setText("");
            }
        });

        findViewById(R.id.zero0).setOnClickListener(v -> updateText("0"));
        findViewById(R.id.one1).setOnClickListener(v -> updateText("1"));
        findViewById(R.id.two2).setOnClickListener(v -> updateText("2"));
        findViewById(R.id.three3).setOnClickListener(v -> updateText("3"));
        findViewById(R.id.four4).setOnClickListener(v -> updateText("4"));
        findViewById(R.id.five5).setOnClickListener(v -> updateText("5"));
        findViewById(R.id.six6).setOnClickListener(v -> updateText("6"));
        findViewById(R.id.seven7).setOnClickListener(v -> updateText("7"));
        findViewById(R.id.eight8).setOnClickListener(v -> updateText("8"));
        findViewById(R.id.nine9).setOnClickListener(v -> updateText("9"));

        findViewById(R.id.addBTN).setOnClickListener(v -> updateText("+"));
        findViewById(R.id.subtractBTN).setOnClickListener(v -> updateText("-"));
        findViewById(R.id.multiplyBTN).setOnClickListener(v -> updateText("*"));
        findViewById(R.id.divideBTN).setOnClickListener(v -> updateText("/"));
        findViewById(R.id.exponentBTN).setOnClickListener(v -> updateText("^"));

        findViewById(R.id.pointBTN).setOnClickListener(v -> updateText("."));
        findViewById(R.id.clearBTN).setOnClickListener(v -> display.setText(""));

        findViewById(R.id.parenthesesBTN).setOnClickListener(v -> {
            int cursorPos = display.getSelectionStart();
            int openParen = 0;
            int closeParen = 0;
            int textLen = display.getText().length();

            for(int i = 0; i < cursorPos; i++){
                if(display.getText().toString().substring(i, i+1).equals("(")){
                    openParen += 1;
                }
                if(display.getText().toString().substring(i, i+1).equals(")")){
                    closeParen += 1;
                }
            }
            if(openParen == closeParen || display.getText().toString().substring(textLen-1, textLen).equals("(")){
                updateText("(");
            } else if(closeParen < openParen && !display.getText().toString().substring(textLen-1, textLen).equals("(")){
                updateText(")");
            }
            display.setSelection(cursorPos + 1);
        });

        findViewById(R.id.equalsBTN).setOnClickListener(v -> {
            String userExp = display.getText().toString();
            Expression exp = new Expression(userExp);
            String result = String.valueOf(exp.calculate());
            display.setText(result);
            display.setSelection(result.length());
        });

        ImageButton backspaceButton = findViewById(R.id.button22);
        backspaceButton.setOnClickListener(v -> {
            int cursorPos = display.getSelectionStart();
            int textLen = display.getText().length();
            if(cursorPos != 0 && textLen != 0){
                SpannableStringBuilder selection = (SpannableStringBuilder) display.getText();
                selection.replace(cursorPos - 1, cursorPos, "");
                display.setText(selection);
                display.setSelection(cursorPos - 1);
            }
        });

        findViewById(R.id.plusMinusBTN).setOnClickListener(v -> {
             String currentText = display.getText().toString();
            if (currentText.length() > 0) {
                if (currentText.startsWith("-")) {
                    display.setText(currentText.substring(1));
                } else {
                    display.setText("-" + currentText);
                }
                display.setSelection(display.getText().length());
            }
        });
    }

    private void updateText(String strToAdd){
        String oldStr = display.getText().toString();
        int cursorPos = display.getSelectionStart();
        String leftStr = oldStr.substring(0, cursorPos);
        String rightStr = oldStr.substring(cursorPos);
        if(getString(R.string.display).equals(display.getText().toString())){
            display.setText(strToAdd);
        } else{
            display.setText(String.format("%s%s%s", leftStr, strToAdd, rightStr));
            display.setSelection(cursorPos + 1);
        }
    }
}
