package com.ironsource;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterConsentInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13386uQ1;
import p000.AbstractC8207tz;
import p000.AbstractC9327Mm1;
import p000.C11441iX1;
import p000.C90;
import p000.Yt2;

/* renamed from: com.ironsource.k4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5085k4 {

    /* renamed from: a */
    private final C5198na f35370a;

    /* renamed from: b */
    private Boolean f35371b;

    /* renamed from: c */
    private ConcurrentHashMap<String, Boolean> f35372c;

    /* renamed from: d */
    private final InterfaceC3528N7 f35373d;

    /* JADX WARN: Multi-variable type inference failed */
    public C5085k4() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: d */
    private final void m22168d() {
        this.f35372c = null;
        this.f35370a.m23133b();
    }

    /* renamed from: a */
    public final Boolean m22169a() {
        return this.f35371b;
    }

    public C5085k4(C5198na c5198na) {
        AbstractC10379bz0.m10865q(c5198na, "globalDataWriter");
        this.f35370a = c5198na;
        this.f35373d = C4957dc.f34873x.m21537d().mo20255a();
    }

    /* renamed from: c */
    private final Boolean m22165c(NetworkSettings networkSettings) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        String providerTypeForReflection = networkSettings != null ? networkSettings.getProviderTypeForReflection() : null;
        if (providerTypeForReflection == null || providerTypeForReflection.length() == 0 || (concurrentHashMap = this.f35372c) == null) {
            return null;
        }
        return concurrentHashMap.get(providerTypeForReflection);
    }

    /* renamed from: a */
    public final void m22176a(boolean z) {
        m22168d();
        this.f35371b = Boolean.valueOf(z);
    }

    /* renamed from: b */
    public final InterfaceC3528N7 m22178b() {
        return this.f35373d;
    }

    /* renamed from: b */
    private final Boolean m22163b(NetworkSettings networkSettings) {
        if (networkSettings == null || networkSettings.isCustomNetwork() || !networkSettings.getApplicationSettings().has(C5104l4.f35447a)) {
            return null;
        }
        return Boolean.valueOf(networkSettings.getApplicationSettings().optBoolean(C5104l4.f35447a));
    }

    /* renamed from: a */
    private final void m22161a(Map<String, Boolean> map) {
        m22167c();
        this.f35372c = new ConcurrentHashMap<>(map);
    }

    public /* synthetic */ C5085k4(C5198na c5198na, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C5198na() : c5198na);
    }

    /* renamed from: c */
    private final void m22167c() {
        this.f35371b = null;
        this.f35370a.m23123a();
    }

    /* renamed from: a */
    public final void m22174a(Map<String, ? extends AbstractAdapter> map, Map<String, ? extends AdapterBaseWrapper> map2) {
        AbstractC10379bz0.m10865q(map, "adapters");
        AbstractC10379bz0.m10865q(map2, "networkAdapters");
        Iterator<? extends AbstractAdapter> it = map.values().iterator();
        while (it.hasNext()) {
            m22172a(it.next(), (NetworkSettings) null);
        }
        for (AdapterBaseWrapper adapterBaseWrapper : map2.values()) {
            AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper.getAdapterBaseInterface();
            if (adapterBaseInterface != null) {
                m22173a(adapterBaseInterface, adapterBaseWrapper.getSettings());
            } else {
                IronLog.INTERNAL.error("adapter is null");
            }
        }
    }

    /* renamed from: b */
    public final void m22179b(Map<String, ? extends AdapterBaseWrapper> map) {
        AbstractC10379bz0.m10865q(map, "networkAdapters");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = this.f35372c;
        if (concurrentHashMap == null) {
            return;
        }
        if (map.isEmpty()) {
            this.f35370a.m23133b();
        } else {
            this.f35370a.m23130a(AbstractC8207tz.m34825u1(AbstractC13386uQ1.m34902s0(AbstractC13386uQ1.m34892i0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(map.values()), new Yt2(4)), new C11441iX1(concurrentHashMap, 14)))));
        }
    }

    /* renamed from: a */
    public final void m22173a(AdapterBaseInterface adapterBaseInterface, NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(adapterBaseInterface, C4933c7.f34663U1);
        try {
            Boolean m22158a = m22158a(networkSettings);
            if (m22158a == null || !(adapterBaseInterface instanceof AdapterConsentInterface)) {
                return;
            }
            ((AdapterConsentInterface) adapterBaseInterface).setConsent(m22158a.booleanValue());
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            String m4812s = AbstractC9327Mm1.m4812s("error while setting consent of ", networkSettings != null ? networkSettings.getProviderName() : null, ": ", th.getLocalizedMessage());
            m22160a(m4812s);
            IronLog.INTERNAL.error(m4812s);
        }
    }

    /* renamed from: a */
    public final void m22172a(AbstractAdapter abstractAdapter, NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(abstractAdapter, C4933c7.f34663U1);
        try {
            Boolean m22158a = m22158a(networkSettings);
            if (m22158a != null) {
                abstractAdapter.setNewConsent(m22158a.booleanValue());
            }
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            String m4812s = AbstractC9327Mm1.m4812s("error while setting consent of ", abstractAdapter.getProviderName(), ": ", th.getLocalizedMessage());
            m22160a(m4812s);
            IronLog.INTERNAL.error(m4812s);
        }
    }

    /* renamed from: a */
    private final Boolean m22158a(NetworkSettings networkSettings) {
        Boolean m22163b = m22163b(networkSettings);
        if (m22163b != null) {
            return m22163b;
        }
        Boolean m22165c = m22165c(networkSettings);
        return m22165c == null ? this.f35371b : m22165c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final String m22159a(AdapterBaseWrapper adapterBaseWrapper) {
        AbstractC10379bz0.m10865q(adapterBaseWrapper, "it");
        return adapterBaseWrapper.getSettings().getProviderTypeForReflection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final boolean m22162a(ConcurrentHashMap concurrentHashMap, String str) {
        AbstractC10379bz0.m10865q(str, IronSourceConstants.EVENTS_PROVIDER);
        return AbstractC10379bz0.m10859k(concurrentHashMap.get(str), Boolean.TRUE);
    }

    /* renamed from: a */
    public final void m22175a(Map<String, Boolean> map, Map<String, ? extends AbstractAdapter> map2, Map<String, ? extends AdapterBaseWrapper> map3) {
        AbstractC10379bz0.m10865q(map, "networkConsents");
        AbstractC10379bz0.m10865q(map2, "adapters");
        AbstractC10379bz0.m10865q(map3, "networkAdapters");
        m22161a(map);
        m22174a(map2, map3);
        m22179b(map3);
    }

    /* renamed from: a */
    public final void m22177a(boolean z, Map<String, ? extends AbstractAdapter> map, Map<String, ? extends AdapterBaseWrapper> map2) {
        AbstractC10379bz0.m10865q(map, "adapters");
        AbstractC10379bz0.m10865q(map2, "networkAdapters");
        m22176a(z);
        m22174a(map, map2);
        this.f35370a.m23132a(z);
    }

    /* renamed from: a */
    private final void m22160a(String str) {
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            if (!TextUtils.isEmpty(str)) {
                jsonObjectInit.put("reason", str);
            }
            C3745Z9.m20353i().mo17760a(new C3526N5(EnumC3544O5.f29274Y6, jsonObjectInit));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: a */
    public final void m22170a(int i) {
        JSONObject m23043b = IronSourceUtils.m23043b(false);
        try {
            m23043b.put(IronSourceConstants.EVENTS_EXT1, i + ";" + this.f35373d.mo19117G(ContextProvider.getInstance().getApplicationContext()));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(C90.m1082d0(e));
        }
        C4957dc.f34873x.m21537d().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29318e, m23043b));
    }

    /* renamed from: a */
    public final void m22171a(int i, Map<String, ? extends NetworkSettings> map) {
        JSONObject applicationSettings;
        AbstractC10379bz0.m10865q(map, C3624Se.f29847b);
        String mo19117G = this.f35373d.mo19117G(ContextProvider.getInstance().getApplicationContext());
        IronLog ironLog = IronLog.API;
        ironLog.general("TCF Additional Consent: " + mo19117G);
        ironLog.general("CMP ID: " + i);
        ironLog.general("Network Consent Reporting:");
        ironLog.general("----------------------------");
        Collection<? extends NetworkSettings> values = map.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            NetworkSettings networkSettings = (NetworkSettings) obj;
            if (networkSettings.getProviderDefaultInstance() != null && !AbstractC10379bz0.m10859k(networkSettings.getProviderDefaultInstance(), IronSourceConstants.SUPERSONIC_CONFIG_NAME) && (applicationSettings = networkSettings.getApplicationSettings()) != null && applicationSettings.has(C5104l4.f35447a)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (hashSet.add(((NetworkSettings) next).getProviderDefaultInstance())) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            NetworkSettings networkSettings2 = (NetworkSettings) it2.next();
            IronLog ironLog2 = IronLog.API;
            String providerDefaultInstance = networkSettings2.getProviderDefaultInstance();
            JSONObject applicationSettings2 = networkSettings2.getApplicationSettings();
            ironLog2.general(providerDefaultInstance + ": " + (applicationSettings2 != null ? Boolean.valueOf(applicationSettings2.optBoolean(C5104l4.f35447a)) : null));
        }
    }
}
