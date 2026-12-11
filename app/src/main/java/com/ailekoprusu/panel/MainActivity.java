package com.ailekoprusu.panel;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    // Aracı sunucunuzun adresi. Değişirse burayı düzeltip APK'yı yeniden derleyin.
    static final String URL = "https://aile-kopru.onrender.com";
    WebView web;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        web = new WebView(this);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        CookieManager.getInstance().setAcceptCookie(true);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView v, WebResourceRequest r, WebResourceError e) {
                if (r.isForMainFrame()) {
                    v.loadData("<meta name='viewport' content='width=device-width'>"
                        + "<body style='font-family:sans-serif;padding:24px'>"
                        + "<h3>Sunucuya ulaşılamıyor</h3>"
                        + "<p>İnternetinizi kontrol edin. Sunucu uykudaysa 1 dakika bekleyip tekrar deneyin.</p>"
                        + "<p><a href='" + URL + "'>Tekrar dene</a></p></body>",
                        "text/html; charset=utf-8", null);
                }
            }
        });
        web.loadUrl(URL);
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack(); else super.onBackPressed();
    }
}
