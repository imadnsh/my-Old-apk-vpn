package com.applovin.impl.adview.activity;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractC2858y1;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2619j6;
import com.applovin.impl.C2739r2;
import com.applovin.impl.C2819u;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.adview.activity.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ServiceConnectionC2512a implements ServiceConnection {

    /* renamed from: a */
    private final C2782l f23258a;

    /* renamed from: b */
    private final C2803p f23259b;

    /* renamed from: c */
    private final WeakReference f23260c;

    /* renamed from: d */
    private final AtomicBoolean f23261d = new AtomicBoolean();

    /* renamed from: e */
    private Messenger f23262e;

    /* renamed from: com.applovin.impl.adview.activity.a$a */
    public class a implements AppLovinAdLoadListener {
        public a() {
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            AppLovinFullscreenActivity appLovinFullscreenActivity = (AppLovinFullscreenActivity) ServiceConnectionC2512a.this.f23260c.get();
            if (appLovinFullscreenActivity != null) {
                C2803p unused = ServiceConnectionC2512a.this.f23259b;
                if (C2803p.m15039a()) {
                    ServiceConnectionC2512a.this.f23259b.m15050a("AppLovinFullscreenActivity", "Presenting ad...");
                }
                b bVar = new b(ServiceConnectionC2512a.this, null);
                AbstractC2858y1.m15709a((AbstractC2770b) appLovinAd, bVar, bVar, bVar, null, ServiceConnectionC2512a.this.f23258a, appLovinFullscreenActivity, new C8608a(appLovinFullscreenActivity, appLovinAd, bVar));
                return;
            }
            C2803p unused2 = ServiceConnectionC2512a.this.f23259b;
            if (C2803p.m15039a()) {
                ServiceConnectionC2512a.this.f23259b.m15053b("AppLovinFullscreenActivity", "Unable to present ad, parent activity has been GC'd - " + appLovinAd);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i) {
            ServiceConnectionC2512a.this.m11718a("failed_to_receive_ad");
        }

        /* renamed from: com.applovin.impl.adview.activity.a$a$a, reason: collision with other inner class name */
        public class C8608a implements AbstractC2858y1.g {

            /* renamed from: a */
            final /* synthetic */ AppLovinFullscreenActivity f23264a;

            /* renamed from: b */
            final /* synthetic */ AppLovinAd f23265b;

            /* renamed from: c */
            final /* synthetic */ b f23266c;

            public C8608a(AppLovinFullscreenActivity appLovinFullscreenActivity, AppLovinAd appLovinAd, b bVar) {
                this.f23264a = appLovinFullscreenActivity;
                this.f23265b = appLovinAd;
                this.f23266c = bVar;
            }

            @Override // com.applovin.impl.AbstractC2858y1.g
            /* renamed from: a */
            public void mo11458a(AbstractC2858y1 abstractC2858y1) {
                this.f23264a.setPresenter(abstractC2858y1);
                abstractC2858y1.mo11834w();
            }

            @Override // com.applovin.impl.AbstractC2858y1.g
            /* renamed from: a */
            public void mo11459a(String str, Throwable th) {
                C2739r2.m13949a((AbstractC2770b) this.f23265b, this.f23266c, str, th, this.f23264a);
                Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) this.f23265b);
                CollectionUtils.putStringIfValid("source", "processAdResponse", m12719a);
                CollectionUtils.putStringIfValid("error_message", str, m12719a);
                CollectionUtils.putStringIfValid("top_main_method", th.toString(), m12719a);
                ServiceConnectionC2512a.this.f23258a.m14683g().m12568d(C2595h2.f24250I, m12719a);
            }
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.a$b */
    public class b implements AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdVideoPlaybackListener {
        private b() {
        }

        /* renamed from: a */
        private void m11725a(FullscreenAdService.EnumC2511c enumC2511c) {
            m11724a(null, enumC2511c);
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            m11725a(FullscreenAdService.EnumC2511c.AD_CLICKED);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd appLovinAd) {
            m11725a(FullscreenAdService.EnumC2511c.AD_DISPLAYED);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd appLovinAd) {
            m11725a(FullscreenAdService.EnumC2511c.AD_HIDDEN);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackBegan(AppLovinAd appLovinAd) {
            m11725a(FullscreenAdService.EnumC2511c.AD_VIDEO_STARTED);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackEnded(AppLovinAd appLovinAd, double d, boolean z) {
            Bundle bundle = new Bundle();
            bundle.putDouble("percent_viewed", d);
            bundle.putBoolean("fully_watched", z);
            m11724a(bundle, FullscreenAdService.EnumC2511c.AD_VIDEO_ENDED);
        }

        public /* synthetic */ b(ServiceConnectionC2512a serviceConnectionC2512a, a aVar) {
            this();
        }

        /* renamed from: a */
        private void m11724a(Bundle bundle, FullscreenAdService.EnumC2511c enumC2511c) {
            Message obtain = Message.obtain((Handler) null, enumC2511c.m11715b());
            if (bundle != null) {
                obtain.setData(bundle);
            }
            try {
                ServiceConnectionC2512a.this.f23262e.send(obtain);
            } catch (RemoteException e) {
                C2803p unused = ServiceConnectionC2512a.this.f23259b;
                if (C2803p.m15039a()) {
                    ServiceConnectionC2512a.this.f23259b.m15051a("AppLovinFullscreenActivity", "Failed to forward callback (" + enumC2511c.m11715b() + ")", e);
                }
            }
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.a$c */
    public static class c extends Handler {

        /* renamed from: a */
        private final WeakReference f23269a;

        public /* synthetic */ c(ServiceConnectionC2512a serviceConnectionC2512a, a aVar) {
            this(serviceConnectionC2512a);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ServiceConnectionC2512a serviceConnectionC2512a;
            if (message.what != FullscreenAdService.EnumC2511c.AD.m11715b() || (serviceConnectionC2512a = (ServiceConnectionC2512a) this.f23269a.get()) == null) {
                super.handleMessage(message);
            } else {
                serviceConnectionC2512a.m11721b(message.getData().getString(FullscreenAdService.DATA_KEY_RAW_FULL_AD_RESPONSE));
            }
        }

        private c(ServiceConnectionC2512a serviceConnectionC2512a) {
            this.f23269a = new WeakReference(serviceConnectionC2512a);
        }
    }

    public ServiceConnectionC2512a(AppLovinFullscreenActivity appLovinFullscreenActivity, C2782l c2782l) {
        this.f23258a = c2782l;
        this.f23259b = c2782l.m14635Q();
        this.f23260c = new WeakReference(appLovinFullscreenActivity);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.f23261d.compareAndSet(false, true)) {
            if (C2803p.m15039a()) {
                this.f23259b.m15050a("AppLovinFullscreenActivity", "Fullscreen ad service connected to " + componentName);
            }
            this.f23262e = new Messenger(iBinder);
            Message obtain = Message.obtain((Handler) null, FullscreenAdService.EnumC2511c.AD.m11715b());
            obtain.replyTo = new Messenger(new c(this, null));
            try {
                if (C2803p.m15039a()) {
                    this.f23259b.m15050a("AppLovinFullscreenActivity", "Requesting ad from FullscreenAdService...");
                }
                this.f23262e.send(obtain);
            } catch (RemoteException e) {
                if (C2803p.m15039a()) {
                    this.f23259b.m15051a("AppLovinFullscreenActivity", "Failed to send ad request message to FullscreenAdService", e);
                }
                m11718a("failed_to_send_ad_request");
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (this.f23261d.compareAndSet(true, false) && C2803p.m15039a()) {
            this.f23259b.m15050a("AppLovinFullscreenActivity", "FullscreenAdService disconnected from " + componentName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11718a(String str) {
        AppLovinFullscreenActivity appLovinFullscreenActivity = (AppLovinFullscreenActivity) this.f23260c.get();
        if (appLovinFullscreenActivity != null) {
            if (C2803p.m15039a()) {
                this.f23259b.m15050a("AppLovinFullscreenActivity", "Dismissing...");
            }
            appLovinFullscreenActivity.dismiss(str);
        } else if (C2803p.m15039a()) {
            this.f23259b.m15053b("AppLovinFullscreenActivity", "Unable to dismiss parent Activity");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11721b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = JsonUtils.getString(jSONObject, BrandSafetyEvent.f40638f, "");
            if (TextUtils.isEmpty(string)) {
                throw new IllegalStateException("No zone identifier found in ad response: " + jSONObject);
            }
            this.f23258a.m14706s0().m12641a(new C2619j6(jSONObject, C2819u.m15254a(string), SystemClock.elapsedRealtime(), true, new a(), this.f23258a));
        } catch (JSONException e) {
            if (C2803p.m15039a()) {
                this.f23259b.m15051a("AppLovinFullscreenActivity", "Unable to process ad: " + str, e);
            }
            m11718a("failed_to_process_ad");
        }
    }
}
