package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.C3327C4;
import com.ironsource.C3389Fc;
import com.ironsource.C3526N5;
import com.ironsource.C3745Z9;
import com.ironsource.C3751Zf;
import com.ironsource.C5085k4;
import com.ironsource.EnumC3544O5;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.AdapterDebugInterface;
import com.ironsource.mediationsdk.adunit.adapter.BaseAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAPSDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterMetaDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterTestModeInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.unity3d.mediation.adapters.levelplay.LevelPlayBaseAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.Cx2;
import p000.Dx2;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.mediationsdk.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5141c {

    /* renamed from: k */
    private static final String f36163k = "IronSource";

    /* renamed from: l */
    private static final String f36164l = "com.ironsource.adapters";

    /* renamed from: m */
    private static final String f36165m = "aps";

    /* renamed from: n */
    private static final C5141c f36166n = new C5141c();

    /* renamed from: o */
    private static final Object f36167o = new Object();

    /* renamed from: c */
    private String f36170c;

    /* renamed from: d */
    private String f36171d;

    /* renamed from: e */
    private Boolean f36172e;

    /* renamed from: h */
    private final AtomicBoolean f36175h = new AtomicBoolean(false);

    /* renamed from: i */
    private C5085k4 f36176i = new C5085k4();

    /* renamed from: j */
    private final C3389Fc f36177j = new C3389Fc();

    /* renamed from: a */
    private final ConcurrentHashMap<String, AbstractAdapter> f36168a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private final ConcurrentHashMap<String, AdapterBaseWrapper> f36169b = new ConcurrentHashMap<>();

    /* renamed from: f */
    private final ConcurrentHashMap<String, List<String>> f36173f = new ConcurrentHashMap<>();

    /* renamed from: g */
    private final ConcurrentHashMap<IronSource.EnumC5137a, JSONObject> f36174g = new ConcurrentHashMap<>();

    /* renamed from: com.ironsource.mediationsdk.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f36178a;

        static {
            int[] iArr = new int[IronSource.EnumC5137a.values().length];
            f36178a = iArr;
            try {
                iArr[IronSource.EnumC5137a.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36178a[IronSource.EnumC5137a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36178a[IronSource.EnumC5137a.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36178a[IronSource.EnumC5137a.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public void m22550a(Map<String, Boolean> map) {
        synchronized (f36167o) {
            this.f36176i.m22175a(map, this.f36168a, this.f36169b);
        }
    }

    /* renamed from: b */
    public void m22556b(String str, String str2) {
        this.f36170c = str;
        this.f36171d = str2;
    }

    /* renamed from: g */
    public void m22564g() {
        this.f36168a.clear();
        this.f36169b.clear();
    }

    /* renamed from: h */
    public void m22565h() {
        synchronized (f36167o) {
            this.f36176i.m22179b(this.f36169b);
        }
    }

    /* renamed from: c */
    public static C5141c m22536c() {
        return f36166n;
    }

    /* renamed from: d */
    public void m22561d(boolean z) {
        Iterator<AdapterBaseWrapper> it = this.f36169b.values().iterator();
        while (it.hasNext()) {
            m22517a(it.next().getAdapterBaseInterface(), z);
        }
    }

    /* renamed from: e */
    public ConcurrentHashMap<String, List<String>> m22562e() {
        return this.f36173f;
    }

    /* renamed from: f */
    public ConcurrentHashMap<String, AdapterBaseWrapper> m22563f() {
        return this.f36169b;
    }

    /* renamed from: b */
    public void m22557b(boolean z) {
        synchronized (f36167o) {
            this.f36176i.m22176a(z);
            this.f36176i.m22174a(this.f36168a, this.f36169b);
        }
    }

    /* renamed from: c */
    public void m22559c(boolean z) {
        synchronized (f36167o) {
            this.f36176i.m22177a(z, this.f36168a, this.f36169b);
        }
    }

    /* renamed from: d */
    public ConcurrentHashMap<String, LevelPlayBaseAdapter> m22560d() {
        ConcurrentHashMap<String, LevelPlayBaseAdapter> concurrentHashMap = new ConcurrentHashMap<>();
        for (String str : this.f36169b.keySet()) {
            AdapterBaseWrapper adapterBaseWrapper = this.f36169b.get(str);
            if (adapterBaseWrapper != null && (adapterBaseWrapper.getAdapterBaseInterface() instanceof LevelPlayBaseAdapter)) {
                concurrentHashMap.put(str, (LevelPlayBaseAdapter) adapterBaseWrapper.getAdapterBaseInterface());
            }
        }
        return concurrentHashMap;
    }

    /* renamed from: a */
    public AbstractAdapter m22546a(NetworkSettings networkSettings) {
        return m22502a(m22528b(networkSettings), networkSettings.getProviderTypeForReflection());
    }

    /* renamed from: a */
    public AbstractAdapter m22547a(NetworkSettings networkSettings, JSONObject jSONObject, boolean z) {
        String str;
        String m22528b = m22528b(networkSettings);
        String providerTypeForReflection = z ? "IronSource" : networkSettings.getProviderTypeForReflection();
        synchronized (f36167o) {
            try {
                if (this.f36168a.containsKey(m22528b)) {
                    return this.f36168a.get(m22528b);
                }
                AbstractAdapter m22502a = m22502a(m22528b, providerTypeForReflection);
                if (m22502a == null) {
                    m22534b(m22528b + " adapter was not loaded");
                    return null;
                }
                m22502a.setProviderNetworkKey(networkSettings.getProviderNetworkKey());
                try {
                    str = m22502a.getCoreSDKVersion();
                } catch (Throwable th) {
                    C3327C4.m17884d().m17887a(th);
                    String str2 = "error while retrieving coreSDKVersion " + m22502a.getProviderName() + ": " + th.getLocalizedMessage();
                    m22512a(EnumC3544O5.f29250V6, str2);
                    IronLog.INTERNAL.error(str2);
                    str = "Unknown";
                }
                m22542c(m22528b + " was allocated (adapter version: " + m22502a.getVersion() + ", sdk version: " + str + ")");
                m22538c(m22502a);
                this.f36177j.m18367a(m22502a);
                m22513a(m22502a);
                this.f36176i.m22172a(m22502a, networkSettings);
                m22530b(m22502a);
                m22524a(jSONObject, m22502a, providerTypeForReflection);
                this.f36168a.put(m22528b, m22502a);
                return m22502a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public void m22558c(String str, List<String> list) {
        synchronized (f36167o) {
            try {
                this.f36173f.put(str, list);
                if (!this.f36168a.isEmpty()) {
                    IronSourceUtils.m23073i("setMetaData key = " + str + ", values = " + list);
                    m22535b(str, list);
                }
                m22521a(str, list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public Boolean m22554b() {
        Boolean m22169a;
        synchronized (f36167o) {
            m22169a = this.f36176i.m22169a();
        }
        return m22169a;
    }

    /* renamed from: b */
    private void m22532b(AdapterBaseInterface adapterBaseInterface) {
        Boolean bool = this.f36172e;
        if (bool == null || !(adapterBaseInterface instanceof AdapterDebugInterface)) {
            return;
        }
        try {
            ((AdapterDebugInterface) adapterBaseInterface).setAdapterDebug(bool.booleanValue());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            String str = "error while setting adapterDebug of " + adapterBaseInterface.getClass().getSimpleName() + ": " + e.getLocalizedMessage();
            m22512a(EnumC3544O5.f29250V6, str);
            m22542c(str);
        }
    }

    /* renamed from: c */
    private void m22540c(AdapterBaseInterface adapterBaseInterface) {
        if (adapterBaseInterface == null) {
            return;
        }
        for (String str : this.f36173f.keySet()) {
            List<String> list = this.f36173f.get(str);
            if (list != null && (adapterBaseInterface instanceof AdapterMetaDataInterface)) {
                m22519a(new Dx2(adapterBaseInterface, str, list, 1), adapterBaseInterface.getClass().getSimpleName());
            }
        }
    }

    /* renamed from: b */
    private void m22530b(AbstractAdapter abstractAdapter) {
        Boolean bool = this.f36172e;
        if (bool != null) {
            try {
                abstractAdapter.setAdapterDebug(bool);
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
                String str = "error while setting adapterDebug of " + abstractAdapter.getProviderName() + ": " + th.getLocalizedMessage();
                m22512a(EnumC3544O5.f29250V6, str);
                m22542c(str);
            }
        }
    }

    /* renamed from: c */
    private void m22538c(AbstractAdapter abstractAdapter) {
        if (abstractAdapter == null) {
            return;
        }
        for (String str : this.f36173f.keySet()) {
            List<String> list = this.f36173f.get(str);
            if (list != null) {
                m22519a(new Cx2(abstractAdapter, str, list, 1), abstractAdapter.getProviderName());
            }
        }
    }

    /* renamed from: c */
    private String m22537c(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a, UUID uuid) {
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(uuid != null ? uuid.toString() : "", "-");
        m4816w.append(enumC5137a.toString());
        m4816w.append("-");
        m4816w.append(networkSettings.getProviderName());
        return m4816w.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m22533b(AdapterBaseInterface adapterBaseInterface, String str, List list) {
        ((AdapterMetaDataInterface) adapterBaseInterface).setMetaData(str, list);
        IronSourceUtils.m23073i(adapterBaseInterface.getClass().getSimpleName() + "Adapter setMetaData key = " + str + ", values = " + list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m22531b(AbstractAdapter abstractAdapter, String str, List list) {
        abstractAdapter.setMetaData(str, list);
        IronSourceUtils.m23073i(abstractAdapter.getProviderName() + "Adapter setMetaData key = " + str + ", values = " + list);
    }

    /* renamed from: c */
    private void m22541c(NetworkSettings networkSettings) {
        IronLog.INTERNAL.error(AbstractC8323vk.m35202m("Missing package definition for ", networkSettings.getProviderTypeForReflection()));
    }

    /* renamed from: b */
    private void m22535b(String str, List<String> list) {
        for (AbstractAdapter abstractAdapter : this.f36168a.values()) {
            m22519a(new Cx2(abstractAdapter, str, list, 0), abstractAdapter.getProviderName());
        }
    }

    /* renamed from: a */
    private void m22524a(JSONObject jSONObject, AbstractAdapter abstractAdapter, String str) {
        if (str.equalsIgnoreCase("IronSource") && this.f36175h.compareAndSet(false, true)) {
            m22542c(AbstractC8323vk.m35203n("SDK5 earlyInit  <", str, ">"));
            try {
                abstractAdapter.earlyInit(this.f36170c, this.f36171d, jSONObject);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                String str2 = "error while calling early init for " + abstractAdapter.getProviderName() + ": " + e.getLocalizedMessage();
                m22512a(EnumC3544O5.f29250V6, str2);
                IronLog.INTERNAL.error(str2);
            }
        }
    }

    /* renamed from: b */
    private String m22528b(NetworkSettings networkSettings) {
        if (networkSettings.isMultipleInstances()) {
            return networkSettings.getProviderDefaultInstance();
        }
        return networkSettings.getProviderName();
    }

    /* renamed from: c */
    private void m22542c(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "AdapterRepository: " + str, 0);
    }

    /* renamed from: b */
    public AdapterBaseInterface m22553b(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a, UUID uuid) {
        String m22537c;
        String providerTypeForReflection;
        if (networkSettings.isCustomNetwork()) {
            m22537c = m22528b(networkSettings);
        } else {
            m22537c = m22537c(networkSettings, enumC5137a, uuid);
        }
        if (this.f36169b.containsKey(m22537c)) {
            return this.f36169b.get(m22537c).getAdapterBaseInterface();
        }
        if (networkSettings.isCustomNetwork()) {
            providerTypeForReflection = networkSettings.getCustomNetworkAdapterName(null);
        } else {
            providerTypeForReflection = networkSettings.getProviderTypeForReflection();
        }
        AdapterBaseInterface m22503a = m22503a(m22537c, providerTypeForReflection, networkSettings);
        return (m22503a != null || networkSettings.isCustomNetwork()) ? m22503a : m22506a(networkSettings, enumC5137a, m22537c);
    }

    /* renamed from: a */
    private AbstractAdapter m22502a(String str, String str2) {
        try {
            Class<?> cls = Class.forName(m22510a(str2));
            return (AbstractAdapter) cls.getMethod(IronSourceConstants.START_ADAPTER, String.class).invoke(cls, str);
        } catch (Exception e) {
            String str3 = "Error while loading adapter - exception = " + e.getLocalizedMessage();
            m22512a(EnumC3544O5.f29250V6, str3);
            m22534b(str3);
            return null;
        }
    }

    /* renamed from: b */
    private JSONObject m22529b(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a) {
        int i = a.f36178a[enumC5137a.ordinal()];
        if (i == 1) {
            return networkSettings.getRewardedVideoSettings();
        }
        if (i == 2) {
            return networkSettings.getInterstitialSettings();
        }
        if (i == 3) {
            return networkSettings.getBannerSettings();
        }
        if (i != 4) {
            return null;
        }
        return networkSettings.getNativeAdSettings();
    }

    /* renamed from: b */
    public void m22555b(C5180t c5180t) {
        if (m22525a(c5180t)) {
            this.f36177j.m18369a(c5180t);
            c5180t.m22983a(this.f36168a.values(), this.f36169b.values());
            c5180t.m22984b();
            if (StringUtils.toLowerCase(c5180t.m22982a()).equals(f36165m)) {
                m22523a(c5180t.allData());
            }
        }
    }

    /* renamed from: a */
    private static String m22510a(String str) {
        return "com.ironsource.adapters." + StringUtils.toLowerCase(str) + "." + str + "Adapter";
    }

    /* renamed from: a */
    private String m22511a(String str, IronSource.EnumC5137a enumC5137a) {
        StringBuilder sb = new StringBuilder("com.ironsource.adapters.");
        sb.append(StringUtils.toLowerCase(str));
        sb.append(".");
        sb.append(StringUtils.toLowerCase(m22507a(enumC5137a)));
        sb.append(".");
        sb.append(str);
        return AbstractC0804Lz.m4595l(m22507a(enumC5137a), "Adapter", sb);
    }

    /* renamed from: b */
    private void m22534b(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "AdapterRepository: " + str, 3);
    }

    /* renamed from: a */
    private String m22507a(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == null) {
            return null;
        }
        int i = a.f36178a[enumC5137a.ordinal()];
        if (i == 1) {
            return "Rewarded";
        }
        if (i == 2) {
            return "Interstitial";
        }
        if (i == 3) {
            return "Banner";
        }
        if (i != 4) {
            return null;
        }
        return "NativeAd";
    }

    /* renamed from: a */
    public void m22551a(boolean z) {
        synchronized (f36167o) {
            try {
                this.f36172e = Boolean.valueOf(z);
                Iterator<AbstractAdapter> it = this.f36168a.values().iterator();
                while (it.hasNext()) {
                    m22530b(it.next());
                }
                Iterator<AdapterBaseWrapper> it2 = this.f36169b.values().iterator();
                while (it2.hasNext()) {
                    m22532b(it2.next().getAdapterBaseInterface());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m22552a(boolean z, String str) {
        for (AdapterBaseWrapper adapterBaseWrapper : this.f36169b.values()) {
            if (adapterBaseWrapper.getSettings().getProviderTypeForReflection().equalsIgnoreCase(str)) {
                m22517a(adapterBaseWrapper.getAdapterBaseInterface(), z);
            }
        }
    }

    /* renamed from: a */
    private void m22517a(AdapterBaseInterface adapterBaseInterface, boolean z) {
        if (adapterBaseInterface instanceof AdapterTestModeInterface) {
            try {
                ((AdapterTestModeInterface) adapterBaseInterface).setTestMode(z);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                String str = "error while setting testMode of " + adapterBaseInterface.getClass().getSimpleName() + ": " + e.getLocalizedMessage();
                m22512a(EnumC3544O5.f29250V6, str);
                m22542c(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m22514a(AbstractAdapter abstractAdapter, String str, List list) {
        abstractAdapter.setMetaData(str, list);
        IronSourceUtils.m23073i(abstractAdapter.getProviderName() + "Adapter setMetaData key = " + str + ", values = " + list);
    }

    /* renamed from: a */
    private void m22521a(String str, List<String> list) {
        for (AdapterBaseWrapper adapterBaseWrapper : this.f36169b.values()) {
            AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper.getAdapterBaseInterface();
            if (!adapterBaseWrapper.getSettings().isCustomNetwork() && (adapterBaseInterface instanceof AdapterMetaDataInterface)) {
                m22519a(new Dx2(adapterBaseInterface, str, list, 0), adapterBaseInterface.getClass().getSimpleName());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m22516a(AdapterBaseInterface adapterBaseInterface, String str, List list) {
        ((AdapterMetaDataInterface) adapterBaseInterface).setMetaData(str, list);
        IronSourceUtils.m23073i(adapterBaseInterface.getClass().getSimpleName() + "Adapter setMetaData key = " + str + ", values = " + list);
    }

    /* renamed from: a */
    private void m22519a(Runnable runnable, String str) {
        try {
            runnable.run();
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            String str2 = "Error while setting meta-data for adapter " + str + ": " + th.getLocalizedMessage();
            m22512a(EnumC3544O5.f29250V6, str2);
            m22542c(str2);
        }
    }

    /* renamed from: a */
    private void m22515a(AdapterBaseInterface adapterBaseInterface) {
        if (!(adapterBaseInterface instanceof SetAPSInterface) || this.f36174g.size() == 0) {
            return;
        }
        for (IronSource.EnumC5137a enumC5137a : this.f36174g.keySet()) {
            try {
                JSONObject jSONObject = this.f36174g.get(enumC5137a);
                if (jSONObject != null && jSONObject.length() > 0) {
                    ((SetAPSInterface) adapterBaseInterface).setAPSData(C3751Zf.m20366a(enumC5137a), jSONObject);
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                String str = "error while setting aps data: " + e.getLocalizedMessage();
                m22512a(EnumC3544O5.f29266X6, str);
                m22542c(str);
            }
        }
        this.f36174g.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m22513a(AbstractAdapter abstractAdapter) {
        if (!StringUtils.toLowerCase(abstractAdapter.getProviderName()).equals(f36165m) || this.f36174g.size() == 0) {
            return;
        }
        for (IronSource.EnumC5137a enumC5137a : this.f36174g.keySet()) {
            try {
                JSONObject jSONObject = this.f36174g.get(enumC5137a);
                if (jSONObject != null && jSONObject.length() > 0 && (abstractAdapter instanceof SetAPSInterface)) {
                    ((SetAPSInterface) abstractAdapter).setAPSData(C3751Zf.m20366a(enumC5137a), jSONObject);
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                String str = "error while setting aps data: " + e.getLocalizedMessage();
                m22512a(EnumC3544O5.f29266X6, str);
                m22542c(str);
            }
        }
        this.f36174g.clear();
    }

    /* renamed from: a */
    private C5179s m22506a(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a, String str) {
        AbstractAdapter m22547a = m22547a(networkSettings, m22529b(networkSettings, enumC5137a), false);
        if (m22547a != null) {
            C5179s c5179s = new C5179s(m22547a);
            this.f36169b.put(str, new AdapterBaseWrapper(c5179s, networkSettings));
            return c5179s;
        }
        String str2 = "error creating network adapter " + networkSettings.getProviderName();
        m22512a(EnumC3544O5.f29250V6, str2);
        IronLog.INTERNAL.error(str2);
        return null;
    }

    /* renamed from: a */
    private void m22520a(String str, AdapterBaseInterface adapterBaseInterface, NetworkSettings networkSettings) {
        if (!networkSettings.isCustomNetwork()) {
            m22540c(adapterBaseInterface);
            m22515a(adapterBaseInterface);
        }
        this.f36176i.m22173a(adapterBaseInterface, networkSettings);
        m22532b(adapterBaseInterface);
        this.f36177j.m18368a(new AdapterBaseWrapper(adapterBaseInterface, networkSettings));
        this.f36169b.put(str, new AdapterBaseWrapper(adapterBaseInterface, networkSettings));
    }

    /* renamed from: a */
    private AdapterBaseInterface m22503a(String str, String str2, NetworkSettings networkSettings) {
        String m22510a;
        if (networkSettings.isCustomNetwork() && TextUtils.isEmpty(networkSettings.getCustomNetworkPackage())) {
            IronLog.INTERNAL.error("missing package definition for " + str);
            return null;
        }
        if (networkSettings.isCustomNetwork()) {
            m22510a = networkSettings.getCustomNetworkPackage() + "." + str2;
        } else {
            m22510a = m22510a(str2);
        }
        try {
            BaseAdapter baseAdapter = (BaseAdapter) Class.forName(m22510a).newInstance();
            IronLog.INTERNAL.info(m22510a + " was allocated (adapter version: " + baseAdapter.getAdapterVersion() + ", sdk version: " + baseAdapter.getNetworkSDKVersion() + ")");
            m22520a(str, baseAdapter, networkSettings);
            return baseAdapter;
        } catch (Exception unused) {
            if (networkSettings.isCustomNetwork()) {
                String m35202m = AbstractC8323vk.m35202m("failed to load ", m22510a);
                IronLog.INTERNAL.error(m35202m);
                m22512a(EnumC3544O5.f29250V6, m35202m);
            }
            return null;
        }
    }

    /* renamed from: a */
    public BaseAdAdapter<?, ?> m22548a(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a, UUID uuid) {
        BaseAdAdapter<?, ?> m22504a = m22504a(networkSettings, enumC5137a);
        if (m22504a != null || networkSettings.isCustomNetwork()) {
            return m22504a;
        }
        AbstractAdapter m22546a = m22546a(networkSettings);
        if (m22546a != null) {
            return AbstractC5138a.m22449a(m22546a, networkSettings, enumC5137a, uuid);
        }
        String str = "error creating ad adapter " + networkSettings.getProviderName();
        m22512a(EnumC3544O5.f29250V6, str);
        IronLog.INTERNAL.error(str);
        return null;
    }

    /* renamed from: a */
    private BaseAdAdapter<?, ?> m22504a(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a) {
        boolean isCustomNetwork = networkSettings.isCustomNetwork();
        if (isCustomNetwork && TextUtils.isEmpty(networkSettings.getCustomNetworkPackage())) {
            m22541c(networkSettings);
            return null;
        }
        String m22509a = m22509a(networkSettings, enumC5137a, isCustomNetwork, m22508a(networkSettings, enumC5137a, isCustomNetwork));
        try {
            return m22505a(m22509a, networkSettings);
        } catch (Exception e) {
            if (isCustomNetwork) {
                m22518a(e, m22509a);
            }
            return null;
        }
    }

    /* renamed from: a */
    private String m22508a(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a, boolean z) {
        if (z) {
            return networkSettings.getCustomNetworkAdapterName(enumC5137a);
        }
        return networkSettings.getProviderTypeForReflection();
    }

    /* renamed from: a */
    private String m22509a(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a, boolean z, String str) {
        if (z) {
            return networkSettings.getCustomNetworkPackage() + "." + str;
        }
        return m22511a(str, enumC5137a);
    }

    /* renamed from: a */
    private BaseAdAdapter<?, ?> m22505a(String str, NetworkSettings networkSettings) throws Exception {
        return (BaseAdAdapter) Class.forName(str).getConstructor(NetworkSettings.class).newInstance(networkSettings);
    }

    /* renamed from: a */
    private void m22518a(Exception exc, String str) {
        String m35202m = AbstractC8323vk.m35202m("Failed to load adapter class: ", str);
        IronLog.INTERNAL.error(m35202m);
        EnumC3544O5 enumC3544O5 = EnumC3544O5.f29250V6;
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(m35202m, " - ");
        m4816w.append(exc.getMessage());
        m22512a(enumC3544O5, m4816w.toString());
    }

    /* renamed from: a */
    private void m22512a(EnumC3544O5 enumC3544O5, String str) {
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            if (!TextUtils.isEmpty(str)) {
                jsonObjectInit.put("reason", str);
            }
            C3745Z9.m20353i().mo17760a(new C3526N5(enumC3544O5, jsonObjectInit));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: a */
    private boolean m22525a(C5180t c5180t) {
        if (c5180t.allData().length() == 0) {
            m22512a(EnumC3544O5.f29266X6, "empty network data");
            m22534b("empty network data");
            return false;
        }
        if (!TextUtils.isEmpty(c5180t.m22982a())) {
            return true;
        }
        m22512a(EnumC3544O5.f29266X6, "empty network key");
        m22534b("empty network key");
        return false;
    }

    /* renamed from: a */
    private void m22523a(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject optJSONObject = jSONObject.optJSONObject(next);
            if (next.equalsIgnoreCase(IronSource.EnumC5137a.BANNER.toString())) {
                m22522a(EnumC12072mN0.f52440b, optJSONObject);
            } else if (next.equalsIgnoreCase(IronSource.EnumC5137a.INTERSTITIAL.toString())) {
                m22522a(EnumC12072mN0.f52441c, optJSONObject);
            } else if (next.equalsIgnoreCase(IronSource.EnumC5137a.REWARDED_VIDEO.toString())) {
                m22522a(EnumC12072mN0.f52442d, optJSONObject);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m22522a(EnumC12072mN0 enumC12072mN0, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            try {
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(jSONObject.toString());
                if (!this.f36168a.isEmpty()) {
                    for (AbstractAdapter abstractAdapter : this.f36168a.values()) {
                        if (StringUtils.toLowerCase(abstractAdapter.getProviderName()).equals(f36165m) && (abstractAdapter instanceof SetAPSInterface)) {
                            ((SetAPSInterface) abstractAdapter).setAPSData(enumC12072mN0, jsonObjectInit);
                            return;
                        }
                    }
                }
                for (AdapterBaseWrapper adapterBaseWrapper : this.f36169b.values()) {
                    if (StringUtils.toLowerCase(adapterBaseWrapper.getSettings().getProviderTypeForReflection()).equals(f36165m)) {
                        AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper.getAdapterBaseInterface();
                        if (adapterBaseInterface != null) {
                            ((AdapterAPSDataInterface) adapterBaseInterface).setAPSData(enumC12072mN0, jsonObjectInit);
                            return;
                        }
                        return;
                    }
                }
                synchronized (f36167o) {
                    this.f36174g.put(C3751Zf.m20372b(enumC12072mN0), jsonObjectInit);
                }
                return;
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                String str = "error while setting APSData: " + e.getLocalizedMessage();
                m22512a(EnumC3544O5.f29266X6, str);
                m22534b(str);
                return;
            }
        }
        m22512a(EnumC3544O5.f29266X6, "APSData is empty");
        m22534b("APSData is empty");
    }

    /* renamed from: a */
    public ConcurrentHashMap<String, AbstractAdapter> m22549a() {
        return this.f36168a;
    }

    /* renamed from: a */
    public static boolean m22527a(String str, AdapterBaseWrapper adapterBaseWrapper) {
        return (adapterBaseWrapper == null || adapterBaseWrapper.getSettings().getProviderNetworkKey() == null || !adapterBaseWrapper.getSettings().getProviderNetworkKey().equalsIgnoreCase(str)) ? false : true;
    }

    /* renamed from: a */
    public static boolean m22526a(String str, AbstractAdapter abstractAdapter) {
        return (abstractAdapter == null || abstractAdapter.getProviderNetworkKey() == null || !abstractAdapter.getProviderNetworkKey().equalsIgnoreCase(str)) ? false : true;
    }
}
