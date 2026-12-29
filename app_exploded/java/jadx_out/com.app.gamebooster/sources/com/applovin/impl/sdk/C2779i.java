package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2779i implements AppLovinBroadcastManager.Receiver {

    /* renamed from: a */
    private final C2782l f25666a;

    /* renamed from: b */
    private final AtomicReference f25667b;

    /* renamed from: c */
    private final Handler f25668c;

    /* renamed from: d */
    private final Handler f25669d;

    /* renamed from: e */
    private final AtomicLong f25670e = new AtomicLong(0);

    /* renamed from: f */
    private long f25671f;

    /* renamed from: g */
    private long f25672g;

    /* renamed from: h */
    private long f25673h;

    /* renamed from: com.applovin.impl.sdk.i$b */
    public enum b {
        INELIGIBLE,
        IDLE,
        MONITORING
    }

    /* renamed from: com.applovin.impl.sdk.i$c */
    public class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (C2779i.this.f25667b.get() != b.MONITORING) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis() - C2779i.this.f25670e.get();
            if (currentTimeMillis >= 0 && currentTimeMillis <= C2779i.this.f25671f) {
                C2779i.this.f25669d.postDelayed(this, C2779i.this.f25673h);
                return;
            }
            C2779i.this.f25667b.set(b.INELIGIBLE);
            AppLovinBroadcastManager.unregisterReceiver(C2779i.this);
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            if (stackTrace.length > 0) {
                StackTraceElement stackTraceElement = stackTrace[0];
                str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            } else {
                str = "None";
            }
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - C2782l.m14608o());
            HashMap hashMap = new HashMap(3);
            hashMap.put("top_main_method", str);
            hashMap.put("source", C2779i.this.f25666a.m14613B0() ? "non_first_session" : "first_session");
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putString(jSONObject, "seconds_since_app_launch", String.valueOf(seconds));
            List m14428a = C2779i.this.f25666a.m14685h().m14428a();
            if (!CollectionUtils.isEmpty(m14428a)) {
                JsonUtils.putJsonArray(jSONObject, "ad_info", new JSONArray((Collection) m14428a));
            }
            hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, jSONObject.toString());
            C2779i.this.f25666a.m14617E().m12568d(C2595h2.f24269R0, hashMap);
        }
    }

    /* renamed from: com.applovin.impl.sdk.i$d */
    public class d implements Runnable {
        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C2779i.this.f25667b.get() != b.MONITORING) {
                return;
            }
            C2779i.this.f25670e.set(System.currentTimeMillis());
            C2779i.this.f25668c.postDelayed(this, C2779i.this.f25672g);
        }
    }

    public C2779i(C2782l c2782l) {
        this.f25666a = c2782l;
        this.f25667b = new AtomicReference(!AbstractC2817t7.m15214c(c2782l) ? b.IDLE : b.INELIGIBLE);
        this.f25668c = new Handler(C2782l.m14609p().getMainLooper());
        HandlerThread handlerThread = new HandlerThread("AppLovinSdk:anr_detector");
        handlerThread.start();
        this.f25669d = new Handler(handlerThread.getLooper());
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            m14521b();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m14523c();
        }
    }

    /* renamed from: b */
    private void m14521b() {
        AtomicReference atomicReference = this.f25667b;
        b bVar = b.MONITORING;
        b bVar2 = b.IDLE;
        while (true) {
            if (atomicReference.compareAndSet(bVar, bVar2)) {
                this.f25668c.removeCallbacksAndMessages(null);
                this.f25669d.removeCallbacksAndMessages(null);
                break;
            } else if (atomicReference.get() != bVar) {
                break;
            }
        }
        this.f25666a.m14685h().m14433b(this);
    }

    /* renamed from: c */
    private void m14523c() {
        if (this.f25666a.m14699o0().getCurrentApplicationState() == SessionTracker.EnumC2767e.PAUSED) {
            return;
        }
        AtomicReference atomicReference = this.f25667b;
        b bVar = b.IDLE;
        b bVar2 = b.MONITORING;
        while (true) {
            if (atomicReference.compareAndSet(bVar, bVar2)) {
                this.f25668c.post(new d());
                this.f25669d.postDelayed(new c(), this.f25673h / 2);
                break;
            } else if (atomicReference.get() != bVar) {
                break;
            }
        }
        this.f25666a.m14685h().m14431a(this);
    }

    /* renamed from: d */
    private void m14525d() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f25671f = ((Long) this.f25666a.m14652a(C2548c5.f23743m6)).longValue();
        this.f25672g = ((Long) this.f25666a.m14652a(C2548c5.f23752n6)).longValue();
        this.f25673h = ((Long) this.f25666a.m14652a(C2548c5.f23761o6)).longValue();
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* renamed from: a */
    public void m14530a() {
        if (this.f25667b.get() == b.INELIGIBLE) {
            return;
        }
        if (!((Boolean) this.f25666a.m14652a(C2548c5.f23734l6)).booleanValue()) {
            m14521b();
        } else {
            m14525d();
            m14523c();
        }
    }
}
