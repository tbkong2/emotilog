package com.example.emotilog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class HistoryFragment extends Fragment {
    private ListView emojilist; /** declares a listView Object*/
    private EmoticonArrayAdapter adapter; /** declares a custom ArrayAdapter object*/
    public HistoryFragment(){
        super(R.layout.fragment_history);
    }
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);
        emojilist = view.findViewById(R.id.data_list); /** Connects list with xaml front end */
        MainActivity act = (MainActivity) requireActivity(); /** MainActivity class defined*/
        ArrayList<Emoticon> sharedList = act.getEmoticonLog();

        adapter = new EmoticonArrayAdapter(requireContext(), sharedList); /** define custom ArrayAdapter*/
        emojilist.setAdapter(adapter); /** set the display list to the defined emoticonarrayadapter */

        return view;
    }
    public void onResume(){
        super.onResume();
        if (adapter != null) {
            adapter.notifyDataSetChanged(); /** Update the tab when tab is switched off*/
        }
    }
    public void refreshList() { /** Update the tab when adapter is changed*/
        if (adapter != null) adapter.notifyDataSetChanged();
    }
}
