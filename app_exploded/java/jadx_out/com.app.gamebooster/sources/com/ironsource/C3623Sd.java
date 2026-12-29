package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.EnumC12072mN0;
import p000.LV1;
import p000.Ti2;
import p000.UN1;
import p000.Uv2;

/* renamed from: com.ironsource.Sd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3623Sd implements InterfaceC3641Td {

    /* renamed from: a */
    private final EnumC12072mN0 f29834a;

    /* renamed from: b */
    private final InterfaceC3605Rd f29835b;

    /* renamed from: c */
    private final InterfaceC3564P7 f29836c;

    /* renamed from: d */
    private a f29837d;

    /* renamed from: e */
    private List<InterfaceC3570Pd> f29838e;

    /* renamed from: f */
    private final int f29839f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.ironsource.Sd$a */
    public static final class a {

        /* renamed from: a */
        public static final a f29840a = new a("None", 0);

        /* renamed from: b */
        public static final a f29841b = new a("Idle", 1);

        /* renamed from: c */
        public static final a f29842c = new a("Loading", 2);

        /* renamed from: d */
        private static final /* synthetic */ a[] f29843d;

        /* renamed from: e */
        private static final /* synthetic */ EnumEntries f29844e;

        static {
            a[] m19631a = m19631a();
            f29843d = m19631a;
            f29844e = LV1.m4405s(m19631a);
        }

        private a(String str, int i) {
        }

        /* renamed from: a */
        private static final /* synthetic */ a[] m19631a() {
            return new a[]{f29840a, f29841b, f29842c};
        }

        /* renamed from: b */
        public static EnumEntries m19632b() {
            return f29844e;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f29843d.clone();
        }
    }

    /* renamed from: com.ironsource.Sd$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f29845a;

        static {
            int[] iArr = new int[EnumC12072mN0.values().length];
            try {
                EnumC12072mN0 enumC12072mN0 = EnumC12072mN0.f52440b;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EnumC12072mN0 enumC12072mN02 = EnumC12072mN0.f52440b;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f29845a = iArr;
        }
    }

    public C3623Sd(EnumC12072mN0 enumC12072mN0, InterfaceC3605Rd interfaceC3605Rd, InterfaceC3564P7 interfaceC3564P7) {
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(interfaceC3605Rd, "adUnitsFactory");
        AbstractC10379bz0.m10865q(interfaceC3564P7, "epService");
        this.f29834a = enumC12072mN0;
        this.f29835b = interfaceC3605Rd;
        this.f29836c = interfaceC3564P7;
        this.f29837d = a.f29840a;
        this.f29838e = new ArrayList();
        this.f29839f = m19622b();
    }

    /* renamed from: c */
    private final int m19625c() {
        int i = b.f29845a[this.f29834a.ordinal()];
        if (i == 1) {
            return this.f29836c.mo18077S();
        }
        if (i != 2) {
            return 0;
        }
        return this.f29836c.mo18067I();
    }

    /* renamed from: d */
    private final void m19626d() {
        InterfaceC3570Pd m19627e = m19627e();
        if (m19627e == null) {
            this.f29837d = a.f29841b;
        } else {
            this.f29837d = a.f29842c;
            m19627e.mo19257a(new UN1(1, m19627e, this));
        }
    }

    /* renamed from: e */
    private final InterfaceC3570Pd m19627e() {
        Object obj;
        if (!m19621a()) {
            IronLog.INTERNAL.verbose(this.f29834a + " - reached capacity");
            return null;
        }
        Iterator<T> it = this.f29838e.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((InterfaceC3570Pd) obj).mo19259a()) {
                break;
            }
        }
        InterfaceC3570Pd interfaceC3570Pd = (InterfaceC3570Pd) obj;
        if (interfaceC3570Pd != null) {
            return interfaceC3570Pd;
        }
        IronLog.INTERNAL.verbose(this.f29834a + " - preload done");
        return null;
    }

    @Override // com.ironsource.InterfaceC3641Td
    /* renamed from: a */
    public void mo19629a(C5133mb c5133mb) {
        AbstractC10379bz0.m10865q(c5133mb, "config");
        if (!this.f29836c.mo18061C()) {
            IronLog.INTERNAL.warning(this.f29834a + " - preload is disabled");
            return;
        }
        if (this.f29837d != a.f29840a) {
            IronLog.INTERNAL.warning(this.f29834a + " - initializing service again");
            return;
        }
        int m19625c = m19625c();
        if (m19625c >= 1) {
            IronLog.INTERNAL.verbose(String.valueOf(this.f29834a));
            this.f29837d = a.f29841b;
            this.f29838e = AbstractC8207tz.m34826v1(this.f29835b.mo19411a(c5133mb.m22429c(this.f29834a), m19625c, c5133mb));
            m19626d();
            return;
        }
        IronLog.INTERNAL.warning(this.f29834a + " - invalid maxParallelLoad: " + m19625c);
    }

    /* renamed from: b */
    private final int m19622b() {
        int i = b.f29845a[this.f29834a.ordinal()];
        if (i == 1) {
            return this.f29836c.mo18088j();
        }
        if (i != 2) {
            return 0;
        }
        return this.f29836c.mo18064F();
    }

    /* renamed from: b */
    private final InterfaceC3570Pd m19624b(String str) {
        Object obj;
        Iterator<T> it = this.f29838e.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC10379bz0.m10859k(((InterfaceC3570Pd) obj).mo19260b(), str)) {
                break;
            }
        }
        return (InterfaceC3570Pd) obj;
    }

    public /* synthetic */ C3623Sd(EnumC12072mN0 enumC12072mN0, InterfaceC3605Rd interfaceC3605Rd, InterfaceC3564P7 interfaceC3564P7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC12072mN0, (i & 2) != 0 ? new C3588Qd(enumC12072mN0) : interfaceC3605Rd, (i & 4) != 0 ? C4957dc.f34873x.m21537d().mo20259h() : interfaceC3564P7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final Ti2 m19620a(InterfaceC3570Pd interfaceC3570Pd, C3623Sd c3623Sd, boolean z) {
        if (!z) {
            IronLog.INTERNAL.verbose("adunit \"" + interfaceC3570Pd.mo19260b() + "\" failed to load, removing");
            c3623Sd.f29838e.remove(interfaceC3570Pd);
        }
        c3623Sd.m19626d();
        return Ti2.f14964a;
    }

    /* renamed from: a */
    private final boolean m19621a() {
        int i;
        List<InterfaceC3570Pd> list = this.f29838e;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (!((InterfaceC3570Pd) it.next()).mo19259a() && (i = i + 1) < 0) {
                    Uv2.m7521o0();
                    throw null;
                }
            }
        }
        return i < this.f29839f;
    }

    @Override // com.ironsource.InterfaceC3641Td
    /* renamed from: a */
    public C5419x6 mo19628a(String str) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        IronLog.INTERNAL.verbose(this.f29834a + " - adunit: \"" + str + "\"");
        InterfaceC3570Pd m19624b = m19624b(str);
        if (m19624b != null) {
            return m19624b.mo19261c();
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3641Td
    /* renamed from: a */
    public void mo19630a(String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(this.f29834a + " - adunit: \"" + str + "\", didUseInstance: " + z);
        InterfaceC3570Pd m19624b = m19624b(str);
        if (m19624b == null) {
            ironLog.warning("adunit is null at \"" + str + "\"");
            return;
        }
        m19624b.mo19258a(z);
        if (z && this.f29837d == a.f29841b) {
            m19626d();
        }
    }
}
