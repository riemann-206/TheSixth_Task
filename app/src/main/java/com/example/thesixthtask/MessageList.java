package com.example.thesixthtask;

import android.os.Bundle;
import java.util.ArrayList;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MessageList extends AppCompatActivity {

    private RecyclerView recyclerView;
    private Adapter adapter;
    private ArrayList<MessageData>messageList=new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_message_list);
        recyclerView=findViewById(R.id.message_list_rv);//找到我们的RV的id
      recyclerView.setLayoutManager(new LinearLayoutManager(this));//布局管理器
      initMockData();
      adapter=new Adapter(messageList);
      recyclerView.setAdapter(adapter);//创建并绑定adapter
        }

        private void initMockData(){
        messageList.clear();
        for(int i=0;i<5;i++) {
            messageList.add(new MessageData(R.drawable.dayidong, "2025红岩网校移动开发", "25-刘翰京：上周作业太多了搞忘要选导师了怎么办......"));
            messageList.add(new MessageData(R.drawable.hywxgzz, "2025红岩网校招新一群", "卷娘：你们这群入机能不能别刷屏了[动画表情]"));
            messageList.add(new MessageData(R.drawable.txxy, "通信学院2025新生群", "25-刘翰京：感谢好心人捡到我的饭卡"));
        }//为了到时候有足够的内容来滚动一下子，设定了循环五次，一共十五个聊天框
        }

    }
