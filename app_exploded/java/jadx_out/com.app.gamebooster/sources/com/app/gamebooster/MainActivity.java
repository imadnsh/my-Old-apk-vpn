package com.app.gamebooster;

import android.R;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.app.gamebooster.turbomodule.vpn.NativeVpnModule;
import com.facebook.react.ReactActivity;
import com.facebook.react.bridge.ReactMarker;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.speedchecker.android.sdk.SpeedcheckerSDK;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.splashscreen.SplashScreenOptions;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12587pY1;
import p000.AbstractC12602pe0;
import p000.AbstractC6692hP;
import p000.C11569jG0;
import p000.C11707k62;
import p000.C12148mq2;
import p000.C12742qU1;
import p000.C13052sM1;
import p000.C1320Ts;
import p000.C13916xh1;
import p000.C14291zy1;
import p000.C1465W4;
import p000.C7473jU;
import p000.C8234uP;
import p000.C8364wN;
import p000.C9513Py1;
import p000.F51;
import p000.GU1;
import p000.IF1;
import p000.Oq2;
import p000.Pq2;
import p000.Q61;
import p000.ViewTreeObserverOnPreDrawListenerC1084QF;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/app/gamebooster/MainActivity;", "Lcom/facebook/react/ReactActivity;", "<init>", "()V", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class MainActivity extends ReactActivity {
    @Override // com.facebook.react.ReactActivity, p000.InterfaceC7955qO
    /* renamed from: a */
    public final void mo6893a() {
        if (Build.VERSION.SDK_INT > 30) {
            super.mo6893a();
        } else {
            if (moveTaskToBack(false)) {
                return;
            }
            super.mo6893a();
        }
    }

    @Override // com.facebook.react.ReactActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, "com.facebook.react", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.facebook.react.ReactActivity
    /* renamed from: i */
    public final C14291zy1 mo16018i() {
        return new C9513Py1(this, new C8234uP(this, AbstractC6692hP.f46256b));
    }

    @Override // com.facebook.react.ReactActivity
    /* renamed from: j */
    public final String mo16019j() {
        return C5126m4.i.f35958c0;
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1234) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        Q61 q61 = NativeVpnModule.Companion;
        Pq2 pq2 = i2 == -1 ? Pq2.f11917b : Pq2.f11918c;
        q61.getClass();
        Q61.m5878c(pq2);
        if (i2 != -1) {
            return;
        }
        C7473jU c7473jU = C8364wN.f59684g;
        if (c7473jU == null) {
            throw new IllegalStateException("KoinApplication has not been started");
        }
        C12148mq2 c12148mq2 = ((Oq2) AbstractC0804Lz.m4589f(IF1.f6249a, Oq2.class, (C13052sM1) ((C1320Ts) c7473jU.f50020b).f15041e, null, null)).f11171a;
        if (c12148mq2 == null) {
            AbstractC6925S.m30769z("MainActivity", "VPN permission granted without a prepared session; not starting.");
            return;
        }
        int i3 = SoftrouterService.f26608j;
        Intent intent2 = new Intent(this, (Class<?>) SoftrouterService.class);
        intent2.setAction("com.app.gamebooster.START");
        intent2.putExtra("com.app.gamebooster.SESSION_CONFIG", c12148mq2);
        startService(intent2);
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        C7473jU c7473jU = C8364wN.f59684g;
        if (c7473jU == null) {
            throw new IllegalStateException("KoinApplication has not been started");
        }
        F51 f51 = (F51) AbstractC0804Lz.m4589f(IF1.f6249a, F51.class, (C13052sM1) ((C1320Ts) c7473jU.f50020b).f15041e, null, null);
        File filesDir = getFilesDir();
        AbstractC10379bz0.m10864p(filesDir, "getFilesDir(...)");
        f51.m2086c(filesDir);
        Application application = getApplication();
        AbstractC10379bz0.m10863o(application, "null cannot be cast to non-null type com.app.gamebooster.MainApplication");
        Context applicationContext = getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        ((MainApplication) application).m16021b(applicationContext);
        GU1 gu1 = new GU1(this);
        ((C11569jG0) gu1.f5026a).mo31474w();
        AbstractC12587pY1.f54877c = gu1;
        ReactMarker.addListener(AbstractC12587pY1.f54878d);
        View findViewById = findViewById(R.id.content);
        findViewById.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC1084QF(findViewById, 2));
        SplashScreenOptions splashScreenOptions = new SplashScreenOptions();
        if (AbstractC12587pY1.f54877c != null) {
            long duration = splashScreenOptions.getDuration();
            GU1 gu12 = AbstractC12587pY1.f54877c;
            if (gu12 == null) {
                AbstractC10379bz0.m10851d0("splashScreen");
                throw null;
            }
            ((C11569jG0) gu12.f5026a).mo31461D(new C12742qU1(duration));
        }
        super.onCreate(null);
        Context applicationContext2 = getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext2, "getApplicationContext(...)");
        AbstractC12602pe0.m33336K(applicationContext2, getIntent());
        SpeedcheckerSDK.init(this);
        SpeedcheckerSDK.SpeedTest.setOnSpeedTestListener(new C13916xh1());
        C11707k62 c11707k62 = new C11707k62(1);
        C11707k62 c11707k622 = new C11707k62(2);
        Context applicationContext3 = getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext3, "getApplicationContext(...)");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        IntentFilter intentFilter2 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        IntentFilter intentFilter3 = new IntentFilter("com.app.gamebooster.app_VPN_DISCONNECT");
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            applicationContext3.registerReceiver(c11707k622, intentFilter, 2);
            applicationContext3.registerReceiver(c11707k62, intentFilter2, 2);
            applicationContext3.registerReceiver(c11707k62, intentFilter3, 4);
        } else {
            applicationContext3.registerReceiver(c11707k622, intentFilter);
            applicationContext3.registerReceiver(c11707k62, intentFilter2);
            applicationContext3.registerReceiver(c11707k62, intentFilter3);
        }
        Log.i("ActivityUtils", "Registered broadcast receivers");
        Context applicationContext4 = getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext4, "getApplicationContext(...)");
        if (i < 31) {
            return;
        }
        NetworkRequest build = new NetworkRequest.Builder().addTransportType(1).build();
        ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext4.getSystemService(ConnectivityManager.class);
        C1465W4 c1465w4 = new C1465W4(applicationContext4, 0);
        connectivityManager.requestNetwork(build, c1465w4);
        connectivityManager.registerNetworkCallback(build, c1465w4);
    }

    @Override // com.facebook.react.ReactActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC10379bz0.m10865q(intent, "intent");
        Context applicationContext = getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        AbstractC12602pe0.m33336K(applicationContext, intent);
        setIntent(intent);
        super.onNewIntent(intent);
    }
}
