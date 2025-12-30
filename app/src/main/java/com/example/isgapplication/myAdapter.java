package com.example.isgapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class myAdapter  extends RecyclerView.Adapter<myAdapter.MyViewHolder> {

    Context context;
    ArrayList<exams> list;


    public myAdapter(Context context, ArrayList<exams> list) {
        this.context = context;
        this.list = list;

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.cardexam, parent, false); //take the card custom
        return new MyViewHolder(v);

    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        exams exams = list.get(position);
        holder.subjectName.setText(exams.getSubject());
        holder.typeName.setText(exams.getType());
        holder.className.setText(exams.getClasse());
        holder.dateName.setText(exams.getDate());
        holder.heureName.setText(exams.getTime());

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{

        TextView subjectName, typeName , dateName, className, heureName;

        public  MyViewHolder(@NonNull View itemView){
            super(itemView);

            subjectName = itemView.findViewById(R.id.subjectName);
            typeName = itemView.findViewById(R.id.typeName);
            dateName = itemView.findViewById(R.id.dateName);
            className = itemView.findViewById(R.id.className);
            heureName = itemView.findViewById(R.id.heureName);


        }
    }
}
