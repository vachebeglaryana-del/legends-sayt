package com.psclub.manager;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                String html = "<body style='background:#0b0f19;color:#f87171;font-family:sans-serif;padding:16px'>"
                        + "<h3>WebView Error</h3><p>" + description + "</p><small>" + failingUrl + "</small></body>";
                view.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                    String msg = consoleMessage.message() + " (line " + consoleMessage.lineNumber() + ")";
                    String js = "javascript:(function(){"
                            + "var d=document.createElement('div');"
                            + "d.style='position:fixed;left:8px;right:8px;bottom:8px;z-index:99999;background:#7f1d1d;color:#fff;padding:10px;border-radius:10px;font-size:12px;font-family:monospace';"
                            + "d.textContent=" + org.json.JSONObject.quote(msg) + ";"
                            + "document.body.appendChild(d);"
                            + "})()";
                    webView.evaluateJavascript(js, null);
                }
                return super.onConsoleMessage(consoleMessage);
            }
        });

        setContentView(webView);
        webView.loadUrl("file:///android_asset/index.html");
    }
}

