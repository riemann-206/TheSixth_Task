package com.example.thesixthtask;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MessageData {
    private int avatarId;
    private String senderName;
    private String lastMessage;


    public MessageData(int avatarId, String senderName, String lastMessage) {
        this.avatarId = avatarId;
        this.senderName = senderName;
        this.lastMessage = lastMessage;
    }

public int getAvatarId(){
    return avatarId;
}

public String getSenderName(){
    return senderName;
}

public String getLastMessage(){
    return lastMessage;
}


}