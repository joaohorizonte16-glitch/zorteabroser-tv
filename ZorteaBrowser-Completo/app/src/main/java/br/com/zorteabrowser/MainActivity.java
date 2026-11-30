package br.com.zorteabrowser;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int BG = Color.rgb(7, 17, 31);
    private static final int PANEL = Color.rgb(15, 30, 49);
    private static final int ACCENT = Color.rgb(73, 215, 176);
    private WebView web;
    private EditText address;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        buildInterface();
        showHome();
    }

    private void buildInterface() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setBackgroundColor(BG);
        page.setPadding(dp(22), dp(14), dp(22), dp(14));

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        TextView brand = new TextView(this);
        brand.setText("ZORTÉA  BROWSER");
        brand.setTextColor(Color.WHITE);
        brand.setTextSize(22);
        brand.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        header.addView(brand, new LinearLayout.LayoutParams(0, dp(48), 1));

        Button home = makeButton("INÍCIO");
        home.setOnClickListener(v -> showHome());
        header.addView(home);
        Button cast = makeButton("TRANSMITIR");
        cast.setOnClickListener(v -> openCastSettings());
        header.addView(cast);
        page.addView(header);

        LinearLayout nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER_VERTICAL);
        nav.setPadding(0, dp(8), 0, dp(10));
        Button back = makeButton("◀");
        back.setOnClickListener(v -> { if (web != null && web.canGoBack()) web.goBack(); });
        nav.addView(back);
        Button forward = makeButton("▶");
        forward.setOnClickListener(v -> { if (web != null) web.goForward(); });
        nav.addView(forward);
        Button reload = makeButton("ATUALIZAR");
        reload.setOnClickListener(v -> { if (web != null) web.reload(); });
        nav.addView(reload);

        address = new EditText(this);
        address.setSingleLine(true);
        address.setTextColor(Color.WHITE);
        address.setHintTextColor(Color.LTGRAY);
        address.setHint("Digite um endereço ou pesquise");
        address.setTextSize(16);
        address.setPadding(dp(14), 0, dp(14), 0);
        address.setImeOptions(EditorInfo.IME_ACTION_GO);
        address.setSelectAllOnFocus(true);
        address.setBackground(round(PANEL, 12));
        LinearLayout.LayoutParams addressParams = new LinearLayout.LayoutParams(0, dp(46), 1);
        addressParams.setMargins(dp(8), 0, 0, 0);
        nav.addView(address, addressParams);
        address.setOnEditorActionListener((v, action, event) -> {
            if (action == EditorInfo.IME_ACTION_GO ||
                (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                navigate(address.getText().toString());
                hideKeyboard();
                return true;
            }
            return false;
        });
        page.addView(nav);

        web = new WebView(this);
        web.setBackgroundColor(Color.WHITE);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setLoadsImagesAutomatically(true);
        s.setSupportZoom(true);
        s.setBuiltInZoomControls(true);
        s.setDisplayZoomControls(false);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setGeolocationEnabled(false);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        web.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String scheme = uri.getScheme();
                if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) return false;
                return true;
            }
            @Override public void onPageFinished(WebView view, String url) {
                address.setText(url);
                status.setText("Página carregada");
            }
        });
        web.setWebChromeClient(new WebChromeClient());
        page.addView(web, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));

        status = new TextView(this);
        status.setText("Pronto");
        status.setTextColor(0xFF9FB0C5);
        status.setTextSize(12);
        status.setPadding(dp(2), dp(7), 0, 0);
        page.addView(status);
        setContentView(page);
    }

    private void showHome() {
        String html = "<!doctype html><html><head><meta name='viewport' content='width=device-width, initial-scale=1'>"
          + "<style>body{margin:0;background:#07111f;color:#fff;font-family:Arial;padding:5vw}"
          + "h1{font-size:32px;color:#49d7b0}p{color:#aebed0;font-size:18px}"
          + ".grid{display:flex;flex-wrap:wrap;gap:18px;margin-top:35px}"
          + "a{display:block;text-decoration:none;color:white;background:#172b43;border:2px solid #28415d;"
          + "border-radius:18px;padding:28px 34px;font-size:23px;font-weight:bold;min-width:190px}"
          + "a:focus{border-color:#49d7b0;background:#20435a;outline:none}</style></head><body>"
          + "<h1>Bem-vindo ao Zortéa Browser</h1><p>Navegue pela internet usando o controle remoto da sua TV.</p>"
          + "<div class='grid'>"
          + tile("YouTube","https://www.youtube.com")
          + tile("Netflix","https://www.netflix.com")
          + tile("Premiere","https://premiere.globo.com")
          + tile("Pluto TV","https://pluto.tv")
          + "</div><p style='margin-top:40px'>Use a barra de endereço acima para abrir outros sites.</p></body></html>";
        web.loadDataWithBaseURL("https://zorteabrowser.local/", html, "text/html", "UTF-8", null);
        address.setText("");
        status.setText("Página inicial");
    }

    private String tile(String name, String url) {
        return "<a href='" + url + "' onclick=\"location.href='" + url + "';return false\">" + name + "</a>";
    }

    private void navigate(String input) {
        String value = input == null ? "" : input.trim();
        if (value.isEmpty()) return;
        String url;
        if (value.matches("(?i)^https?://.*")) url = value;
        else if (value.matches("(?i)^[a-z0-9.-]+\\.[a-z]{2,}(/.*)?$")) url = "https://" + value;
        else url = "https://www.google.com/search?q=" + Uri.encode(value);
        web.loadUrl(url);
        status.setText("Carregando…");
    }

    private void openCastSettings() {
        try {
            Intent intent = new Intent("android.settings.WIFI_DISPLAY_SETTINGS");
            startActivity(intent);
        } catch (Exception e) {
            try { startActivity(new Intent(android.provider.Settings.ACTION_WIFI_SETTINGS)); }
            catch (Exception ignored) {
                Toast.makeText(this, "Este aparelho não oferece configurações de transmissão.", Toast.LENGTH_LONG).show();
            }
        }
    }

    private Button makeButton(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.WHITE);
        b.setTextSize(12);
        b.setAllCaps(false);
        b.setFocusable(true);
        b.setBackground(round(PANEL, 12));
        b.setPadding(dp(10), 0, dp(10), 0);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, dp(46));
        p.setMargins(0, 0, dp(7), 0);
        b.setLayoutParams(p);
        b.setOnFocusChangeListener((v, focused) -> {
            v.setBackground(round(focused ? 0xFF24506A : PANEL, 12));
        });
        return b;
    }

    private GradientDrawable round(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), 0xFF28415D);
        return d;
    }

    private int dp(int value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private void hideKeyboard() {
        try {
            ((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE))
                .hideSoftInputFromWindow(address.getWindowToken(), 0);
            address.clearFocus();
        } catch (Exception ignored) {}
    }

    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack();
        else showHome();
    }

    @Override protected void onDestroy() {
        if (web != null) { web.stopLoading(); web.destroy(); web = null; }
        super.onDestroy();
    }
}
