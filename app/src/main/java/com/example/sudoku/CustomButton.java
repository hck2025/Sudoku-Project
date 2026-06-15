package com.example.sudoku;

import android.content.Context;
import android.graphics.Color;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

public class CustomButton extends FrameLayout {
    private int row;
    private int col;
    private int value;
    private TextView textView;
    private boolean isInitial;

    private TableLayout memoLayout;
    private TextView[] memos = new TextView[10];
    private boolean[] memoState = new boolean[10];

    public CustomButton(Context context, int row, int col) {
        super(context);
        this.row = row;
        this.col = col;
        this.value = 0;
        this.isInitial = false;

        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        memoLayout = (TableLayout) layoutInflater.inflate(R.layout.memo, null);
        addView(memoLayout);

        int k = 1;
        for(int i = 0; i < 3; i++) {
            TableRow tableRow = (TableRow) memoLayout.getChildAt(i);
            for(int j = 0; j < 3; j++, k++) {
                if (k <= 9) {
                    memos[k] = (TextView) tableRow.getChildAt(j);
                }
            }
        }

        textView = new TextView(context);
        textView.setTextSize(18);
        textView.setGravity(Gravity.CENTER);
        textView.setTextColor(Color.BLACK);

        LayoutParams layoutParams = new LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.MATCH_PARENT
        );
        addView(textView, layoutParams);

        setClickable(true);
        setBackgroundResource(R.drawable.button_selector);
    }

    public void set(int a) {
        this.value = a;
        if (a == 0) {
            textView.setText("");
            memoLayout.setVisibility(VISIBLE);
        } else {
            textView.setText(String.valueOf(a));
            removeAllMemos();
        }

        if (!isInitial) {
            textView.setTextColor(Color.BLUE);
        } else {
            textView.setTextColor(Color.BLACK);
        }
    }

    public void setInitialValue(int a) {
        this.isInitial = true;
        set(a);
        textView.setTextColor(Color.BLACK);
        setClickable(false);
    }

    public void setMemo(int num, boolean checked) {
        if (num < 1 || num > 9) return;
        memoState[num] = checked;
        if (checked) {
            memos[num].setText(String.valueOf(num));
        } else {
            memos[num].setText("");
        }
    }

    public boolean getMemoState(int num) {
        return memoState[num];
    }

    public void removeAllMemos() {
        for (int i = 1; i <= 9; i++) {
            setMemo(i, false);
        }
    }

    public void setConflict() {
        setBackgroundColor(Color.RED);
    }

    public void unsetConflict() {
        setBackgroundResource(R.drawable.button_selector);
    }

    public int getValue() {
        return value;
    }
}
