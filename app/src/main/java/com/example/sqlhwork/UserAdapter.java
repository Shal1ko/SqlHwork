package com.example.sqlhwork;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class UserAdapter extends BaseAdapter {


    private ArrayList<User> list = new ArrayList<User>();
    private LayoutInflater inflater;

    public UserAdapter(Context context, ArrayList<User> list) {
        this.list = list;
        inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.layout, parent, false);
        }
        User currUser = (User) getItem(position);

        TextView userName = (TextView) convertView.findViewById(R.id.userName);
        TextView userPhone = (TextView) convertView.findViewById(R.id.userPhone);
        TextView userID = (TextView) convertView.findViewById(R.id.userID);


        userName.setText(currUser.getName());
        userPhone.setText(currUser.getPhoneNumber());
        userID.setText(String.valueOf(currUser.getID()));

        return convertView;
    }
}
