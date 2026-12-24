
package com.sam.assistant;

import android.app.Activity;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.Gravity;
import android.widget.*;
import android.graphics.Color;
import java.util.Locale;

public class MainActivity extends Activity {

    TextToSpeech tts;
    EditText input;
    LinearLayout chat;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(new Locale("hi", "IN"));
            }
        });

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 30, 20, 20);
        root.setBackgroundColor(Color.rgb(15, 23, 42));

        TextView title = new TextView(this);
        title.setText("SAM - आपका स्मार्ट असिस्टेंट");
        title.setTextSize(22);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        chat = new LinearLayout(this);
        chat.setOrientation(LinearLayout.VERTICAL);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(chat);

        root.addView(scroll, new LinearLayout.LayoutParams(
            -1, 0, 1
        ));

        input = new EditText(this);
        input.setHint("SAM से कुछ पूछें...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.LTGRAY);
        root.addView(input);

        Button send = new Button(this);
        send.setText("भेजें");
        root.addView(send);

        send.setOnClickListener(v -> {
            String message = input.getText().toString().trim();

            if (!message.isEmpty()) {
                addMessage("आप: " + message);

                String reply = "नमस्ते! मैं SAM हूँ। आपका स्वागत है।";

                addMessage("SAM: " + reply);

                if (tts != null) {
                    tts.speak(reply,
                        TextToSpeech.QUEUE_FLUSH, null, "sam");
                }

                input.setText("");
            }
        });

        setContentView(root);
    }

    void addMessage(String message) {
        TextView text = new TextView(this);
        text.setText(message);
        text.setTextSize(17);
        text.setTextColor(Color.WHITE);
        text.setPadding(10, 15, 10, 15);
        chat.addView(text);
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}
