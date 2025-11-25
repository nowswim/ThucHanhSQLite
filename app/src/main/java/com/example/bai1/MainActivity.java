package com.example.bai1;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView tvNumOne, tvNumTwo, tvNumThree;
    CheckBox cbOne, cbTwo, cbThree;
    SeekBar sbOne, sbTwo, sbThree;
    Button btnStart;
    int scoreOne = 100, scoreTwo = 100, scoreThree = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ View
        tvNumOne = findViewById(R.id.tvNumOne);
        tvNumTwo = findViewById(R.id.tvNumTwo);
        tvNumThree = findViewById(R.id.tvNumThree);
        cbOne = findViewById(R.id.cbOne);
        cbTwo = findViewById(R.id.cbTwo);
        cbThree = findViewById(R.id.cbThree);
        sbOne = findViewById(R.id.sbOne);
        sbTwo = findViewById(R.id.sbTwo);
        sbThree = findViewById(R.id.sbThree);
        btnStart = findViewById(R.id.btnStart);

        // Vô hiệu hóa việc người dùng kéo seekbar
        sbOne.setEnabled(false);
        sbTwo.setEnabled(false);
        sbThree.setEnabled(false);

        // Hiển thị điểm ban đầu
        updateScoresOnScreen();

        // Đếm ngược thời gian
        CountDownTimer countDownTimer = new CountDownTimer(60000, 300) {
            @Override
            public void onTick(long millisUntilFinished) {
                Random random = new Random();
                int speedOne = random.nextInt(5) + 2; // Tốc độ ngẫu nhiên từ 2-6
                int speedTwo = random.nextInt(5) + 2;
                int speedThree = random.nextInt(5) + 2;

                // Kiểm tra xem con vật nào về đích
                if (sbOne.getProgress() >= sbOne.getMax()) {
                    this.cancel();
                    btnStart.setVisibility(View.VISIBLE);
                    handleRaceResult(1, cbOne.isChecked());
                } else if (sbTwo.getProgress() >= sbTwo.getMax()) {
                    this.cancel();
                    btnStart.setVisibility(View.VISIBLE);
                    handleRaceResult(2, cbTwo.isChecked());
                } else if (sbThree.getProgress() >= sbThree.getMax()) {
                    this.cancel();
                    btnStart.setVisibility(View.VISIBLE);
                    handleRaceResult(3, cbThree.isChecked());
                }

                // Tăng tiến độ cho các con vật
                sbOne.setProgress(sbOne.getProgress() + speedOne);
                sbTwo.setProgress(sbTwo.getProgress() + speedTwo);
                sbThree.setProgress(sbThree.getProgress() + speedThree);
            }

            @Override
            public void onFinish() {

            }
        };

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cbOne.isChecked() || cbTwo.isChecked() || cbThree.isChecked()) {
                    // Đặt lại tiến độ
                    sbOne.setProgress(0);
                    sbTwo.setProgress(0);
                    sbThree.setProgress(0);

                    btnStart.setVisibility(View.INVISIBLE);
                    countDownTimer.start();

                    // Vô hiệu hóa checkbox khi cuộc đua bắt đầu
                    disableCheckBoxes();
                } else {
                    Toast.makeText(MainActivity.this, "Vui lòng đặt cược trước khi bắt đầu!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Đảm bảo người dùng chỉ chọn 1 con vật
        cbOne.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                cbTwo.setChecked(false);
                cbThree.setChecked(false);
            }
        });
        cbTwo.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                cbOne.setChecked(false);
                cbThree.setChecked(false);
            }
        });
        cbThree.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                cbOne.setChecked(false);
                cbTwo.setChecked(false);
            }
        });
    }

    private void handleRaceResult(int winnerNumber, boolean playerBetOnWinner) {
        // Cập nhật điểm
        switch (winnerNumber) {
            case 1:
                scoreOne += 10;
                scoreTwo -= 5;
                scoreThree -= 5;
                break;
            case 2:
                scoreTwo += 10;
                scoreOne -= 5;
                scoreThree -= 5;
                break;
            case 3:
                scoreThree += 10;
                scoreOne -= 5;
                scoreTwo -= 5;
                break;
        }

        updateScoresOnScreen();

        // Hiển thị thông báo kết quả cược
        String resultMessage;
        if (playerBetOnWinner) {
            resultMessage = "WINNER WINNER CHICKEN DINNER!";
        } else {
            resultMessage = "Sad as a dragonfly";
        }

        new AlertDialog.Builder(MainActivity.this)
            .setTitle("Kết quả")
            .setMessage(resultMessage)
            .setPositiveButton("OK", null)
            .show();

        enableCheckBoxes();
    }

    private void updateScoresOnScreen(){
        tvNumOne.setText(String.valueOf(scoreOne));
        tvNumTwo.setText(String.valueOf(scoreTwo));
        tvNumThree.setText(String.valueOf(scoreThree));
    }

    private void enableCheckBoxes(){
        cbOne.setEnabled(true);
        cbTwo.setEnabled(true);
        cbThree.setEnabled(true);
    }

    private void disableCheckBoxes(){
        cbOne.setEnabled(false);
        cbTwo.setEnabled(false);
        cbThree.setEnabled(false);
    }
}
