package com.example.emotilog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class SummaryFragment extends Fragment {
    private static SimpleDateFormat INPUT_FMT =
            new SimpleDateFormat("MM/dd/yyyy", Locale.CANADA); /** defining a string to date formatter*/

    public SummaryFragment(){
        super(R.layout.fragment_summary);
    } /** constructor*/

    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_summary, container, false);
        EditText date =  view.findViewById(R.id.timestamp); /** (timestamp of users choice to find aggregation of emojis)*/
        Button confirm = view.findViewById(R.id.confirm_button); /** button to confirm the date*/
        TextView tv = view.findViewById(R.id.textView_result); /** outputted textView (the log)*/
        confirm.setOnClickListener(v->{
            String input = date.getText().toString().trim();
            Date targetdate; /** When button is placed target date will be the date user entered*/

            try {
                targetdate = INPUT_FMT.parse(input);
            } catch (ParseException e) {
                Toast.makeText(requireContext(),
                        "Use MM/DD/YYYY (e.g. 02/01/2026)",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            Calendar cal = Calendar.getInstance();
            cal.setTime(targetdate); /** calender object to find time reference*/
            MainActivity act = (MainActivity) requireActivity();
            ArrayList<Emoticon> log = act.getEmoticonLog();
            Map<Emoticon.Emoji, Integer> freq = new HashMap<>(); /** mapping emotion with the amount its been clicked*/
            int total = 0; /** Total emotions clicked*/
            for(Emoticon e : log) {
                Date eventdate = e.getDatetime();
                Calendar eventCal = Calendar.getInstance();
                eventCal.setTime(eventdate);
                boolean sameDay =
                        cal.get(Calendar.YEAR) == eventCal.get(Calendar.YEAR) &&
                                cal.get(Calendar.MONTH) == eventCal.get(Calendar.MONTH) &&
                                cal.get(Calendar.DAY_OF_MONTH) == eventCal.get(Calendar.DAY_OF_MONTH);
                if (sameDay) {
                    Emoticon.Emoji type = e.getEmoji();
                    freq.put(type, freq.getOrDefault(type, 0) + 1);
                    total++;
                } /** editing the frequency hashmap and total everytime the emoji timestamp and calendar timestamp(which is the formatted version of what the user inputted)*/
            }
            if (total==0) {
                tv.setText("No emojis logged on " + input);
                return;
            } /** If no emojis were clicked*/
            StringBuilder sb = new StringBuilder();
            sb.append("Summary for ").append(input).append("\n\n");

            for (Map.Entry<Emoticon.Emoji, Integer> entry : freq.entrySet()) {
                sb.append(entry.getKey()).append(": ")
                        .append(entry.getValue()).append("\n");
            }

            sb.append("\nTotal: ").append(total);
            tv.setText(sb.toString()); /** putting the information onto the textView, including the frequency and total*/



        });

        return view;
    }
}
