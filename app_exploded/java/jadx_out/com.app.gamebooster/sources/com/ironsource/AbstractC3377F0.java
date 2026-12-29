package com.ironsource;

import androidx.media3.common.C1848C;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8272uz;
import p000.C12994s00;

/* renamed from: com.ironsource.F0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC3377F0 {

    /* renamed from: s */
    public static final a f28352s = new a(null);

    /* renamed from: t */
    public static final int f28353t = -1;

    /* renamed from: a */
    private final C5005g0 f28354a;

    /* renamed from: b */
    private final boolean f28355b;

    /* renamed from: c */
    private final String f28356c;

    /* renamed from: d */
    private final List<NetworkSettings> f28357d;

    /* renamed from: e */
    private final C3387Fa f28358e;

    /* renamed from: f */
    private final C3451J2 f28359f;

    /* renamed from: g */
    private int f28360g;

    /* renamed from: h */
    private final int f28361h;

    /* renamed from: i */
    private boolean f28362i;

    /* renamed from: j */
    private final int f28363j;

    /* renamed from: k */
    private final int f28364k;

    /* renamed from: l */
    private final C3646U0 f28365l;

    /* renamed from: m */
    private final long f28366m;

    /* renamed from: n */
    private final boolean f28367n;

    /* renamed from: o */
    private final boolean f28368o;

    /* renamed from: p */
    private final boolean f28369p;

    /* renamed from: q */
    private boolean f28370q;

    /* renamed from: r */
    private C3603Rb f28371r;

    /* renamed from: com.ironsource.F0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final <AdFormatConfig, AdUnitData> AdUnitData m18275a(C5005g0 c5005g0, C5133mb c5133mb, Function1 function1, Function2 function2) {
            List<C3640Tc> list;
            C5115lf m18539d;
            AbstractC10379bz0.m10865q(c5005g0, "adProperties");
            AbstractC10379bz0.m10865q(function1, "getAdFormatConfig");
            AbstractC10379bz0.m10865q(function2, "createAdUnitData");
            Object invoke = function1.invoke((c5133mb == null || (m18539d = c5133mb.m18539d()) == null) ? null : m18539d.m22334c());
            if (invoke == null) {
                throw new IllegalStateException("Error getting " + c5005g0.m21756a() + " configurations");
            }
            if (c5133mb == null || (list = c5133mb.m22431d(c5005g0.m21761e(), c5005g0.m21759c())) == null) {
                list = C12994s00.f56619a;
            }
            String m23066f = IronSourceUtils.m23066f();
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C3640Tc) it.next()).m19800f());
            }
            C3387Fa m18352b = C3387Fa.m18352b();
            AbstractC10379bz0.m10864p(m18352b, "getInstance(...)");
            return (AdUnitData) function2.invoke(new C3359E0(m23066f, arrayList, m18352b), invoke);
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC3377F0(C5005g0 c5005g0, boolean z, String str, List<? extends NetworkSettings> list, C3387Fa c3387Fa, C3451J2 c3451j2, int i, int i2, boolean z2, int i3, int i4, C3646U0 c3646u0, long j, boolean z3, boolean z4, boolean z5, boolean z6) {
        AbstractC10379bz0.m10865q(c5005g0, "adProperties");
        AbstractC10379bz0.m10865q(list, "providerList");
        AbstractC10379bz0.m10865q(c3387Fa, "publisherDataHolder");
        AbstractC10379bz0.m10865q(c3451j2, "auctionSettings");
        AbstractC10379bz0.m10865q(c3646u0, "loadingData");
        this.f28354a = c5005g0;
        this.f28355b = z;
        this.f28356c = str;
        this.f28357d = list;
        this.f28358e = c3387Fa;
        this.f28359f = c3451j2;
        this.f28360g = i;
        this.f28361h = i2;
        this.f28362i = z2;
        this.f28363j = i3;
        this.f28364k = i4;
        this.f28365l = c3646u0;
        this.f28366m = j;
        this.f28367n = z3;
        this.f28368o = z4;
        this.f28369p = z5;
        this.f28370q = z6;
    }

    /* renamed from: a */
    public final void m18252a(int i) {
        this.f28360g = i;
    }

    /* renamed from: b */
    public C5005g0 mo17624b() {
        return this.f28354a;
    }

    /* renamed from: b */
    public abstract JSONObject mo17625b(NetworkSettings networkSettings);

    /* renamed from: c */
    public abstract String mo17626c();

    /* renamed from: d */
    public final boolean m18256d() {
        return this.f28362i;
    }

    /* renamed from: e */
    public final C3451J2 m18257e() {
        return this.f28359f;
    }

    /* renamed from: f */
    public final long m18258f() {
        return this.f28366m;
    }

    /* renamed from: g */
    public final int m18259g() {
        return this.f28363j;
    }

    /* renamed from: h */
    public final int m18260h() {
        return this.f28361h;
    }

    /* renamed from: i */
    public final C3603Rb m18261i() {
        return this.f28371r;
    }

    /* renamed from: j */
    public final C3646U0 m18262j() {
        return this.f28365l;
    }

    /* renamed from: k */
    public abstract String mo17627k();

    /* renamed from: l */
    public final int m18263l() {
        return this.f28360g;
    }

    /* renamed from: m */
    public final String m18264m() {
        String m18020c;
        C3336Cd m21762f = mo17624b().m21762f();
        return (m21762f == null || (m18020c = m21762f.m18020c()) == null) ? "" : m18020c;
    }

    /* renamed from: n */
    public final List<NetworkSettings> m18265n() {
        return this.f28357d;
    }

    /* renamed from: o */
    public final boolean m18266o() {
        return this.f28367n;
    }

    /* renamed from: p */
    public final C3387Fa m18267p() {
        return this.f28358e;
    }

    /* renamed from: q */
    public final boolean m18268q() {
        return this.f28369p;
    }

    /* renamed from: r */
    public final boolean m18269r() {
        return this.f28370q;
    }

    /* renamed from: s */
    public final String m18270s() {
        return this.f28356c;
    }

    /* renamed from: t */
    public final boolean m18271t() {
        return this.f28368o;
    }

    /* renamed from: u */
    public final boolean m18272u() {
        return this.f28359f.m18673g() > 0;
    }

    /* renamed from: v */
    public boolean mo18273v() {
        return this.f28355b;
    }

    /* renamed from: w */
    public final String m18274w() {
        String format = String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", C5142d.f36206x, Integer.valueOf(this.f28360g), C5142d.f36207y, Boolean.valueOf(this.f28362i), C5142d.f36208z, Boolean.valueOf(this.f28370q));
        C3603Rb c3603Rb = this.f28371r;
        if (c3603Rb != null) {
            format = ((Object) format) + ", loadGrace: " + c3603Rb.m19496b();
        }
        AbstractC10379bz0.m10864p(format, "element");
        return format;
    }

    /* renamed from: a */
    public final void m18254a(boolean z) {
        this.f28362i = z;
    }

    /* renamed from: b */
    public final void m18255b(boolean z) {
        this.f28370q = z;
    }

    /* renamed from: a */
    public final int m18249a() {
        return this.f28364k;
    }

    /* renamed from: a */
    public final void m18253a(C3603Rb c3603Rb) {
        this.f28371r = c3603Rb;
    }

    /* renamed from: a */
    public final NetworkSettings m18251a(String str) {
        Object obj;
        AbstractC10379bz0.m10865q(str, "instanceName");
        Iterator<T> it = this.f28357d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((NetworkSettings) obj).getProviderInstanceName().equals(str)) {
                break;
            }
        }
        return (NetworkSettings) obj;
    }

    /* renamed from: a */
    public AdData mo18250a(NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        AdData createAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(mo17625b(networkSettings), mo17624b().m21756a(), this.f28356c);
        AbstractC10379bz0.m10864p(createAdDataForNetworkAdapter, "createAdDataForNetworkAdapter(...)");
        return createAdDataForNetworkAdapter;
    }

    public /* synthetic */ AbstractC3377F0(C5005g0 c5005g0, boolean z, String str, List list, C3387Fa c3387Fa, C3451J2 c3451j2, int i, int i2, boolean z2, int i3, int i4, C3646U0 c3646u0, long j, boolean z3, boolean z4, boolean z5, boolean z6, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(c5005g0, z, str, list, c3387Fa, c3451j2, i, i2, z2, i3, i4, c3646u0, j, z3, z4, z5, (i5 & C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? false : z6);
    }
}
