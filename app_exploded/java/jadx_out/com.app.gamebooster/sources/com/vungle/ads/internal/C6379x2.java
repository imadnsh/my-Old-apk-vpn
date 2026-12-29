package com.vungle.ads.internal;

import android.content.Context;
import android.os.Handler;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.iab.omid.library.vungle.AbstractC3234d;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.InvalidAppId;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.SdkNotInitialized;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.downloader.C5890u;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.model.C6059j3;
import com.vungle.ads.internal.network.AbstractC6163h0;
import com.vungle.ads.internal.network.AbstractC6175t;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.presenter.AbstractC6225k0;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.C6277a;
import com.vungle.ads.internal.task.C6294r;
import com.vungle.ads.internal.task.InterfaceC6283g;
import com.vungle.ads.internal.util.AbstractC6340a0;
import com.vungle.ads.internal.util.AbstractC6342b0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13186t92;
import p000.AbstractC13190tB0;
import p000.AbstractC13814x12;
import p000.AbstractC6490eM;
import p000.AbstractC8272uz;
import p000.C12994s00;
import p000.OM0;
import p000.RA2;
import p000.RunnableC11393iA2;

/* renamed from: com.vungle.ads.internal.x2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6379x2 {

    /* renamed from: a */
    public AtomicBoolean f42806a = new AtomicBoolean(false);

    /* renamed from: b */
    public AtomicBoolean f42807b = new AtomicBoolean(false);

    /* renamed from: c */
    public final CopyOnWriteArrayList f42808c = new CopyOnWriteArrayList();

    /* renamed from: d */
    public final C6143n2 f42809d = new C6143n2(Sdk.SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);

    /* renamed from: b */
    public static void m28602b(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m27607s()) {
            AbstractC6225k0.m28250a(context);
        }
    }

    /* renamed from: a */
    public final void m28605a(Context context, String str, InitializationListener initializationListener) {
        AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(initializationListener, "initializationCallback");
        AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, new C6003m2(Sdk.SDKMetric.SDKMetricType.SDK_INIT_API), (C6362u) null, 6);
        this.f42809d.mo28077e();
        this.f42808c.add(initializationListener);
        if (!AbstractC13814x12.m35599K0(str)) {
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (Character.isLetterOrDigit(charAt) || charAt == '.') {
                }
            }
            if (AbstractC6342b0.m28504a()) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28588b("VungleInitializer", "Init: SDK is supported only for API versions 25 and above.");
                m28606a(new SdkVersionTooLow("Init: SDK is supported only for API versions 25 and above.").logError$vungle_ads_release());
                return;
            }
            if (this.f42806a.get()) {
                boolean z2 = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("VungleInitializer", "init already complete");
                ConfigManager.INSTANCE.getClass();
                String m27588b = ConfigManager.m27588b();
                if (m27588b != null && !m27588b.equalsIgnoreCase(str)) {
                    StringBuilder m34593k = AbstractC13186t92.m34593k("init called with app id ", str, ", but the SDK already uses ", m27588b, "; keeping ");
                    m34593k.append(m27588b);
                    AbstractC6363v.m28589c("VungleInitializer", m34593k.toString());
                }
                m28603a();
                return;
            }
            if (!this.f42807b.getAndSet(true)) {
                ConfigManager.INSTANCE.getClass();
                ConfigManager.m27591d(str);
                ((C5934d) ((InterfaceC5931a) AbstractC13019s81.m34079V(OM0.f10861a, new C6276t2(context)).getValue())).m27772b().m27785a(new RunnableC11393iA2(this, str, 14, context), new RA2(this, 1));
                return;
            }
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("VungleInitializer", "init already in progress");
            ConfigManager.INSTANCE.getClass();
            String m27588b2 = ConfigManager.m27588b();
            if (m27588b2 == null || m27588b2.equalsIgnoreCase(str)) {
                return;
            }
            StringBuilder m34593k2 = AbstractC13186t92.m34593k("init called with app id ", str, ", but the SDK already uses ", m27588b2, "; keeping ");
            m34593k2.append(m27588b2);
            AbstractC6363v.m28589c("VungleInitializer", m34593k2.toString());
            return;
        }
        StringBuilder m4597n = AbstractC0804Lz.m4597n("App id invalid: ", str, ", package name: ");
        m4597n.append(context.getPackageName());
        m28606a(new InvalidAppId(m4597n.toString()).logError$vungle_ads_release());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [s00] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.ArrayList] */
    /* renamed from: a */
    public static final void m28601a(C6379x2 c6379x2, Context context, String str) {
        boolean z;
        ?? r0;
        AbstractC10379bz0.m10865q(c6379x2, "this$0");
        AbstractC10379bz0.m10865q(context, "$context");
        AbstractC10379bz0.m10865q(str, "$appId");
        boolean z2 = AbstractC6490eM.m29076n(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        boolean z3 = AbstractC6490eM.m29076n(context, "android.permission.INTERNET") == 0;
        if (z2 && z3) {
            try {
                PrivacyManager.INSTANCE.m28290a(context);
                OM0 om0 = OM0.f10861a;
                ((VungleApiClient) AbstractC13019s81.m34079V(om0, new C6185o2(context)).getValue()).m28097c(str);
                Lazy m34079V = AbstractC13019s81.m34079V(om0, new C6195p2(context));
                ConfigManager configManager = ConfigManager.INSTANCE;
                FilePreferences filePreferences = (FilePreferences) m34079V.getValue();
                configManager.getClass();
                C6059j3 m27577a = ConfigManager.m27577a(filePreferences, str);
                if (m27577a != null) {
                    configManager.m27612a(context, m27577a, EnumC6255s0.INIT_CACHED, null);
                    ConfigManager.m27589c();
                    z = true;
                } else {
                    z = false;
                }
                File[] listFiles = ((PathProvider) AbstractC13019s81.m34079V(om0, new C6249q2(context)).getValue()).getVmDir().listFiles();
                if (listFiles != null) {
                    ArrayList arrayList = new ArrayList();
                    for (File file : listFiles) {
                        if (file.isDirectory()) {
                            arrayList.add(file);
                        }
                    }
                    r0 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        r0.add(((File) it.next()).getName());
                    }
                } else {
                    r0 = C12994s00.f56619a;
                }
                Lazy m34079V2 = AbstractC13019s81.m34079V(OM0.f10861a, new C6253r2(context));
                boolean z4 = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("VungleInitializer", "Running cleanup jobs.");
                ((C6294r) ((InterfaceC6283g) m34079V2.getValue())).m28388a(C6277a.m28370a(null, r0, 1));
                c6379x2.f42806a.set(true);
                c6379x2.m28603a();
                m28602b(context);
                if (z) {
                    return;
                }
                ConfigManager configManager2 = ConfigManager.INSTANCE;
                C6257s2 c6257s2 = new C6257s2(c6379x2, context);
                configManager2.getClass();
                ConfigManager.m27581a(context, c6257s2);
                return;
            } catch (Throwable th) {
                boolean z5 = AbstractC6364w.f42790a;
                AbstractC6363v.m28585a("VungleInitializer", "Cannot get config", th);
                if (c6379x2.f42806a.get()) {
                    return;
                }
                c6379x2.m28606a(new SdkNotInitialized("Config: Failed to initialize SDK").logError$vungle_ads_release());
                return;
            }
        }
        boolean z6 = AbstractC6364w.f42790a;
        AbstractC6363v.m28588b("VungleInitializer", "Network permissions not granted");
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C6298u2(c6379x2));
    }

    /* renamed from: a */
    public static final void m28600a(C6379x2 c6379x2) {
        AbstractC10379bz0.m10865q(c6379x2, "this$0");
        c6379x2.m28606a(new OutOfMemory("Config: Out of Memory").logError$vungle_ads_release());
    }

    /* renamed from: a */
    public final void m28606a(VungleError vungleError) {
        this.f42807b.set(false);
        String localizedMessage = vungleError.getLocalizedMessage();
        if (localizedMessage == null) {
            StringBuilder m17298a = AbstractC3251l.m17298a("Exception code is ");
            m17298a.append(vungleError.getCom.adapty.internal.data.serialization.BackendInternalErrorDeserializer.CODE java.lang.String());
            localizedMessage = m17298a.toString();
        }
        this.f42809d.m27800a(Sdk.SDKMetric.SDKMetricType.INIT_TO_FAIL_CALLBACK_DURATION_MS);
        this.f42809d.mo28076d();
        AnalyticsClient.INSTANCE.m27571a(this.f42809d, (C6362u) null, localizedMessage);
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C6371v2(this, vungleError));
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28588b("VungleInitializer", localizedMessage);
    }

    /* renamed from: a */
    public final void m28603a() {
        this.f42807b.set(false);
        this.f42809d.m27800a(Sdk.SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);
        this.f42809d.mo28076d();
        AnalyticsClient.m27564a(AnalyticsClient.INSTANCE, this.f42809d, (C6362u) null, 6);
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("onSuccess ");
        m17298a.append(Thread.currentThread().getId());
        AbstractC6363v.m28583a("VungleInitializer", m17298a.toString());
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C6375w2(this));
    }

    /* renamed from: a */
    public final void m28604a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        C6297u1 c6297u1 = ServiceLocator.f41613d;
        ServiceLocator m28405b = C6297u1.m28405b();
        if (m28405b != null && m28405b.m27618c()) {
            ((C5890u) m28405b.getService(C5890u.class)).m27676a();
        }
        c6297u1.m28407a();
        AbstractC13190tB0 abstractC13190tB0 = VungleApiClient.f42256n;
        AbstractC6175t.m28162a();
        AbstractC6225k0.m28254c();
        ConfigManager.INSTANCE.m27611a(context);
        this.f42806a.set(false);
        this.f42807b.set(false);
        this.f42808c.clear();
    }

    /* renamed from: a */
    public final void m28607a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "integrationName");
        AbstractC10379bz0.m10865q(str2, "version");
        if (AbstractC13814x12.m35599K0(str)) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28588b("VungleInitializer", "integrationName is empty");
            return;
        }
        String m28123d = AbstractC6163h0.m28123d();
        String m17210a = AbstractC3234d.m17210a(str, !AbstractC13814x12.m35599K0(str2) ? "/".concat(str2) : "");
        if (AbstractC13814x12.m35631y0(m28123d, m17210a, false)) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("VungleInitializer", "Wrapper info already set");
            return;
        }
        AbstractC6163h0.m28122c(m28123d + ';' + m17210a);
        if (this.f42806a.get()) {
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("VungleInitializer", "VUNGLE WARNING: SDK already initialized, you should've set wrapper info before");
        }
    }
}
