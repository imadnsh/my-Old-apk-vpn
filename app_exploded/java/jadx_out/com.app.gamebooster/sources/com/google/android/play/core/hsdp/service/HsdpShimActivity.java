package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.adjust.sdk.Constants;
import java.util.HashMap;
import p000.AbstractC12163mv2;
import p000.AbstractC13032sC2;
import p000.C13029sB2;
import p000.C13844xB2;
import p000.InterfaceC12706qC2;
import p000.RQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class HsdpShimActivity extends Activity {

    /* renamed from: a */
    public String f27296a = null;

    /* renamed from: b */
    public boolean f27297b = false;

    /* renamed from: a */
    public final void m16490a(boolean z) {
        HashMap hashMap;
        C13844xB2 c13844xB2;
        IBinder windowToken = getWindow().getDecorView().getWindowToken();
        if (windowToken == null) {
            throw new IllegalStateException("windowToken is null");
        }
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("target_package_name");
        if (stringExtra == null) {
            throw new IllegalStateException("targetPackageName is null");
        }
        InterfaceC12706qC2 m34180d0 = AbstractC13032sC2.m34180d0(this, HsdpDeepLinkServiceFactory.createHsdpServiceIntent());
        if (!z && stringExtra.equals(this.f27296a) && (c13844xB2 = (C13844xB2) ((C13029sB2) m34180d0).f56794c.get(stringExtra)) != null && c13844xB2.f60206a == 2) {
            if (Log.isLoggable("HsdpShimActivity", 4)) {
                Log.i("HsdpShimActivity", "HSDP is already showing for " + stringExtra + ", ignore.");
                return;
            }
            return;
        }
        this.f27296a = stringExtra;
        this.f27297b = false;
        String stringExtra2 = intent.getStringExtra(Constants.REFERRER);
        if (stringExtra2 == null) {
            throw new IllegalStateException("referrer is null");
        }
        String stringExtra3 = intent.getStringExtra("deeplink_url");
        if (stringExtra3 == null) {
            throw new IllegalStateException("deeplinkUrl is null");
        }
        boolean booleanExtra = intent.getBooleanExtra("auto_trigger", false);
        Bundle bundleExtra = intent.getBundleExtra("extra_query_params_bundle");
        if (bundleExtra != null) {
            hashMap = new HashMap();
            for (String str : bundleExtra.keySet()) {
                String string = bundleExtra.getString(str);
                if (string == null) {
                    string = "";
                }
                hashMap.put(str, string);
            }
        } else {
            hashMap = null;
        }
        ((C13029sB2) m34180d0).m34138a(stringExtra, stringExtra3, windowToken, AbstractC12163mv2.m32555b(this, getResources().getConfiguration().screenWidthDp), AbstractC12163mv2.m32556c(this), booleanExtra, new RQ1(this, stringExtra, stringExtra2, hashMap));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.i("HsdpShimActivity", "shim activity onAttachedToWindow");
        m16490a(false);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Log.i("HsdpShimActivity", "shim activity onConfigurationChanged");
        m16490a(true);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131559057);
        Window window = getWindow();
        window.setLayout(-1, -1);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Log.i("HsdpShimActivity", "shim activity onDestroy");
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Log.i("HsdpShimActivity", "shim activity onNewIntent");
        setIntent(intent);
        m16490a(false);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        Log.i("HsdpShimActivity", "shim activity onPause");
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        Log.i("HsdpShimActivity", "shim activity onResume");
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        Log.i("HsdpShimActivity", "shim activity onStart");
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        Log.i("HsdpShimActivity", "shim activity onStop");
    }
}
