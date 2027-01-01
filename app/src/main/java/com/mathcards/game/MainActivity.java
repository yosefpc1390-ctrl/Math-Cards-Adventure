package com.mathcards.game;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.*;
public class MainActivity extends Activity {
 WebView web;
 @Override public void onCreate(Bundle b){super.onCreate(b); web=new WebView(this); setContentView(web); WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(false); s.setAllowContentAccess(false); web.setWebViewClient(new WebViewClient(){ @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){ if("mailto".equals(r.getUrl().getScheme())){try{startActivity(new Intent(Intent.ACTION_SENDTO,r.getUrl()));}catch(Exception e){android.widget.Toast.makeText(MainActivity.this,"Email app not found",0).show();}return true;} return true; } }); web.loadUrl("file:///android_asset/index.html"); }
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
