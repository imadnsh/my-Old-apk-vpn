package p000;

import android.app.Activity;
import android.os.Bundle;
import com.adjust.sdk.sig.AbstractC2379d;
import com.adjust.sdk.sig.AbstractC2387e2;
import com.adjust.sdk.sig.InterfaceC2422l2;
import com.adjust.sdk.sig.InterfaceC2450r0;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.C2599h6;
import com.applovin.impl.C2648m5;
import com.applovin.impl.C2812t2;
import com.applovin.impl.C2852x4;
import com.applovin.impl.mediation.C2681f;
import com.applovin.impl.sdk.C2774d;
import com.applovin.impl.sdk.C2775e;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.shadow.okhttp3.Call;
import com.applovin.shadow.okhttp3.EventListener;
import com.applovin.shadow.okhttp3.internal.Util;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.ironsource.AbstractC3286A;
import com.ironsource.C3304B;
import com.ironsource.C3412H;
import com.ironsource.C4913b6;
import com.ironsource.C4929c3;
import com.ironsource.InterfaceC3340D;
import com.ironsource.InterfaceC3733Yf;
import com.speedchecker.android.sdk.Public.EDebug;
import com.vungle.ads.internal.platform.C6199c;
import io.sentry.C6826L;
import io.sentry.C6871W1;
import io.sentry.C7129c3;
import io.sentry.C7161d3;
import io.sentry.C7171f3;
import io.sentry.C7180g3;
import io.sentry.C7230k2;
import io.sentry.C7245m2;
import io.sentry.C7315q3;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6813H2;
import io.sentry.InterfaceC6816I1;
import io.sentry.InterfaceC7168f0;
import io.sentry.InterfaceC7202i3;
import io.sentry.InterfaceC7256o;
import io.sentry.InterfaceC7317r0;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.C6906I;
import io.sentry.android.core.C6954g;
import io.sentry.android.core.C6957h0;
import io.sentry.android.core.FeedbackShakeIntegration;
import io.sentry.android.core.InterfaceC6899E0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.SentryPerformanceProvider;
import io.sentry.android.core.internal.gestures.GestureDetectorOnGestureListenerC6966g;
import io.sentry.android.replay.C7074m;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.capture.AbstractC7052c;
import io.sentry.android.replay.capture.C7062m;
import io.sentry.cache.AbstractC7130a;
import io.sentry.cache.C7132c;
import io.sentry.cache.C7136g;
import io.sentry.cache.tape.C7138b;
import io.sentry.cache.tape.C7140d;
import io.sentry.cache.tape.C7145i;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7307w;
import io.sentry.util.InterfaceC7389e;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: cl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C10502cl2 implements EventListener.Factory, InterfaceC13171t42, InterfaceC9418Oe0, InterfaceC3733Yf.a, OnSuccessListener, InterfaceC3340D, InterfaceC2450r0, InterfaceC11067gA2, C2774d.b, MaxAdapter.OnCompletionListener, C2852x4.b, InterfaceC7202i3, InterfaceC6816I1, InterfaceC6899E0, InterfaceC0268E4, InterfaceC7389e, InterfaceC6813H2 {

    /* renamed from: a */
    public final /* synthetic */ int f22761a;

    /* renamed from: b */
    public final /* synthetic */ Object f22762b;

    public /* synthetic */ C10502cl2(ActivityLifecycleIntegration activityLifecycleIntegration, InterfaceC7317r0 interfaceC7317r0) {
        this.f22761a = 15;
        this.f22762b = interfaceC7317r0;
    }

    @Override // com.ironsource.InterfaceC3340D
    /* renamed from: a */
    public AbstractC3286A mo11146a(C3304B c3304b, C3412H c3412h) {
        AbstractC3286A m21282a;
        m21282a = C4929c3.m21282a((C4929c3) this.f22762b, c3304b, c3412h);
        return m21282a;
    }

    @Override // p000.InterfaceC9418Oe0
    public Object apply(Object obj) {
        List m14263a;
        Bundle m11905c;
        switch (this.f22761a) {
            case 2:
                m14263a = AbstractC2770b.m14263a((Zw2) this.f22762b, (C2648m5) obj);
                return m14263a;
            default:
                m11905c = ((AbstractC2546c3) this.f22762b).m11905c((C2648m5) obj);
                return m11905c;
        }
    }

    /* renamed from: b */
    public C7230k2 m11150b(C7230k2 c7230k2, C6826L c6826l) {
        InterfaceC6813H2 interfaceC6813H2 = (InterfaceC6813H2) this.f22762b;
        C7305u c7305u = c7230k2.f47585c;
        if (c7305u != null) {
            String str = c7305u.f49147a;
            str.getClass();
            if (str.equals("sentry.java.android.react-native")) {
                c7230k2.m30654b("event.origin", "android");
                c7230k2.m30654b("event.environment", "java");
            } else if (str.equals("sentry.native.android.react-native")) {
                c7230k2.m30654b("event.origin", "android");
                c7230k2.m30654b("event.environment", "native");
            }
        }
        return interfaceC6813H2 != null ? ((C10502cl2) interfaceC6813H2).m11150b(c7230k2, c6826l) : c7230k2;
    }

    @Override // io.sentry.InterfaceC7202i3
    /* renamed from: c */
    public void mo8130c(C7180g3 c7180g3) {
        C7161d3 c7161d3 = (C7161d3) this.f22762b;
        InterfaceC7256o interfaceC7256o = c7161d3.f48682q;
        if (interfaceC7256o != null) {
            interfaceC7256o.mo30610a(c7180g3);
        }
        C7129c3 c7129c3 = c7161d3.f48671f;
        C7315q3 c7315q3 = c7161d3.f48683r;
        if (c7315q3.f49192g == null) {
            if (c7129c3.f48597a) {
                c7161d3.mo31092v(c7129c3.f48598b, null);
                return;
            }
            return;
        }
        if (c7315q3.f49191f) {
            ListIterator listIterator = c7161d3.f48668c.listIterator();
            while (listIterator.hasNext()) {
                C7180g3 c7180g32 = (C7180g3) listIterator.next();
                if (!c7180g32.f48747g && c7180g32.f48742b == null) {
                    return;
                }
            }
        }
        c7161d3.mo31088r();
    }

    @Override // com.ironsource.InterfaceC3733Yf.a
    public void cancel() {
        C4913b6.m21194a((ScheduledFuture) this.f22762b);
    }

    @Override // com.applovin.shadow.okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        EventListener asFactory$lambda$8;
        asFactory$lambda$8 = Util.asFactory$lambda$8((EventListener) this.f22762b, call);
        return asFactory$lambda$8;
    }

    @Override // p000.InterfaceC11067gA2
    /* renamed from: d */
    public void mo11151d(int i, Object obj) {
        RunnableC13153sy2 runnableC13153sy2 = (RunnableC13153sy2) this.f22762b;
        if (i == 300) {
            EDebug.m27038l("UPnPInternetStats::Error: " + obj);
            runnableC13153sy2.f57420R += obj;
        }
    }

    @Override // io.sentry.util.InterfaceC7389e
    /* renamed from: e */
    public Object mo11152e() {
        C7145i c7145i;
        int i = this.f22761a;
        Object obj = this.f22762b;
        switch (i) {
            case 21:
                C7245m2 c7245m2 = (C7245m2) obj;
                int i2 = SentryPerformanceProvider.f47809f;
                return c7245m2;
            case 27:
                return ((C7132c) obj).f48601a.getSerializer();
            default:
                C7136g c7136g = (C7136g) obj;
                SentryAndroidOptions sentryAndroidOptions = c7136g.f48615a;
                File m30965b = AbstractC7130a.m30965b(sentryAndroidOptions, ".scope-cache");
                if (m30965b == null) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
                    return new C7138b();
                }
                File file = new File(m30965b, "breadcrumbs.json");
                try {
                    try {
                        int maxBreadcrumbs = sentryAndroidOptions.getMaxBreadcrumbs();
                        RandomAccessFile m30987h0 = C7145i.m30987h0(file, false);
                        try {
                            c7145i = new C7145i(file, m30987h0, maxBreadcrumbs, false);
                        } finally {
                            m30987h0.close();
                        }
                    } catch (IOException e) {
                        sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to create breadcrumbs queue", e);
                        return new C7138b();
                    }
                } catch (IOException unused) {
                    file.delete();
                    try {
                        c7145i = new C7145i(file, C7145i.m30987h0(file, false), sentryAndroidOptions.getMaxBreadcrumbs(), false);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new C7140d(c7145i, new C6871W1(c7136g, 8));
        }
    }

    @Override // p000.InterfaceC13171t42
    public Object execute() {
        Xu2 xu2 = (Xu2) this.f22762b;
        Iterator it = ((Iterable) ((AK1) xu2.f18106b).m151g(new C12088mV0(28))).iterator();
        while (it.hasNext()) {
            xu2.f18107c.m10616a((C1572Xk) it.next(), 1, false);
        }
        return null;
    }

    @Override // io.sentry.InterfaceC6816I1
    /* renamed from: h */
    public void mo10650h(InterfaceC7168f0 interfaceC7168f0) {
        C7171f3 mo30462I;
        Date date;
        int i = this.f22761a;
        Object obj = this.f22762b;
        switch (i) {
            case 15:
                int i2 = ActivityLifecycleIntegration.f47641v;
                interfaceC7168f0.mo30474U(new C8585zg(29, (InterfaceC7317r0) obj, interfaceC7168f0));
                break;
            case 16:
            case 20:
            case 21:
            default:
                C7062m c7062m = (C7062m) obj;
                AbstractC10379bz0.m10865q(interfaceC7168f0, "it");
                interfaceC7168f0.mo30491r(c7062m.m30917h());
                String screen = interfaceC7168f0.getScreen();
                c7062m.f48379l.setValue(c7062m, AbstractC7052c.f48367u[2], screen != null ? AbstractC13814x12.m35618d1(FilenameUtils.EXTENSION_SEPARATOR, screen, screen) : null);
                break;
            case 17:
                ((AtomicReference) obj).set(interfaceC7168f0.m36878clone());
                break;
            case 18:
                AtomicLong atomicLong = ((C6957h0) obj).f47943a;
                if (atomicLong.get() == 0 && (mo30462I = interfaceC7168f0.mo30462I()) != null && (date = mo30462I.f48699a) != null) {
                    atomicLong.set(date.getTime());
                    break;
                }
                break;
            case 19:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                C7171f3 mo30462I2 = interfaceC7168f0.mo30462I();
                if (mo30462I2 != null && mo30462I2.f48699a != null) {
                    atomicBoolean.set(true);
                    break;
                }
                break;
            case 22:
                interfaceC7168f0.mo30474U(new C6954g(4, (GestureDetectorOnGestureListenerC6966g) obj, interfaceC7168f0));
                break;
            case 23:
                ((InterfaceC7317r0[]) obj)[0] = interfaceC7168f0.mo30485l();
                break;
            case 24:
                int i3 = ReplayIntegration.f48327p;
                AbstractC10379bz0.m10865q(interfaceC7168f0, "it");
                interfaceC7168f0.mo30491r(((C7074m) obj).f48442c);
                break;
            case 25:
                int i4 = ReplayIntegration.f48327p;
                AbstractC10379bz0.m10865q(interfaceC7168f0, "it");
                if (AbstractC10379bz0.m10859k(interfaceC7168f0.mo30489p(), (C7307w) obj)) {
                    interfaceC7168f0.mo30491r(C7307w.f49159b);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009c  */
    @Override // p000.InterfaceC0268E4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onActivityResult(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f22762b
            io.sentry.android.core.d r0 = (io.sentry.android.core.C6948d) r0
            r2 = r11
            android.net.Uri r2 = (android.net.Uri) r2
            if (r2 == 0) goto La6
            java.lang.Object r11 = r0.f47922a
            io.sentry.android.core.L0 r11 = (io.sentry.android.core.AlertDialogC6913L0) r11
            java.lang.Object r1 = r0.f47923b
            r7 = r1
            io.sentry.U2 r7 = (io.sentry.C6864U2) r7
            java.lang.Object r0 = r0.f47924c
            r8 = r0
            android.widget.Button r8 = (android.widget.Button) r8
            io.sentry.o2 r9 = r11.f47742d
            android.content.Context r0 = r11.getContext()
            android.content.ContentResolver r1 = r0.getContentResolver()
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L48
            if (r1 == 0) goto L55
            boolean r0 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L4a
            if (r0 == 0) goto L55
            java.lang.String r0 = "_size"
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L4a
            r3 = -1
            if (r0 == r3) goto L55
            boolean r3 = r1.isNull(r0)     // Catch: java.lang.Throwable -> L4a
            if (r3 != 0) goto L55
            long r3 = r1.getLong(r0)     // Catch: java.lang.Throwable -> L4a
            r1.close()     // Catch: java.lang.Throwable -> L48
            goto L6b
        L48:
            r0 = move-exception
            goto L5b
        L4a:
            r0 = move-exception
            r3 = r0
            r1.close()     // Catch: java.lang.Throwable -> L50
            goto L54
        L50:
            r0 = move-exception
            r3.addSuppressed(r0)     // Catch: java.lang.Throwable -> L48
        L54:
            throw r3     // Catch: java.lang.Throwable -> L48
        L55:
            if (r1 == 0) goto L69
            r1.close()     // Catch: java.lang.Throwable -> L48
            goto L69
        L5b:
            io.sentry.util.AbstractC7386b.m31280u(r0)
            io.sentry.ILogger r1 = r7.getLogger()
            io.sentry.t2 r3 = io.sentry.EnumC7361t2.WARNING
            java.lang.String r4 = "Unable to determine the size of the selected screenshot, the attachment size limit is applied when the feedback is captured."
            r1.mo30504f(r3, r4, r0)
        L69:
            r3 = -1
        L6b:
            long r0 = r7.getMaxAttachmentSize()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L9c
            io.sentry.ILogger r0 = r7.getLogger()
            io.sentry.t2 r1 = io.sentry.EnumC7361t2.WARNING
            long r2 = r7.getMaxAttachmentSize()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "Selected screenshot is larger than the maxAttachmentSize of %d bytes, dropping it."
            r0.mo30505i(r1, r3, r2)
            android.content.Context r11 = r11.getContext()
            r9.getClass()
            java.lang.String r0 = "Screenshot is too large"
            r1 = 0
            android.widget.Toast r11 = android.widget.Toast.makeText(r11, r0, r1)
            r11.show()
            goto La6
        L9c:
            r11.f47746h = r2
            r9.getClass()
            java.lang.String r11 = "Remove screenshot"
            r8.setText(r11)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10502cl2.onActivityResult(java.lang.Object):void");
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter.OnCompletionListener
    public void onCompletion(MaxAdapter.InitializationStatus initializationStatus, String str) {
        C2681f.m13357a((C2852x4) this.f22762b, initializationStatus, str);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        C6199c.m28197a((C6199c) this.f22762b, (AppSetIdInfo) obj);
    }

    public /* synthetic */ C10502cl2(Object obj, int i) {
        this.f22761a = i;
        this.f22762b = obj;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2450r0
    /* renamed from: a */
    public Object mo11147a(Object obj) {
        switch (this.f22761a) {
            case 7:
                return AbstractC2379d.m11386a((AbstractC2379d) this.f22762b, obj);
            default:
                return AbstractC2387e2.m11402a((InterfaceC2422l2) this.f22762b, ((Integer) obj).intValue());
        }
    }

    @Override // com.applovin.impl.sdk.C2774d.b
    /* renamed from: a */
    public void mo11149a(C2774d.a aVar) {
        ((C2775e) this.f22762b).m14467c(aVar);
    }

    @Override // com.applovin.impl.C2852x4.b
    /* renamed from: a */
    public void mo5650a(boolean z, Object obj, Object obj2) {
        ((C2599h6) this.f22762b).m12514a(z, (C2812t2) obj, (Exception) obj2);
    }

    @Override // io.sentry.android.core.InterfaceC6899E0
    /* renamed from: a */
    public void mo11148a() {
        FeedbackShakeIntegration feedbackShakeIntegration = (FeedbackShakeIntegration) this.f22762b;
        WeakReference weakReference = feedbackShakeIntegration.f47696e;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        Boolean bool = C6906I.f47714e.f47718d;
        if (activity == null || feedbackShakeIntegration.f47694c == null || !feedbackShakeIntegration.f47695d || feedbackShakeIntegration.m30709c(activity) || Boolean.TRUE.equals(bool)) {
            return;
        }
        activity.runOnUiThread(new RunnableC11336hr2(29, feedbackShakeIntegration, activity));
    }
}
