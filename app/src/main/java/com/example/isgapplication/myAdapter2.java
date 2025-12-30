package com.example.isgapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class myAdapter2  extends RecyclerView.Adapter<myAdapter2.MyViewHolder>{
    Context context;
    ArrayList<resultClass> list;
    public myAdapter2(Context context, ArrayList<resultClass> list) {
        this.context = context;
        this.list = list;

    }
    @NonNull
    @Override
    public myAdapter2.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v2 = LayoutInflater.from(context).inflate(R.layout.cadrresult, parent, false); //take the card custom
        return new myAdapter2.MyViewHolder(v2);

    }
    @Override
    public void onBindViewHolder(@NonNull myAdapter2.MyViewHolder holder, int position) {
        resultClass result = list.get(position);
        holder.subjectName.setText(result.getSubject());
        holder.typeName.setText(result.getType());
        holder.resultName.setText(result.getResult());
        holder.levelName.setText(result.getLevel());
        holder.studentName.setText(result.getStudentName());

    }
    @Override
    public int getItemCount() {
        return list.size();
    }
    public static class MyViewHolder extends RecyclerView.ViewHolder{

        TextView subjectName, typeName , resultName, levelName, studentName;

        public  MyViewHolder(@NonNull View itemView){
            super(itemView);

            subjectName = itemView.findViewById(R.id.subjectName);
            typeName = itemView.findViewById(R.id.typeName);
            resultName = itemView.findViewById(R.id.resultName);
            levelName= itemView.findViewById(R.id.levelName);
            studentName = itemView.findViewById(R.id.studentName);


        }
    }
}
