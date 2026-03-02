package com.example.atelier2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class MyAdapter extends BaseAdapter {

    Context context;
    String[] countries;
    int[] images;

    public MyAdapter(Context context, String[] countries, int[] images) {
        this.context = context;
        this.countries = countries;
        this.images = images;
    }

    @Override
    public int getCount() {
        return countries.length;
    }

    @Override
    public Object getItem(int position) {
        return countries[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.activity_city_card_view, parent, false);
        }

        ImageView image = convertView.findViewById(R.id.countryImage);
        TextView text = convertView.findViewById(R.id.city_name);

        // 👇 Using position directly (no class needed)
        text.setText(countries[position]);
        image.setImageResource(images[position]);

        return convertView;
    }
}
