package com.example.Words;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText inputField;
    Button btnSearch;
    TextView resultView;

    ArrayList<String> dictionary = new ArrayList<>();

    final String vowelsList = "аеєиіїоуюя";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputField = findViewById(R.id.wordInput);
        btnSearch = findViewById(R.id.findButton);
        resultView = findViewById(R.id.rhymesText);

        readDictionary();

        btnSearch.setOnClickListener(v -> {
            String userText = inputField.getText().toString().trim().toLowerCase();

            if (userText.equals("")) {
                resultView.setText("Введіть слово");
                return;
            }

            searchForRhymes(userText);
        });
    }

    private void readDictionary() {
        try {
            InputStream is = getResources().openRawResource(R.raw.ua_words);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String currentLine;

            while ((currentLine = br.readLine()) != null) {
                currentLine = currentLine.trim().toLowerCase();

                if (!currentLine.equals("")) {
                    dictionary.add(currentLine);
                }
            }

            br.close();

        } catch (Exception ex) {
            resultView.setText("Помилка читання файлу");
        }
    }

    private void searchForRhymes(String wordToMatch) {
        String ending = extractEnding(wordToMatch);

        StringBuilder foundRhymes = new StringBuilder();
        int matchCount = 0;

        for (String dictWord : dictionary) {
            if (!dictWord.equals(wordToMatch) && dictWord.endsWith(ending)) {
                foundRhymes.append(dictWord).append("\n");
                matchCount++;
            }
        }

        if (matchCount == 0) {
            resultView.setText("Рими не знайдено");
        } else {
            resultView.setText("Знайдено рим: " + matchCount + "\n\n" + foundRhymes.toString());
        }
    }

    private String extractEnding(String txt) {
        String lowerTxt = txt.toLowerCase();

        for (int k = lowerTxt.length() - 1; k >= 0; k--) {
            char letter = lowerTxt.charAt(k);

            if (vowelsList.indexOf(letter) != -1) {
                return lowerTxt.substring(k);
            }
        }

        if (lowerTxt.length() >= 3) {
            return lowerTxt.substring(lowerTxt.length() - 3);
        }

        return lowerTxt;
    }
}