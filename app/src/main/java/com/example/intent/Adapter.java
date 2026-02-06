package com.example.intent;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class Adapter extends BaseAdapter {
    public void setData (ArrayList<Contact> data) {
        this.data = data;

    }
    // Data resource for adapter
    private  ArrayList<Contact> data;
    // Context of application
    private ArrayList<Contact> databackup;
    private Activity context;
    private LayoutInflater inflater;

    public Adapter(ArrayList<Contact> data, Activity activity)
    {
        this.data = data;
        this.context = activity;
        this.inflater = (LayoutInflater) activity.getSystemService(
                Context.LAYOUT_INFLATER_SERVICE
        );
    }
    @Override
    public int getCount() {
        return data.size();
    }

    @Override
    public Object getItem(int i) {
        return data.get(i);
    }

    @Override
    public long getItemId(int i) {
        return data.get(i).getId();
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View v = view;
        if (v == null)
            v = inflater.inflate(R.layout.contactlitem, null);

        ImageView imgprofile = v.findViewById(R.id.imageView);
        TextView tvname = v.findViewById(R.id.tvName);
        TextView tvphone = v.findViewById(R.id.tvPhone);

        // Hiển thị dữ liệu
        tvname.setText(data.get(i).getName());
        tvphone.setText(data.get(i).getPhone());

        // Load image từ drawable bằng tên
        String imageName = data.get(i).getImage();
        int imageId = context.getResources().getIdentifier(imageName, "drawable", context.getPackageName());
        if (imageId != 0) {
            imgprofile.setImageResource(imageId);
        }

        return v;
    }
}
