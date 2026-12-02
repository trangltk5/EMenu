package com.example.e_menu;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.bumptech.glide.Glide;

public class DialogThemMonAn extends Dialog {
    private Uri anhDuocChon;
    private EditText edtMaMon;
    private EditText edtTenMon;
    private EditText edtMoTa;
    private EditText edtGiaTien;
    private ImageView imgAnhMon;

    private Button btnChonAnh;
    private Button btnLuu;
    private Button btnThoat;

    private OnMonAnAddedListener listener;
    private Runnable onChonAnhListener;

    public interface OnMonAnAddedListener {
        void onMonAnAdded(MonAn monAn);
    }

    public DialogThemMonAn(Context context,
                           Runnable onChonAnhListener,
                           OnMonAnAddedListener listener) {

        super(context);

        this.onChonAnhListener = onChonAnhListener;
        this.listener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);

        setContentView(R.layout.dialog_them_mon_an);
        if (getWindow() != null) {
            getWindow().setSoftInputMode(
                    WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
            );
        }

        edtMaMon = findViewById(R.id.edtMaMon);
        edtTenMon = findViewById(R.id.edtTenMon);
        edtMoTa = findViewById(R.id.edtMoTa);
        edtGiaTien = findViewById(R.id.edtGiaTien);
        imgAnhMon = findViewById(R.id.imgAnhMon);

        btnChonAnh = findViewById(R.id.btnChonAnh);
        btnLuu = findViewById(R.id.btnLuu);
        btnThoat = findViewById(R.id.btnThoat);

        btnThoat.setOnClickListener(v -> dismiss());

        btnChonAnh.setOnClickListener(v -> {
            if (onChonAnhListener != null) {
                onChonAnhListener.run();
            }
        });

        btnLuu.setOnClickListener(v -> {

            String maMon = edtMaMon.getText().toString().trim();
            String tenMon = edtTenMon.getText().toString().trim();
            String moTa = edtMoTa.getText().toString().trim();
            String giaText = edtGiaTien.getText().toString().trim();

            if (maMon.isEmpty()
                    || tenMon.isEmpty()
                    || moTa.isEmpty()
                    || giaText.isEmpty()) {

                Toast.makeText(
                        getContext(),
                        "Vui lòng nhập đầy đủ thông tin",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            double giaTien;

            try {

                giaTien = Double.parseDouble(giaText);

            } catch (NumberFormatException e) {

                Toast.makeText(
                        getContext(),
                        "Giá tiền không hợp lệ",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            String imgUrl = "";

            if (anhDuocChon != null) {
                imgUrl = anhDuocChon.toString();
            }

            MonAn monAn = new MonAn(
                    maMon,
                    tenMon,
                    moTa,
                    giaTien,
                    imgUrl
            );

            listener.onMonAnAdded(monAn);

            dismiss();
        });
    }

    public void hienThiAnh(Uri uri) {
        anhDuocChon = uri;
        Glide.with(getContext())
                .load(uri)
                .into(imgAnhMon);
    }
}