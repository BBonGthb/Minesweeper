package com.example.minesweeper;

import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.Gravity;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.util.Log;


public class GameActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_game);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TableLayout gameTable = findViewById(R.id.GameTable);
        Sqr[][] grid = new Sqr[50][50];
        for (int y = 0; y < 50; y++) {
            for (int x = 0; x < 50; x++) {
                grid[y][x] = new Sqr(x, y, false);
            }
        }
        boardGen(gameTable, grid);
        android.util.Log.d("TABLE_DEBUG", "table = " + gameTable + "rows = " + gameTable.getChildCount());

    }
    private void boardGen(TableLayout gameTable, Sqr[][] grid){
        gameTable.removeAllViews();
        int cellSizePx = dpToPx(48);
        for(int y = 0; y < grid.length; y++){
            TableRow row = new TableRow(this);

            for(int x = 0; x <grid[y].length; x++){
                Sqr cellData = grid[y][x];
                TextView cellView = createCell(cellData,cellSizePx);
                row.addView(cellView);
            }
            gameTable.addView(row);
        }
    }
    private TextView createCell(Sqr cellData, int sizePx){
        TextView cell = new TextView(this);
        cell.setLayoutParams(new TableRow.LayoutParams(sizePx, sizePx));
        cell.setGravity(Gravity.CENTER);
        cell.setTextSize(16);
        cell.setTag(cellData);
        GradientDrawable border = new GradientDrawable();
        border.setColor(Color.parseColor("#24afff"));
        border.setStroke(2, Color.parseColor("#25709c"));
        cell.setBackground(border);
        return cell;
    }
    private int dpToPx(int dp){
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}