package com.appforge.studio;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView web;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(13, 16, 24));
        getWindow().setNavigationBarColor(Color.rgb(13, 16, 24));

        web = new WebView(this);
        web.setBackgroundColor(Color.rgb(13, 16, 24));

        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setSupportZoom(false);

        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        setContentView(web);

        if (state == null) {
            web.loadUrl("file:///android_asset/www/index.html");
        } else {
            web.restoreState(state);
            if (web.getUrl() == null) {
                web.loadUrl("file:///android_asset/www/index.html");
            }
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        if (web != null) {
            web.saveState(outState);
        }
        super.onSaveInstanceState(outState);
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) {
            web.goBack();
            return;
        }
        new AlertDialog.Builder(this)
            .setMessage("هل تريد الخروج من AppForge؟")
            .setNegativeButton("إلغاء", null)
            .setPositiveButton("خروج", (dialog, which) -> finish())
            .show();
    }

    @Override
    protected void onDestroy() {
        if (web != null) {
            web.destroy();
            web = null;
        }
        super.onDestroy();
    }
}
