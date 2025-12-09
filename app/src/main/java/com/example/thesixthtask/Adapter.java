package com.example.thesixthtask;

import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.ImageView;

import org.jetbrains.annotations.NonNls;


public class Adapter extends RecyclerView.Adapter<Adapter.ViewHolder> {
    private ArrayList<MessageData> messageList;
    public Adapter(ArrayList<MessageData> messageList) {
        this.messageList = messageList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        ImageView ivAvatar;
        TextView tvLastOne;
        TextView tvSender;

        public ViewHolder(@NonNull View itemView){
            super(itemView);
            ivAvatar=itemView.findViewById(R.id.ivAvatar);
            tvSender=itemView.findViewById(R.id.tvSender);
            tvLastOne=itemView.findViewById(R.id.tvLastOne);
        }
    }//这是viewholder
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,int viewtype){
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.mode,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position){
        MessageData message=messageList.get(position);
        holder.ivAvatar.setImageResource(message.getAvatarId());
        holder.tvLastOne.setText(message.getLastMessage());
        holder.tvSender.setText(message.getSenderName());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int currentPosition=holder.getBindingAdapterPosition();
                if(currentPosition==RecyclerView.NO_POSITION){
                    return;
                }
                String toastText="";
                String sender=message.getSenderName();
                switch (sender) {
                    case "2025红岩网校移动开发":
                        toastText = "我还能有机会吗...";
                        break;
                    case "2025红岩网校招新一群":
                        toastText = "点点上一个吧";
                        break;
                    case "通信学院2025新生群":
                        toastText = "点点下一个吧";
                        break;

                }//此处最好不用位置来决定toast的内容，不然要弄好多case，直接通过发送者名称确定
                Toast.makeText(v.getContext(),toastText, Toast.LENGTH_SHORT).show();
            }
        });
    }
@Override
public int getItemCount(){
        return messageList.size();
}//需要生成的item数量



}