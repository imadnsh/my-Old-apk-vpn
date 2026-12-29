package p000;

import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.view.SurfaceView;
import com.applovin.impl.sdk.C2783m;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.reactnative.AppLovinMAXModuleImpl;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.ironsource.AbstractC3286A;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.qmdeve.blurview.base.BaseBlurView;
import java.util.Objects;

/* renamed from: f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC6535f implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f44549a;

    /* renamed from: b */
    public final /* synthetic */ int f44550b;

    /* renamed from: c */
    public final /* synthetic */ Object f44551c;

    /* renamed from: d */
    public final /* synthetic */ Object f44552d;

    /* renamed from: e */
    public final /* synthetic */ Object f44553e;

    public /* synthetic */ RunnableC6535f(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f44549a = i2;
        this.f44552d = obj;
        this.f44553e = obj2;
        this.f44550b = i;
        this.f44551c = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44549a) {
            case 0:
                AbstractC3286A.m17493a((AbstractC3286A) this.f44552d, (AdapterErrorType) this.f44553e, this.f44550b, (String) this.f44551c);
                return;
            case 1:
                ((AppLovinMAXModuleImpl) this.f44552d).lambda$setAdViewWidth$7(this.f44550b, (MaxAdFormat) this.f44553e, (String) this.f44551c);
                return;
            case 2:
                ((BaseBlurView) this.f44552d).lambda$drawLiveViews$0((SurfaceView) this.f44553e, this.f44550b, (Bitmap) this.f44551c);
                return;
            case 3:
                C14250zk2 c14250zk2 = (C14250zk2) this.f44552d;
                C1572Xk c1572Xk = (C1572Xk) this.f44553e;
                int i = this.f44550b;
                Runnable runnable = (Runnable) this.f44551c;
                InterfaceC13334u42 interfaceC13334u42 = c14250zk2.f62004f;
                try {
                    try {
                        H20 h20 = c14250zk2.f62001c;
                        Objects.requireNonNull(h20);
                        ((AK1) interfaceC13334u42).m154p(new WX0(h20, 27));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) c14250zk2.f61999a.getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            ((AK1) interfaceC13334u42).m154p(new C0156CM(i, c14250zk2, c1572Xk));
                        } else {
                            c14250zk2.m36353a(c1572Xk, i);
                        }
                    } catch (SynchronizationException unused) {
                        c14250zk2.f62002d.m10616a(c1572Xk, i + 1, false);
                    }
                    runnable.run();
                    return;
                } catch (Throwable th) {
                    runnable.run();
                    throw th;
                }
            default:
                ((C2783m) this.f44552d).m14755a((String) this.f44551c, this.f44550b, (String) this.f44553e);
                return;
        }
    }

    public /* synthetic */ RunnableC6535f(int i, MaxAdFormat maxAdFormat, AppLovinMAXModuleImpl appLovinMAXModuleImpl, String str) {
        this.f44549a = 1;
        this.f44552d = appLovinMAXModuleImpl;
        this.f44550b = i;
        this.f44553e = maxAdFormat;
        this.f44551c = str;
    }

    public /* synthetic */ RunnableC6535f(C2783m c2783m, String str, int i, String str2) {
        this.f44549a = 4;
        this.f44552d = c2783m;
        this.f44551c = str;
        this.f44550b = i;
        this.f44553e = str2;
    }
}
