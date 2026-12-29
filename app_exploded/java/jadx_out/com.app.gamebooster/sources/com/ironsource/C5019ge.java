package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.p002os.OutcomeReceiver;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.metadata.C5173a;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.unity3d.mediation.LevelPlay;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C10319bf0;
import p000.E12;
import p000.InterfaceC13254te0;

/* renamed from: com.ironsource.ge */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5019ge {

    /* renamed from: a */
    private final InterfaceC3599R7 f35117a;

    /* renamed from: b */
    private final InterfaceC13254te0 f35118b;

    /* renamed from: c */
    private final InterfaceC3725Y7 f35119c;

    /* renamed from: d */
    private final Executor f35120d;

    /* renamed from: com.ironsource.ge$a */
    public /* synthetic */ class a extends C10319bf0 implements InterfaceC13254te0 {

        /* renamed from: a */
        public static final a f35121a = new a();

        public a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // p000.InterfaceC13254te0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* renamed from: com.ironsource.ge$b */
    public static final class b implements OutcomeReceiver {
        public b() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            AbstractC10379bz0.m10865q(exc, "error");
            C5019ge.this.m21842a(exc.getMessage());
        }

        public void onResult(Object obj) {
            C5019ge.this.m21845c();
        }
    }

    public C5019ge() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: b */
    private final boolean m21844b(Context context) {
        return IronSourceUtils.m23053c(context);
    }

    /* renamed from: d */
    private final void m21846d() {
        this.f35117a.mo17760a(new C3526N5(EnumC3544O5.f29390m, (JSONObject) null));
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public final void m21847c(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        m21846d();
        try {
            MeasurementManager m22222a = C5100l0.m22222a(context);
            if (m22222a == null) {
                m21842a("could not obtain measurement manager");
            } else {
                m22222a.registerTrigger(m21838a(context), this.f35120d, m21839a());
            }
        } catch (Exception e) {
            m21842a(e.getMessage());
            C3327C4.m17884d().m17887a(e);
        }
    }

    public C5019ge(InterfaceC3599R7 interfaceC3599R7, InterfaceC13254te0 interfaceC13254te0, InterfaceC3725Y7 interfaceC3725Y7, Executor executor) {
        AbstractC10379bz0.m10865q(interfaceC3599R7, "eventManager");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "getTimeFunction");
        AbstractC10379bz0.m10865q(interfaceC3725Y7, "serviceProvider");
        AbstractC10379bz0.m10865q(executor, "executor");
        this.f35117a = interfaceC3599R7;
        this.f35118b = interfaceC13254te0;
        this.f35119c = interfaceC3725Y7;
        this.f35120d = executor;
    }

    /* renamed from: b */
    private final String m21843b() {
        String str;
        ConcurrentHashMap<String, List<String>> m18357c = C3387Fa.m18352b().m18357c();
        List<String> list = m18357c != null ? m18357c.get(C5173a.f36465b) : null;
        return (list == null || (str = (String) AbstractC8207tz.m34795Q0(list)) == null) ? "" : str;
    }

    /* renamed from: a */
    private final Uri m21838a(Context context) {
        InterfaceC3528N7 mo20255a = this.f35119c.mo20255a();
        String m23025a = IronSourceUtils.m23025a(context);
        Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").authority("android-att.ironsrc.mobi").path("register_trigger").appendQueryParameter("osVersion", Build.VERSION.RELEASE).appendQueryParameter("apiLevel", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter("deviceModel", Build.MODEL);
        LevelPlay.m27288a();
        Uri build = appendQueryParameter.appendQueryParameter("sdkVersion", "9.8.0").appendQueryParameter("bundleID", context.getPackageName()).appendQueryParameter(C4933c7.f34710l1, mo20255a.mo19119I(context)).appendQueryParameter(C4933c7.f34677a1, mo20255a.mo19174z(context)).appendQueryParameter("auid", mo20255a.mo19138e(context)).appendQueryParameter("isFirstSession", String.valueOf(m21844b(context))).appendQueryParameter("coppa", m21843b()).appendQueryParameter(C4933c7.f34703j0, String.valueOf(C5100l0.m22221a())).appendQueryParameter("origin", "1").appendQueryParameter("timestamp", String.valueOf(((Number) this.f35118b.invoke()).longValue())).appendQueryParameter(C5126m4.j.f36072x, mo20255a.mo19136d(context)).appendQueryParameter("deviceCarrier", mo20255a.mo19170v(context)).appendQueryParameter("connectionType", m23025a).appendQueryParameter(C5047i4.f35225b, String.valueOf(E12.m1726m0(m23025a, C5047i4.f35225b, true))).build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return build;
    }

    public /* synthetic */ C5019ge(InterfaceC3599R7 interfaceC3599R7, InterfaceC13254te0 interfaceC13254te0, InterfaceC3725Y7 interfaceC3725Y7, Executor executor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C4957dc.f34873x.m21537d().mo20263q() : interfaceC3599R7, (i & 2) != 0 ? a.f35121a : interfaceC13254te0, (i & 4) != 0 ? C4957dc.f34873x.m21537d() : interfaceC3725Y7, (i & 8) != 0 ? Executors.newSingleThreadExecutor() : executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m21845c() {
        this.f35117a.mo17760a(new C3526N5(EnumC3544O5.f29399n, (JSONObject) null));
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private final OutcomeReceiver m21839a() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m21842a(String str) {
        this.f35117a.mo17760a(new C3526N5(EnumC3544O5.f29408o, IronSourceNetworkBridge.jsonObjectInit().put("reason", str)));
    }
}
