package com.example.emotilog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class EmoticonArrayAdapter extends ArrayAdapter<Emoticon> {
    public EmoticonArrayAdapter(@NonNull Context context, @NonNull ArrayList<Emoticon> objects) {
        super(context, 0, objects);
    }  /** Constructor for the emotion array*/
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(android.R.layout.simple_list_item_2, parent, false);
        } /** constructs the listview in history tab, takes the position from arraylist and turns it into a listView for display*/

        TextView t1 = convertView.findViewById(android.R.id.text1); /** first line of listview cell*/
        TextView t2 = convertView.findViewById(android.R.id.text2);/** second line of listview cell*/

        Emoticon item = getItem(position);
        if (item != null) {
            t1.setText(item.getEmoji().toString());
            t2.setText(item.getDatetime().toString());
        } /** Constructing and modifying the listview*/

        return convertView;
    }
}
