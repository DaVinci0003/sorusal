package com.sorusal.mobil;

import android.os.Bundle;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.bridge != null && this.bridge.getWebView() != null) {
            WebView webView = this.bridge.getWebView();
            // addJavascriptInterface becomes visible to JavaScript after the next page load.
            // Reload once after registration to avoid the first-load race that prevented
            // widget detail/progress updates from reaching Android.
            webView.addJavascriptInterface(new SoruSalWidgetProvider.Bridge(this), "SoruSalNative");
            webView.post(webView::reload);
        }
    }
}
