package com.scottschmidlin.motivate;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView quoteText;
    private Button refreshButton;
    private ImageView backgroundImage;

    private final String[] phrases = {
            // Historical / Philosophical
            "We are what we repeatedly do. Excellence, then, is not an act, but a habit. – Aristotle",
            "Waste no more time arguing about what a good man should be. Be one. – Marcus Aurelius",

            // Athletic / Discipline
            "Hard work beats talent when talent doesn’t work hard. – Tim Notke",
            "It’s not whether you get knocked down, it’s whether you get up. – Vince Lombardi",

            // Resilience / Courage
            "The only man who never makes mistakes is the man who never does anything. – Theodore Roosevelt",
            "Courage is not having the strength to go on; it is going on when you don’t have the strength. – Napoleon Bonaparte",
            "Do not pray for an easy life, pray for the strength to endure a difficult one. – Bruce Lee",

            // Modern Success / Grit
            "Don’t count the days, make the days count. – Muhammad Ali",
            "Strength does not come from physical capacity. It comes from an indomitable will. – Mahatma Gandhi",
            "Fall seven times and stand up eight. – Japanese Proverb",

            // more from the web
            "The most important thing is to enjoy your life—to be happy—it’s all that matters. – Steve Jobs",
            "It does not matter how slowly you go, as long as you do not stop. – Confucius",
            "Confident people have a way of carrying themselves that makes others attracted to them. – Sofia Vergara",
            "The more you know who you are, and what you want, the less you let things upset you. – Stephanie Perkins",
            "Get busy living or get busy dying. – Stephen King",
            "Life does not have to be perfect to be wonderful. – Annette Funicello",
            "How dare you settle for less when the world made it so easy for you to be remarkable? – Seth Godin",
            "Live in the sunshine, swim the sea, drink the wild air. – Ralph Waldo Emerson",
            "You only live once, but if you do it right, once is enough. – Mae West",
            "The purpose of life is a life of purpose. – Robert Byrne",
            "In the long run, the sharpest weapon of all is a kind and gentle spirit. – Anne Frank",
            "To love oneself is the beginning of a lifelong romance. – Oscar Wilde",
            "The trick to happiness wasn't in freezing every momentary pleasure and clinging to each one, but insuring" +
                           " ones life would produce many future moments to anticipate. - Shallan, Oathbringer pg. 143"
    };

    private List<String> shuffledPhrases;
    private int currIndex = 0;
    private final Random rand = new Random();
    private String lastQuote = null;  // tracks last shown quote

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, 0, 0, systemBars.bottom);
            return insets;
        });

        quoteText = findViewById(R.id.quoteText);
        refreshButton = findViewById(R.id.refreshButton);
        backgroundImage = findViewById(R.id.backgroundImage);

        Typeface cinzelFont = ResourcesCompat.getFont(this, R.font.cinzel_medium);

        quoteText.setTypeface(cinzelFont);
        refreshButton.setTypeface(cinzelFont);

        // initialize shuffled list
        resetQuotes();

        // show first phrase
        showNextPhrase();

        refreshButton.setOnClickListener(v -> showNextPhrase());
    }

    private void resetQuotes() {
        shuffledPhrases = new ArrayList<>();
        Collections.addAll(shuffledPhrases, phrases);
        Collections.shuffle(shuffledPhrases, rand);

        // if the first shuffled quote is the same as the last one shown, reshuffle until different
        while (shuffledPhrases.get(0).equals(lastQuote)) {
            Collections.shuffle(shuffledPhrases, rand);
        }
        currIndex = 0;
    }
    private void showNextPhrase() {
        if (currIndex >= shuffledPhrases.size()) {
            resetQuotes();  // start fresh once we've gone through
        }

        String quote = shuffledPhrases.get(currIndex);
        quoteText.setText(quote);

        lastQuote = quote;  // update last quote
        currIndex++;
    }
}