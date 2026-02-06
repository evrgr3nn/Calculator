package com.example.calculator;

import android.os.Bundle;
import android.widget.TextView;
import android.view.View;
import android.view.Gravity;
import android.widget.Button;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.example.calculator.databinding.ActivityMainBinding;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;


import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private static final int KEYS_WIDTH = 5;
    private static final int KEYS_HEIGHT = 4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        ViewCompat.setOnApplyWindowInsetsListener(binding.rootLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initLayout();
    }

    private void initLayout() {
        ConstraintLayout layout = binding.rootLayout;
        ConstraintSet set = new ConstraintSet();

        TextView display = new TextView(this);
        display.setId(View.generateViewId());
        display.setText("0");
        display.setTextSize(48);
        display.setGravity(Gravity.CENTER_VERTICAL | Gravity.END);

        layout.addView(display);

        set.clone(layout);

        set.connect(display.getId(), ConstraintSet.TOP,
                ConstraintSet.PARENT_ID, ConstraintSet.TOP, 32);
        set.connect(display.getId(), ConstraintSet.START,
                ConstraintSet.PARENT_ID, ConstraintSet.START, 16);
        set.connect(display.getId(), ConstraintSet.END,
                ConstraintSet.PARENT_ID, ConstraintSet.END, 16);
        set.constrainWidth(display.getId(), ConstraintSet.MATCH_CONSTRAINT);

        String[] texts = getResources().getStringArray(R.array.buttons);
        String[] tags  = getResources().getStringArray(R.array.button_id);

        int[][] horizontals = new int[KEYS_HEIGHT][KEYS_WIDTH];
        int[][] verticals   = new int[KEYS_WIDTH][KEYS_HEIGHT];

        int index = 0;

        for (int row = 0; row < KEYS_HEIGHT; row++) {
            for (int col = 0; col < KEYS_WIDTH; col++) {

                Button btn = new Button(this);
                int id = View.generateViewId();
                btn.setId(id);

                btn.setText(texts[index]);
                btn.setTag(tags[index]);

                layout.addView(btn);

                horizontals[row][col] = id;
                verticals[col][row] = id;
                
                set.constrainWidth(id, 0);
                set.constrainHeight(id, 0);

                index++;
            }
        }

        for (int row = 0; row < KEYS_HEIGHT; row++) {
            set.createHorizontalChain(
                    ConstraintSet.PARENT_ID,
                    ConstraintSet.LEFT,
                    ConstraintSet.PARENT_ID,
                    ConstraintSet.RIGHT,
                    horizontals[row],
                    null,
                    ConstraintSet.CHAIN_SPREAD
            );
        }

        for (int col = 0; col < KEYS_WIDTH; col++) {
            set.createVerticalChain(
                    display.getId(),
                    ConstraintSet.BOTTOM,
                    ConstraintSet.PARENT_ID,
                    ConstraintSet.BOTTOM,
                    verticals[col],
                    null,
                    ConstraintSet.CHAIN_SPREAD
            );
        }

        set.applyTo(layout);
    }
}
