package zeev.fraiman.numberequalazer;

import android.graphics.Color;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final int GRID_SIZE = 6;
    private static final int MIN_NUMBER = 10;
    private static final int MAX_NUMBER = 40;

    private GridLayout gridLayout;
    private TextView stepsView;
    private TextView totalChangesView;
    private Button newGameButton;

    private Button[][] tiles;
    private int[][] numbers;

    private int steps;
    private int totalChanges;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridLayout = findViewById(R.id.grid_layout);
        stepsView = findViewById(R.id.steps_view);
        totalChangesView = findViewById(R.id.total_changes_view);
        newGameButton = findViewById(R.id.new_game_button);

        newGameButton.setOnClickListener(v -> newGame());

        // We need to wait for the layout to be drawn to get the width of the gridLayout
        gridLayout.post(this::newGame);
    }

    private void newGame() {
        steps = 0;
        totalChanges = 0;
        updateScores();

        tiles = new Button[GRID_SIZE][GRID_SIZE];
        numbers = new int[GRID_SIZE][GRID_SIZE];
        gridLayout.removeAllViews();

        int gridWidth = gridLayout.getWidth();
        int margin = 4; // in dp
        float density = getResources().getDisplayMetrics().density;
        int marginInPx = (int) (margin * density);

        int tileSize = (gridWidth / GRID_SIZE) - (marginInPx * 2);
        int textSize = tileSize / 6; // Adjust text size based on tile size

        Random random = new Random();
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                final int row = i;
                final int col = j;

                Button tile = new Button(this);
                numbers[i][j] = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
                tile.setText(String.valueOf(numbers[i][j]));
                tile.setTextSize(textSize);
                tile.setTextColor(Color.WHITE);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = tileSize;
                params.height = tileSize;
                params.setMargins(marginInPx, marginInPx, marginInPx, marginInPx);
                tile.setLayoutParams(params);

                // Set background color based on the design, this is a simplified version
                int colorIndex = (i * GRID_SIZE + j) % 5;
                switch (colorIndex) {
                    case 0:
                        tile.setBackgroundColor(Color.parseColor("#3B82F6")); // Blue
                        break;
                    case 1:
                        tile.setBackgroundColor(Color.parseColor("#F59E0B")); // Yellow
                        break;
                    case 2:
                        tile.setBackgroundColor(Color.parseColor("#EF4444")); // Red
                        break;
                    case 3:
                        tile.setBackgroundColor(Color.parseColor("#10B981")); // Green
                        break;
                    case 4:
                        tile.setBackgroundColor(Color.parseColor("#8B5CF6")); // Purple
                        break;
                }

                tile.setOnClickListener(v -> onTileClick(row, col));

                tiles[i][j] = tile;
                gridLayout.addView(tile);
            }
        }
    }

    private void onTileClick(int row, int col) {
        steps++;
        int clickedValue = numbers[row][col];
        int changesInThisStep = 0;

        // Change neighbors (not diagonals)
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int i = 0; i < 4; i++) {
            int neighborRow = row + dr[i];
            int neighborCol = col + dc[i];

            if (neighborRow >= 0 && neighborRow < GRID_SIZE && neighborCol >= 0 && neighborCol < GRID_SIZE) {
                if (numbers[neighborRow][neighborCol] != clickedValue) {
                    changesInThisStep++;
                    if (numbers[neighborRow][neighborCol] > clickedValue) {
                        numbers[neighborRow][neighborCol]--;
                    } else {
                        numbers[neighborRow][neighborCol]++;
                    }
                }
            }
        }
        
        totalChanges += changesInThisStep;

        updateBoard();
        updateScores();
        checkWinCondition();
    }

    private void updateBoard() {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                tiles[i][j].setText(String.valueOf(numbers[i][j]));
            }
        }
    }

    private void updateScores() {
        stepsView.setText(String.valueOf(steps));
        totalChangesView.setText(String.valueOf(totalChanges));
    }

    private void checkWinCondition() {
        int firstValue = numbers[0][0];
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                if (numbers[i][j] != firstValue) {
                    return; // Not won yet
                }
            }
        }

        // Game Won
        Toast.makeText(this, "You Win!", Toast.LENGTH_LONG).show();
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                tiles[i][j].setEnabled(false);
            }
        }
    }
}
