package com.example.emotilog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {
    public HomeFragment() {
        super(R.layout.fragment_home);
    }
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        Button happyButton = view.findViewById(R.id.top_left); /** Assign buttons to each emotion*/
        Button sadButton = view.findViewById(R.id.top_middle);
        Button angryButton = view.findViewById(R.id.top_right);
        Button sorrowfulButton = view.findViewById(R.id.middle_left);
        Button sarcasticButton = view.findViewById(R.id.middle_middle);
        Button gratefulButton = view.findViewById(R.id.middle_right);
        Button anxiousButton = view.findViewById(R.id.bottom_left);
        Button crazyButton = view.findViewById(R.id.bottom_middle);
        Button confusedButton = view.findViewById(R.id.bottom_right);
        happyButton.setOnClickListener(v-> {
            MainActivity act = (MainActivity) requireActivity();  /** Returns existing activity */
            act.AddEmoji(new Emoticon(Emoticon.Emoji.HAPPY)); /** Create emoticon object, and adds it to arraylist*/
            act.notifyHistorytab(); /** Makes sure that it is logged and displayed*/
        });
        sadButton.setOnClickListener(v-> {
            MainActivity act = (MainActivity) requireActivity();
            act.AddEmoji(new Emoticon(Emoticon.Emoji.SAD));
            act.notifyHistorytab();
        });
        angryButton.setOnClickListener(v-> {
            MainActivity act = (MainActivity) requireActivity();
            act.AddEmoji(new Emoticon(Emoticon.Emoji.ANGRY));
            act.notifyHistorytab();
        });
        sorrowfulButton.setOnClickListener(v-> {
            MainActivity act = (MainActivity) requireActivity();
            act.AddEmoji(new Emoticon(Emoticon.Emoji.SORROWFUL));
            act.notifyHistorytab();
        });
        sarcasticButton.setOnClickListener(v-> {
            MainActivity act = (MainActivity) requireActivity();
            act.AddEmoji(new Emoticon(Emoticon.Emoji.SARCASTIC));
            act.notifyHistorytab();
        });
        gratefulButton.setOnClickListener(v-> {
            MainActivity act = (MainActivity) requireActivity();
            act.AddEmoji(new Emoticon(Emoticon.Emoji.GRATEFUL));
            act.notifyHistorytab();
        });
        anxiousButton.setOnClickListener(v-> {
            MainActivity act = (MainActivity) requireActivity();
            act.AddEmoji(new Emoticon(Emoticon.Emoji.ANXIOUS));
            act.notifyHistorytab();
        });
        crazyButton.setOnClickListener(v-> {
            MainActivity act = (MainActivity) requireActivity();
            act.AddEmoji(new Emoticon(Emoticon.Emoji.CRAZY));
            act.notifyHistorytab();
        });
        confusedButton.setOnClickListener(v-> {
            MainActivity act = (MainActivity) requireActivity();
            act.AddEmoji(new Emoticon(Emoticon.Emoji.CONFUSED));
            act.notifyHistorytab();
        });

        return view;
    }

}
