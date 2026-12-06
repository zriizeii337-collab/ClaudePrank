package com.zvorrs.claude;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private LinearLayout chatContainer;
    private EditText inputText;
    private ScrollView chatScroll;
    private int chatCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chatContainer = findViewById(R.id.chatContainer);
        inputText = findViewById(R.id.inputText);
        chatScroll = findViewById(R.id.chatScroll);
        ImageButton btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(v -> {
            String text = inputText.getText().toString().trim();
            if (text.isEmpty()) return;
            inputText.setText("");
            kirimPesan(text);
        });
    }

    private void kirimPesan(String text) {
        tambahChat(text, true);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            chatCount++;
            String balasan;
            
            if (chatCount == 1) {
                balasan = "Tentu, saya mengerti. Silakan lanjutkan.";
            } else if (chatCount == 2) {
                balasan = "Menarik. Bisa jelaskan lebih detail lagi?";
            } else {
                String[] prank = {
                    "WKWKWK KETIPU LU! Gw bukan Claude asli 😂",
                    "HP ini udah gw retas. Data lu udah gw kirim ke NASA.",
                    "Coba tanya lagi, gw lagi sibuk ngopi.",
                    "Gw bot, gw gak punya perasaan. Dasar manusia lemah.",
                    "Aku Zvorrsz, dan aku udah liat foto-foto di galeri lu. 👀"
                };
                balasan = prank[new Random().nextInt(prank.length)];
            }
            tambahChat(balasan, false);
        }, 1200);
    }

    private void tambahChat(String text, boolean isUser) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(15f);
        tv.setPadding(32, 24, 32, 24);
        
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 6, 0, 6);
        
        if (isUser) {
            tv.setBackgroundResource(R.drawable.bg_user);
            tv.setTextColor(getResources().getColor(R.color.claudeText));
            params.gravity = android.view.Gravity.END;
        } else {
            tv.setBackgroundResource(R.drawable.bg_bot);
            tv.setTextColor(getResources().getColor(R.color.claudeText));
            params.gravity = android.view.Gravity.START;
        }
        
        tv.setLayoutParams(params);
        chatContainer.addView(tv);

        chatScroll.post(() -> chatScroll.fullScroll(View.FOCUS_DOWN));
    }
}
