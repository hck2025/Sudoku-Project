// 추가기능 : 난이도를 변경할 수 있는 라디오 버튼 추가. 기본 난이도는 중( < 0.5)

package com.example.sudoku;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TableLayout;
import android.widget.TableRow;
import static android.view.View.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TableLayout tableLayout;
    private TableLayout numPadTable;
    private CustomButton[][] buttons = new CustomButton[9][9];
    private Button resetButton;
    private RadioGroup difficultyRadioGroup;
    private BoardGenerator boardGenerator;
    private double difficultyRatio = 0.5;
    private int lastCheckedId;
    private CustomButton clickedButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tableLayout = findViewById(R.id.tableLayout);
        numPadTable = findViewById(R.id.numPadTable);
        resetButton = findViewById(R.id.resetButton);
        difficultyRadioGroup = findViewById(R.id.difficultyRadioGroup);

        lastCheckedId = R.id.rbMedium;
        difficultyRatio = 0.5;

        boardGenerator = new BoardGenerator();

        initNumPad();
        initRadioGroup();
        createBoard();

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boardGenerator = new BoardGenerator();
                createBoard();
            }
        });
    }

    private void initRadioGroup() {
        difficultyRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == lastCheckedId) return;

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("난이도 변경");
                builder.setMessage("난이도를 변경하시겠습니까? 변경과 동시에\n게임이 초기화됩니다.");

                builder.setPositiveButton("예", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        lastCheckedId = checkedId;

                        if (checkedId == R.id.rbHigh) {
                            difficultyRatio = 0.3;
                        } else if (checkedId == R.id.rbMedium) {
                            difficultyRatio = 0.5;
                        } else {
                            difficultyRatio = 0.7;
                        }

                        boardGenerator = new BoardGenerator();
                        createBoard();
                    }
                });

                builder.setNegativeButton("아니오", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        group.check(lastCheckedId);
                    }
                });

                builder.setCancelable(false);
                builder.show();
            }
        });
    }

    private void createBoard() {
        tableLayout.removeAllViews();
        numPadTable.setVisibility(INVISIBLE);

        for (int i = 0; i < 9; i++) {
            TableRow tableRow = new TableRow(this);
            tableRow.setLayoutParams(new TableLayout.LayoutParams(
                    TableLayout.LayoutParams.MATCH_PARENT,
                    0, 1.0f));

            for (int j = 0; j < 9; j++) {
                buttons[i][j] = new CustomButton(this, i, j);

                TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(
                        0,
                        TableRow.LayoutParams.MATCH_PARENT,
                        1.0f);

                int left = (j % 3 == 0) ? 3 : 1;
                int top = (i % 3 == 0) ? 3 : 1;
                int right = (j == 8) ? 3 : 1;
                int bottom = (i == 8) ? 3 : 1;

                layoutParams.setMargins(left, top, right, bottom);
                buttons[i][j].setLayoutParams(layoutParams);

                int number = boardGenerator.get(i, j);


                if (Math.random() < difficultyRatio) {
                    buttons[i][j].setInitialValue(number);
                } else {

                    final int row = i;
                    final int col = j;
                    buttons[i][j].setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            clickedButton = (CustomButton) v;
                            numPadTable.setVisibility(VISIBLE);
                        }
                    });

                    buttons[i][j].setOnLongClickListener(new View.OnLongClickListener() {
                        @Override
                        public boolean onLongClick(View v) {
                            CustomButton clickedButton = (CustomButton) v;
                            MemoDialog memoDialog = new MemoDialog(MainActivity.this, clickedButton);
                            memoDialog.show();
                            return true;
                        }
                    });
                }
                tableRow.addView(buttons[i][j]);
            }
            tableLayout.addView(tableRow);
        }

    }

    private void initNumPad() {
        int[] numIds = {
                R.id.num1, R.id.num2, R.id.num3,
                R.id.num4, R.id.num5, R.id.num6,
                R.id.num7, R.id.num8, R.id.num9
        };

        for (int i = 0; i < numIds.length; i++) {
            final int num = i + 1;
            findViewById(numIds[i]).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (clickedButton != null) {
                        clickedButton.set(num);
                        checkGameRules();
                        numPadTable.setVisibility(INVISIBLE);
                    }
                }
            });
        }

        findViewById(R.id.numDel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (clickedButton != null) {
                    clickedButton.set(0);
                    checkGameRules();
                    numPadTable.setVisibility(INVISIBLE);
                }
            }
        });

        findViewById(R.id.numCancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numPadTable.setVisibility(INVISIBLE);
            }
        });
    }

    private void checkGameRules() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                buttons[i][j].unsetConflict();
            }
        }

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {
                int currentValue = buttons[i][j].getValue();

                if (currentValue == 0) continue;

                for (int col = 0; col < 9; col++) {
                    if (col != j && buttons[i][col].getValue() == currentValue) {
                        buttons[i][j].setConflict();
                        buttons[i][col].setConflict();
                    }
                }

                for (int row = 0; row < 9; row++) {
                    if (row != i && buttons[row][j].getValue() == currentValue) {
                        buttons[i][j].setConflict();
                        buttons[row][j].setConflict();
                    }
                }

                int startRow = (i / 3) * 3;
                int startCol = (j / 3) * 3;
                for (int r = startRow; r < startRow + 3; r++) {
                    for (int c = startCol; c < startCol + 3; c++) {
                        if ((r != i || c != j) && buttons[r][c].getValue() == currentValue) {
                            buttons[i][j].setConflict();
                            buttons[r][c].setConflict();
                        }
                    }
                }
            }
        }
    }
}