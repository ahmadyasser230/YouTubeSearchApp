package com.ahmad.youtubesearchapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahmad.youtubesearchapp.adapter.VideoAdapter;
import com.ahmad.youtubesearchapp.api.ApiService;
import com.ahmad.youtubesearchapp.api.RetrofitClient;
import com.ahmad.youtubesearchapp.model.SearchResponse;
import com.ahmad.youtubesearchapp.model.VideoItem;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private EditText editTextQuery;
    private Button buttonSearch;
    private RecyclerView recyclerView;
    private ProgressBar progressBar;

    private VideoAdapter videoAdapter;
    private List<VideoItem> videoList;

    private ApiService apiService;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط العناصر
        editTextQuery = findViewById(R.id.editTextQuery);
        buttonSearch = findViewById(R.id.buttonSearch);
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);

        // تهيئة القائمة والـ Adapter
        videoList = new ArrayList<>();
        videoAdapter = new VideoAdapter(this, videoList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(videoAdapter);

        // إنشاء كائن الـ API
        apiService = RetrofitClient.getApiService();

        // إعداد زر البحث
        buttonSearch.setOnClickListener(v -> performSearch());
    }
    private void performSearch() {
        String query = editTextQuery.getText().toString().trim();

        // التحقق من الإدخال
        if (query.isEmpty()) {
            Toast.makeText(this, "الرجاء إدخال كلمة بحث", Toast.LENGTH_SHORT).show();
            return;
        }

        // إظهار مؤشر التحميل
        progressBar.setVisibility(View.VISIBLE);
        videoList.clear();
        videoAdapter.notifyDataSetChanged();

        // استدعاء الـ API
        Call<SearchResponse> call = apiService.searchVideos(
                "snippet",        // part
                "video",          // type
                query,            // q
                25,               // maxResults
                BuildConfig.YOUTUBE_API_KEY  // key
        );

        call.enqueue(new Callback<SearchResponse>() {
            @Override
            public void onResponse(Call<SearchResponse> call, Response<SearchResponse> response) {
                // إخفاء مؤشر التحميل
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    List<VideoItem> items = new ArrayList<>();
                    for (com.ahmad.youtubesearchapp.model.SearchResultItem item : response.body().getItems()) {
                        VideoItem videoItem = new VideoItem(
                                item.getId().getVideoId(),
                                item.getSnippet().getTitle(),
                                item.getSnippet().getDescription(),
                                item.getSnippet().getPublishedAt(),
                                item.getSnippet().getChannelTitle(),
                                item.getSnippet().getThumbnails().getHigh().getUrl()
                        );
                        items.add(videoItem);
                    }

                    if (items.isEmpty()) {
                        Toast.makeText(MainActivity.this, "لا توجد نتائج", Toast.LENGTH_LONG).show();
                    } else {
                        videoList.addAll(items);
                        videoAdapter.notifyDataSetChanged();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "فشل في جلب النتائج", Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<SearchResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, "خطأ في الاتصال: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}