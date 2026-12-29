package com.ironsource;

import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.V */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3663V {

    /* renamed from: q */
    public static final a f29997q = new a(null);

    /* renamed from: r */
    public static final int f29998r = -1;

    /* renamed from: a */
    private final IronSource.EnumC5137a f29999a;

    /* renamed from: b */
    private final String f30000b;

    /* renamed from: c */
    private final List<NetworkSettings> f30001c;

    /* renamed from: d */
    private final C3451J2 f30002d;

    /* renamed from: e */
    private int f30003e;

    /* renamed from: f */
    private final int f30004f;

    /* renamed from: g */
    private boolean f30005g;

    /* renamed from: h */
    private final int f30006h;

    /* renamed from: i */
    private final int f30007i;

    /* renamed from: j */
    private final C3646U0 f30008j;

    /* renamed from: k */
    private final C3575Q0 f30009k;

    /* renamed from: l */
    private final long f30010l;

    /* renamed from: m */
    private final boolean f30011m;

    /* renamed from: n */
    private final boolean f30012n;

    /* renamed from: o */
    private final boolean f30013o;

    /* renamed from: p */
    private boolean f30014p;

    /* renamed from: com.ironsource.V$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3663V(IronSource.EnumC5137a enumC5137a, String str, List<? extends NetworkSettings> list, C3451J2 c3451j2, int i, int i2, boolean z, int i3, int i4, C3646U0 c3646u0, C3575Q0 c3575q0, long j, boolean z2, boolean z3, boolean z4, boolean z5) {
        AbstractC10379bz0.m10865q(enumC5137a, "adUnit");
        AbstractC10379bz0.m10865q(c3451j2, "auctionSettings");
        AbstractC10379bz0.m10865q(c3646u0, "loadingData");
        AbstractC10379bz0.m10865q(c3575q0, "interactionData");
        this.f29999a = enumC5137a;
        this.f30000b = str;
        this.f30001c = list;
        this.f30002d = c3451j2;
        this.f30003e = i;
        this.f30004f = i2;
        this.f30005g = z;
        this.f30006h = i3;
        this.f30007i = i4;
        this.f30008j = c3646u0;
        this.f30009k = c3575q0;
        this.f30010l = j;
        this.f30011m = z2;
        this.f30012n = z3;
        this.f30013o = z4;
        this.f30014p = z5;
    }

    /* renamed from: a */
    public final void m19876a(int i) {
        this.f30003e = i;
    }

    /* renamed from: b */
    public final IronSource.EnumC5137a m19878b() {
        return this.f29999a;
    }

    /* renamed from: c */
    public final boolean m19880c() {
        return this.f30005g;
    }

    /* renamed from: d */
    public final C3451J2 m19881d() {
        return this.f30002d;
    }

    /* renamed from: e */
    public final long m19882e() {
        return this.f30010l;
    }

    /* renamed from: f */
    public final int m19883f() {
        return this.f30006h;
    }

    /* renamed from: g */
    public final C3575Q0 m19884g() {
        return this.f30009k;
    }

    /* renamed from: h */
    public final C3646U0 m19885h() {
        return this.f30008j;
    }

    /* renamed from: i */
    public final int m19886i() {
        return this.f30003e;
    }

    /* renamed from: j */
    public List<NetworkSettings> mo19887j() {
        return this.f30001c;
    }

    /* renamed from: k */
    public final boolean m19888k() {
        return this.f30011m;
    }

    /* renamed from: l */
    public final boolean m19889l() {
        return this.f30013o;
    }

    /* renamed from: m */
    public final boolean m19890m() {
        return this.f30014p;
    }

    /* renamed from: n */
    public final int m19891n() {
        return this.f30004f;
    }

    /* renamed from: o */
    public String mo19892o() {
        return this.f30000b;
    }

    /* renamed from: p */
    public final boolean m19893p() {
        return this.f30012n;
    }

    /* renamed from: q */
    public final boolean m19894q() {
        return this.f30002d.m18673g() > 0;
    }

    /* renamed from: r */
    public final String m19895r() {
        return String.format(Locale.getDefault(), "%s: %d, %s: %b, %s: %b", C5142d.f36206x, Integer.valueOf(this.f30003e), C5142d.f36207y, Boolean.valueOf(this.f30005g), C5142d.f36208z, Boolean.valueOf(this.f30014p));
    }

    /* renamed from: a */
    public final void m19877a(boolean z) {
        this.f30005g = z;
    }

    /* renamed from: b */
    public final void m19879b(boolean z) {
        this.f30014p = z;
    }

    /* renamed from: a */
    public final int m19874a() {
        return this.f30007i;
    }

    /* renamed from: a */
    public final NetworkSettings m19875a(String str) {
        AbstractC10379bz0.m10865q(str, "instanceName");
        List<NetworkSettings> mo19887j = mo19887j();
        Object obj = null;
        if (mo19887j == null) {
            return null;
        }
        Iterator<T> it = mo19887j.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((NetworkSettings) next).getProviderInstanceName().equals(str)) {
                obj = next;
                break;
            }
        }
        return (NetworkSettings) obj;
    }

    public /* synthetic */ C3663V(IronSource.EnumC5137a enumC5137a, String str, List list, C3451J2 c3451j2, int i, int i2, boolean z, int i3, int i4, C3646U0 c3646u0, C3575Q0 c3575q0, long j, boolean z2, boolean z3, boolean z4, boolean z5, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC5137a, str, list, c3451j2, i, i2, z, i3, i4, c3646u0, c3575q0, j, z2, z3, z4, (i5 & 32768) != 0 ? false : z5);
    }
}
