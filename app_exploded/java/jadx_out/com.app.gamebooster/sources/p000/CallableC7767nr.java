package p000;

import android.content.Context;
import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.google.firebase.remoteconfig.internal.ConfigStorageClient;
import com.vungle.ads.internal.embeddedbrowser.C5919o;
import com.vungle.ads.internal.session.C6259b;
import io.invertase.firebase.messaging.NativeRNFBTurboMessaging;
import io.sentry.C6838O;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* renamed from: nr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class CallableC7767nr implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f53549a;

    /* renamed from: b */
    public final /* synthetic */ Object f53550b;

    public /* synthetic */ CallableC7767nr(Object obj, int i) {
        this.f53549a = i;
        this.f53550b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Void deleteFirebaseInstallationId;
        Object lambda$sendMessage$12;
        Boolean lambda$hasPermission$10;
        switch (this.f53549a) {
            case 0:
                C7841or c7841or = (C7841or) this.f53550b;
                c7841or.f54317g.m35798O();
                C0165CU c0165cu = (C0165CU) c7841or.f54311a;
                synchronized (c0165cu.f1936l) {
                    try {
                        c0165cu.f1931g.mo6361g();
                        c0165cu.f1928d.clear();
                    } catch (IOException | NullPointerException e) {
                        U81 u81 = c0165cu.f1933i;
                        e.getMessage();
                        u81.getClass();
                    }
                    C0032AU c0032au = c0165cu.f1934j;
                    synchronized (c0032au) {
                        c0032au.f227a = false;
                        c0032au.f229c = -1L;
                        c0032au.f228b = -1L;
                    }
                }
                return null;
            case 1:
                return ((ConfigStorageClient) this.f53550b).read();
            case 2:
                deleteFirebaseInstallationId = ((FirebaseInstallations) this.f53550b).deleteFirebaseInstallationId();
                return deleteFirebaseInstallationId;
            case 3:
                C9010Gq0 c9010Gq0 = (C9010Gq0) this.f53550b;
                AbstractC10379bz0.m10865q(c9010Gq0, "this$0");
                return Integer.valueOf(AbstractC13032sC2.m34179d(c9010Gq0.f5298a, "next_alarm_manager_id"));
            case 4:
                return new C14164zA0((JsReplyProxyBoundaryInterface) this.f53550b);
            case 5:
                lambda$sendMessage$12 = NativeRNFBTurboMessaging.lambda$sendMessage$12((ReadableMap) this.f53550b);
                return lambda$sendMessage$12;
            case 6:
                lambda$hasPermission$10 = ((NativeRNFBTurboMessaging) this.f53550b).lambda$hasPermission$10();
                return lambda$hasPermission$10;
            case 7:
                return ((RemoteConfigComponent) this.f53550b).getDefault();
            case 8:
                FirebaseAnalytics.getInstance((Context) ((C10496cj2) this.f53550b).f6811b).resetAnalyticsData();
                return null;
            case 9:
                return C6259b.m28323a((File) this.f53550b);
            case 10:
                C6838O c6838o = (C6838O) this.f53550b;
                try {
                    c6838o.f47506e.getClass();
                    c6838o.f47503b = InetAddress.getLocalHost().getCanonicalHostName();
                    c6838o.f47504c = System.currentTimeMillis() + c6838o.f47502a;
                    c6838o.f47505d.set(false);
                    return null;
                } catch (Throwable th) {
                    c6838o.f47505d.set(false);
                    throw th;
                }
            case 11:
                return (Integer) ((AtomicReference) this.f53550b).get();
            case 12:
                return (Integer) this.f53550b;
            default:
                return C5919o.m27746a((InterfaceC13254te0) this.f53550b);
        }
    }
}
