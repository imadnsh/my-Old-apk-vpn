package com.ironsource;

import android.content.Context;
import com.ironsource.C3476K9;
import com.ironsource.C5115lf;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.EnumC12072mN0;
import p000.SB0;
import p000.Uw2;

/* renamed from: com.ironsource.Kb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3478Kb {
    /* renamed from: a */
    public final void m18872a(@InterfaceC3460Jb Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.getLevelPlayThread().m21698a(runnable);
    }

    /* renamed from: c */
    public final void m18886c(boolean z) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put(IronSourceConstants.EVENTS_EXT1, String.valueOf(z));
        C3751Zf.m20367a(EnumC3544O5.f29147J, jsonObjectInit);
    }

    /* renamed from: a */
    public static /* synthetic */ void m18865a(C3478Kb c3478Kb, Runnable runnable, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postOnUIThread");
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        c3478Kb.m18873a(runnable, j);
    }

    /* renamed from: b */
    public final void m18883b(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }

    /* renamed from: a */
    public final void m18873a(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(AbstractRunnableC4983a.f35023a.m21695a(runnable), j);
    }

    /* renamed from: b */
    public final C3463Je m18881b(C3463Je c3463Je) {
        AbstractC10379bz0.m10865q(c3463Je, "error");
        return c3463Je.m18726c() == 2080 ? new C3463Je(c3463Je.m18726c(), "serverResponseIsNotValid") : c3463Je;
    }

    /* renamed from: a */
    public final void m18870a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        C3476K9.a aVar = C3476K9.f28844a;
        Context applicationContext = context.getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        aVar.m18855a(applicationContext);
    }

    /* renamed from: a */
    public final IronSource.EnumC5137a[] m18880a(EnumC12072mN0... enumC12072mN0Arr) {
        AbstractC10379bz0.m10865q(enumC12072mN0Arr, "adFormats");
        ArrayList arrayList = new ArrayList();
        for (EnumC12072mN0 enumC12072mN0 : enumC12072mN0Arr) {
            arrayList.add(m18868a(enumC12072mN0));
        }
        return (IronSource.EnumC5137a[]) arrayList.toArray(new IronSource.EnumC5137a[0]);
    }

    /* renamed from: b */
    public final void m18884b(String str, int i, String str2) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put("errorCode", i);
        jsonObjectInit.putOpt("reason", str2);
        jsonObjectInit.put("mediationAdUnitId", str);
        jsonObjectInit.put("isMultipleAdUnits", 1);
        C3751Zf.m20367a(EnumC3544O5.f29299b7, jsonObjectInit);
    }

    /* renamed from: a */
    public final IronSource.EnumC5137a m18868a(EnumC12072mN0 enumC12072mN0) {
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        return Uw2.m7538a(enumC12072mN0);
    }

    /* renamed from: a */
    public final boolean m18879a(AdapterBaseInterface adapterBaseInterface, IronSource.EnumC5137a enumC5137a, String str) {
        AbstractC10379bz0.m10865q(adapterBaseInterface, "networkAdapter");
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(str, "providerName");
        return C3751Zf.m20370a(adapterBaseInterface, enumC5137a, str);
    }

    /* renamed from: a */
    public static /* synthetic */ void m18863a(C3478Kb c3478Kb, long j, C5115lf.a aVar, long j2, JSONObject jSONObject, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendInitSuccessEvent");
        }
        if ((i & 8) != 0) {
            jSONObject = IronSourceNetworkBridge.jsonObjectInit();
        }
        c3478Kb.m18869a(j, aVar, j2, jSONObject);
    }

    /* renamed from: a */
    public final void m18869a(long j, C5115lf.a aVar, long j2, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(aVar, "responseOrigin");
        AbstractC10379bz0.m10865q(jSONObject, "data");
        try {
            jSONObject.put("isMultipleAdUnits", 1);
            jSONObject.put("duration", j);
            String m22346b = aVar.m22346b();
            AbstractC10379bz0.m10864p(m22346b, "getValue(...)");
            jSONObject.put(IronSourceConstants.EVENTS_EXT1, m18862a(m22346b, j2));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        C3751Zf.m20367a(EnumC3544O5.f29219S, jSONObject);
    }

    /* renamed from: b */
    public final void m18885b(boolean z) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put(IronSourceConstants.EVENTS_EXT1, String.valueOf(z));
        C3751Zf.m20367a(EnumC3544O5.f29139I, jsonObjectInit);
    }

    /* renamed from: b */
    public final void m18882b() {
        C3751Zf.m20367a(EnumC3544O5.f29398m7, IronSourceNetworkBridge.jsonObjectInit());
    }

    /* renamed from: a */
    public final C3463Je m18867a(C3463Je c3463Je) {
        AbstractC10379bz0.m10865q(c3463Je, "error");
        int m18726c = c3463Je.m18726c();
        if (m18726c != 2070) {
            return m18726c != 2110 ? c3463Je : new C3463Je(c3463Je.m18726c(), IronSourceConstants.FALSE_AVAILABILITY_REASON_BAD_REQUEST);
        }
        return new C3463Je(c3463Je.m18726c(), "noServerResponse");
    }

    /* renamed from: a */
    private final String m18862a(String str, long j) {
        return "responseOrigin=" + str + ";delayTimeAfterInitProcess=" + j;
    }

    /* renamed from: a */
    public static /* synthetic */ void m18864a(C3478Kb c3478Kb, C3463Je c3463Je, long j, JSONObject jSONObject, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendInitFailedEvent");
        }
        if ((i & 4) != 0) {
            jSONObject = IronSourceNetworkBridge.jsonObjectInit();
        }
        c3478Kb.m18871a(c3463Je, j, jSONObject);
    }

    /* renamed from: a */
    public final void m18871a(C3463Je c3463Je, long j, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(c3463Je, "error");
        AbstractC10379bz0.m10865q(jSONObject, "data");
        try {
            jSONObject.put("errorCode", c3463Je.m18726c());
            jSONObject.put("reason", c3463Je.m18727d());
            jSONObject.put("isMultipleAdUnits", 1);
            jSONObject.put("duration", j);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        C3751Zf.m20367a(EnumC3544O5.f29211R, jSONObject);
    }

    /* renamed from: a */
    public final void m18875a(String str, EnumC12072mN0 enumC12072mN0, int i, String str2) {
        AbstractC10379bz0.m10865q(str, "placementName");
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put("errorCode", i);
        jsonObjectInit.putOpt("reason", str2);
        jsonObjectInit.put("placement", str);
        jsonObjectInit.put(C5199nb.f36721f, enumC12072mN0.f52445a);
        jsonObjectInit.put("adf", C3751Zf.m20373c(Uw2.m7538a(enumC12072mN0)));
        jsonObjectInit.put("isMultipleAdUnits", 1);
        C3751Zf.m20367a(EnumC3544O5.f29282Z6, jsonObjectInit);
    }

    /* renamed from: a */
    public final void m18874a(String str, int i, String str2) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put("errorCode", i);
        jsonObjectInit.putOpt("reason", str2);
        jsonObjectInit.put("mediationAdUnitId", str);
        jsonObjectInit.put("isMultipleAdUnits", 1);
        C3751Zf.m20367a(EnumC3544O5.f29290a7, jsonObjectInit);
    }

    /* renamed from: a */
    public final void m18876a(Map<String, Boolean> map) {
        AbstractC10379bz0.m10865q(map, "networkConsents");
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put(IronSourceConstants.EVENTS_EXT1, AbstractC8207tz.m34802X0(map.entrySet(), ";", null, null, new SB0(2), 30));
        C3751Zf.m20367a(EnumC3544O5.f29123G, jsonObjectInit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final CharSequence m18861a(Map.Entry entry) {
        AbstractC10379bz0.m10865q(entry, "<destruct>");
        return ((String) entry.getKey()) + "=" + ((Boolean) entry.getValue()).booleanValue();
    }

    /* renamed from: a */
    public final void m18877a(boolean z) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put(IronSourceConstants.EVENTS_EXT1, String.valueOf(z));
        C3751Zf.m20367a(EnumC3544O5.f29131H, jsonObjectInit);
    }

    /* renamed from: a */
    public final boolean m18878a() {
        return C4957dc.f34873x.m21537d().mo20257f().mo18651c();
    }
}
