package com.example.sudoku;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;

public class MemoDialog extends Dialog {

    private CustomButton customButton;
    private ToggleButton[] tBtns = new ToggleButton[10]; // 1~9

    public MemoDialog(@NonNull Context context, CustomButton customButton) {
        super(context);
        this.customButton = customButton;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog);

        initToggleButtons();

        Button btnOk = findViewById(R.id.btnOk);
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnCancel = findViewById(R.id.btnCancel);

        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (int i = 1; i <= 9; i++) {
                    customButton.setMemo(i, tBtns[i].isChecked());
                }
                dismiss();
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                customButton.removeAllMemos();
                dismiss();
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }

    private void initToggleButtons() {
        int[] ids = {
                0, R.id.tbtn1, R.id.tbtn2, R.id.tbtn3,
                R.id.tbtn4, R.id.tbtn5, R.id.tbtn6,
                R.id.tbtn7, R.id.tbtn8, R.id.tbtn9
        };

        for (int i = 1; i <= 9; i++) {
            tBtns[i] = findViewById(ids[i]);
            tBtns[i].setChecked(customButton.getMemoState(i));
        }
    }
}