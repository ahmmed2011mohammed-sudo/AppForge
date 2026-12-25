package com.appforge.studio;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;
import android.view.ViewGroup;
import android.graphics.Color;
import android.content.SharedPreferences;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;

public class MainActivity extends Activity {
    private WebView web;
    private SharedPreferences prefs;
    private static final String DEFAULT_URL = "http://192.168.1.100:3000";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(13,16,24));
        getWindow().setNavigationBarColor(Color.rgb(13,16,24));
        prefs = getSharedPreferences("appforge", MODE_PRIVATE);
        web = new WebView(this);
        web.setBackgroundColor(Color.rgb(13,16,24));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(false);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        setContentView(web);
        String url = prefs.getString("server_url", "");
        if (url.isEmpty()) showServerDialog();
        else load(url);
    }

    private void load(String url) {
        String clean = url.trim();
        if (!clean.startsWith("http://") && !clean.startsWith("https://")) clean = "https://" + clean;
        prefs.edit().putString("server_url", clean).apply();
        web.loadUrl(clean);
    }

    private void showServerDialog() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(48, 24, 48, 12);
        TextView note = new TextView(this);
        note.setText("اكتب عنوان خادم AppForge الذي شغّلت عليه نسخة الكمبيوتر. مثال: http://192.168.1.5:3000\\nيجب أن يكون الهاتف والكمبيوتر على نفس شبكة Wi‑Fi.");
        note.setTextColor(Color.DKGRAY);
        box.addView(note);
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setHint("http://192.168.1.5:3000");
        input.setText(prefs.getString("server_url", DEFAULT_URL));
        box.addView(input);
        new AlertDialog.Builder(this)
            .setTitle("ربط AppForge بالخادم")
            .setView(box)
            .setCancelable(false)
            .setPositiveButton("اتصال", (d, w) -> load(input.getText().toString()))
            .setNeutralButton("إعداد لاحقًا", (d,w) -> {
                new AlertDialog.Builder(this).setMessage("شغّل خادم AppForge على الكمبيوتر، ثم افتح إعدادات التطبيق من زر القائمة لتغيير العنوان.")
                    .setPositiveButton("حسنًا", (dd,ww)->finish()).show();
            }).show();
    }

    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack();
        else new AlertDialog.Builder(this).setMessage("هل تريد الخروج من AppForge؟")
            .setNegativeButton("إلغاء", null).setPositiveButton("خروج", (d,w)->finish()).show();
    }
}