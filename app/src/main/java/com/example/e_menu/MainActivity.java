package com.example.e_menu;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FloatingActionButton fabThemMon;

    private ArrayList<MonAn> danhSachMonAn;
    private MonAnAdapter adapter;
    private DialogThemMonAn currentDialog;

    private ActivityResultLauncher<Intent> chonAnhLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Khởi tạo launcher chọn ảnh từ thư viện / tập tin Tải về
        chonAnhLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri uri = result.getData().getData();
                        if (uri != null) {
                            if (currentDialog != null && currentDialog.isShowing()) {
                                currentDialog.hienThiAnh(uri);
                            }
                            Toast.makeText(
                                    MainActivity.this,
                                    "Đã chọn ảnh thành công",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                }
        );

        // Ánh xạ các thành phần giao diện
        recyclerView = findViewById(R.id.recyclerView);
        fabThemMon = findViewById(R.id.fabThemMon);

        // Tạo danh sách món ăn
        danhSachMonAn = new ArrayList<>();

        // Đường dẫn URI đến ảnh trong drawable
        String uriPhoBo = "android.resource://" + getPackageName() + "/" + R.drawable.pho_bo;
        String uriComRang = "android.resource://" + getPackageName() + "/" + R.drawable.com_rang;
        String uriTraDao = "android.resource://" + getPackageName() + "/" + R.drawable.tra_dao;
        String uriBanhMi = "android.resource://" + getPackageName() + "/" + R.drawable.banh_mi;

        // Thêm các món mẫu kèm ảnh
        danhSachMonAn.add(
                new MonAn(
                        "M01",
                        "Phở bò",
                        "Phở bò truyền thống",
                        50000,
                        uriPhoBo
                )
        );

        danhSachMonAn.add(
                new MonAn(
                        "M02",
                        "Cơm rang",
                        "Cơm rang thập cẩm",
                        45000,
                        uriComRang
                )
        );

        danhSachMonAn.add(
                new MonAn(
                        "M03",
                        "Trà đào",
                        "Trà đào cam sả",
                        30000,
                        uriTraDao
                )
        );

        danhSachMonAn.add(
                new MonAn(
                        "M04",
                        "Bánh mì",
                        "Bánh mì pate đặc biệt",
                        25000,
                        uriBanhMi
                )
        );

        // Tạo Adapter
        adapter = new MonAnAdapter(
                danhSachMonAn,
                monAn -> {

                    Toast.makeText(
                            MainActivity.this,
                            "Đã thêm " + monAn.getTenMon()
                                    + " vào giỏ hàng",
                            Toast.LENGTH_SHORT
                    ).show();
                }
        );

        // Thiết lập RecyclerView
        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerView.setAdapter(adapter);

        // Nút thêm món
        fabThemMon.setOnClickListener(v -> {

            currentDialog =
                    new DialogThemMonAn(
                            MainActivity.this,
                            this::moThuVienChonAnh,
                            monAn -> {

                                danhSachMonAn.add(monAn);

                                adapter.notifyItemInserted(
                                        danhSachMonAn.size() - 1
                                );

                                recyclerView.scrollToPosition(
                                        danhSachMonAn.size() - 1
                                );

                                Toast.makeText(
                                        MainActivity.this,
                                        "Đã thêm món: "
                                                + monAn.getTenMon(),
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                    );

            currentDialog.show();
        });
    }

    public void moThuVienChonAnh() {
        if (chonAnhLauncher != null) {
            try {
                Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
                intent.setType("image/*");
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                chonAnhLauncher.launch(Intent.createChooser(intent, "Chọn ảnh"));
            } catch (Exception e) {
                Toast.makeText(this, "Không thể mở bộ sưu tập ảnh", Toast.LENGTH_SHORT).show();
            }
        }
    }
}