package com.ironsource;

import com.ironsource.C4902ae;
import com.ironsource.C5084k3;
import com.ironsource.C5111lb;
import com.ironsource.C5336t;
import com.ironsource.InterfaceC3473K6;
import com.ironsource.mediationsdk.adquality.C5139a;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import p000.AbstractC10379bz0;
import p000.AbstractC6490eM;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.C12994s00;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.mb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5133mb extends C3427He {

    /* renamed from: com.ironsource.mb$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36110a;

        static {
            int[] iArr = new int[EnumC12072mN0.values().length];
            try {
                EnumC12072mN0 enumC12072mN0 = EnumC12072mN0.f52440b;
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EnumC12072mN0 enumC12072mN02 = EnumC12072mN0.f52440b;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EnumC12072mN0 enumC12072mN03 = EnumC12072mN0.f52440b;
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                EnumC12072mN0 enumC12072mN04 = EnumC12072mN0.f52440b;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f36110a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5133mb(C3427He c3427He) {
        super(c3427He);
        AbstractC10379bz0.m10865q(c3427He, "sdkConfig");
    }

    /* renamed from: a */
    public final boolean m22423a(String str, EnumC12072mN0 enumC12072mN0) {
        Map<String, C4902ae.b> m21115a;
        AbstractC10379bz0.m10865q(str, "adUnitId");
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        C4902ae.a aVar = m18542g().m19503d().m21112a().get(enumC12072mN0);
        return (aVar == null || (m21115a = aVar.m21115a()) == null || !m21115a.containsKey(str)) ? false : true;
    }

    @InterfaceC3460Jb
    /* renamed from: b */
    public final InterfaceC3473K6.a m22426b(EnumC12072mN0 enumC12072mN0, String str) {
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(str, "adUnitId");
        return new InterfaceC3473K6.a(m22419a(enumC12072mN0, str));
    }

    /* renamed from: c */
    public final C3336Cd m22427c(EnumC12072mN0 enumC12072mN0, String str) {
        C3336Cd m24844a;
        C4917ba m20175a;
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        int i = a.f36110a[enumC12072mN0.ordinal()];
        if (i == 1) {
            C5445ye m21366f = m18539d().m22334c().m21366f();
            if (m21366f == null || (m24844a = m21366f.m24844a(str)) == null) {
                return null;
            }
            return new C3336Cd(m24844a.m18019b(), m24844a.m18020c(), m24844a.m18021d(), m24844a.m17930f(), m24844a.m17929e(), m24844a.m18017a());
        }
        if (i == 2) {
            C3709X9 m21364d = m18539d().m22334c().m21364d();
            if (m21364d == null || (m20175a = m21364d.m20175a(str)) == null) {
                return null;
            }
            return new C3336Cd(m20175a);
        }
        if (i == 3) {
            C5103l3 m21363c = m18539d().m22334c().m21363c();
            if (m21363c == null) {
                throw new IllegalStateException("Error getting " + enumC12072mN0 + " configurations");
            }
            C5378v3 m22225a = m21363c.m22225a(str);
            if (m22225a == null) {
                m22225a = m21363c.m22234i();
                AbstractC10379bz0.m10864p(m22225a, "getDefaultBannerPlacement(...)");
            }
            return new C3336Cd(m22225a);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        C5112lc m21365e = m18539d().m22334c().m21365e();
        if (m21365e != null && str != null) {
            C5406wc m22272a = m21365e.m22272a(str);
            if (m22272a == null) {
                m22272a = m21365e.m22287e();
            }
            if (m22272a != null) {
                return new C3336Cd(m22272a);
            }
        }
        throw new IllegalStateException("Error getting " + enumC12072mN0 + " configurations");
    }

    /* renamed from: d */
    public final List<C3640Tc> m22430d(EnumC12072mN0 enumC12072mN0) {
        Map<String, C4902ae.b> m21115a;
        Set<String> keySet;
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        C4902ae.a aVar = m18542g().m19503d().m21112a().get(enumC12072mN0);
        if (aVar == null || (m21115a = aVar.m21115a()) == null || (keySet = m21115a.keySet()) == null) {
            return C12994s00.f56619a;
        }
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(keySet, 10));
        Iterator<T> it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(m22431d(enumC12072mN0, (String) it.next()));
        }
        return AbstractC8207tz.m34791M0(AbstractC8272uz.m35022u0(arrayList));
    }

    /* renamed from: h */
    public final String m22432h() {
        return m18542g().m19500a().m21565b().m19427c().m20227a();
    }

    /* renamed from: i */
    public final Set<String> m22433i() {
        JSONArray m21273e = m18542g().m19500a().m21565b().m19428d().m21273e();
        if (m21273e == null) {
            return null;
        }
        List<String> m17845b = C3315Ba.m17845b(m21273e);
        AbstractC10379bz0.m10864p(m17845b, "jsonArrayToStringList(...)");
        return AbstractC8207tz.m34829y1(m17845b);
    }

    /* renamed from: j */
    public final List<LevelPlayAdSize> m22434j() {
        List<String> m22153a = m18542g().m19500a().m21566c().m22152b().m22153a();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m22153a, 10));
        Iterator<T> it = m22153a.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC6490eM.m29092v((String) it.next()));
        }
        return arrayList;
    }

    /* renamed from: k */
    public final float m22435k() {
        return m18542g().m19500a().m21566c().m22152b().m22154b();
    }

    /* renamed from: l */
    public final boolean m22436l() {
        C5139a m21361a = m18539d().m22334c().m21361a();
        return m21361a != null && m21361a.m22469c();
    }

    /* renamed from: m */
    public final boolean m22437m() {
        return m18542g().m19500a().m21565b().m19429e();
    }

    /* renamed from: b */
    public final C3390Fd m22425b(C3478Kb c3478Kb) {
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        return new C3390Fd(c3478Kb, m18542g().m19500a().m21564a());
    }

    /* renamed from: b */
    public final long m22424b(EnumC12072mN0 enumC12072mN0) {
        C5336t.b m24201b;
        Long m24206d;
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        C5336t c5336t = m18542g().m19500a().m21564a().get(enumC12072mN0);
        long longValue = (c5336t == null || (m24201b = c5336t.m24201b()) == null || (m24206d = m24201b.m24206d()) == null) ? 60L : m24206d.longValue();
        return longValue > 0 ? TimeUnit.MINUTES.toMillis(longValue) : longValue;
    }

    /* renamed from: a */
    public final C5111lb.a m22421a(String str) {
        long m22156d;
        AbstractC10379bz0.m10865q(str, "adUnitId");
        C5084k3 m21566c = m18542g().m19500a().m21566c();
        C5084k3.a aVar = m21566c.m22151a().get(str);
        int m22155c = aVar != null ? aVar.m22155c() : m21566c.m22152b().m22155c();
        boolean m22157e = aVar != null ? aVar.m22157e() : m21566c.m22152b().m22157e();
        if (aVar != null) {
            m22156d = aVar.m22156d();
        } else {
            m22156d = m21566c.m22152b().m22156d();
        }
        return new C5111lb.a(m22157e, m22155c, m22156d);
    }

    /* renamed from: a */
    public final List<String> m22422a(EnumC12072mN0 enumC12072mN0) {
        Map<String, C4902ae.b> m21115a;
        Set<String> keySet;
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        C4902ae.a aVar = m18542g().m19503d().m21112a().get(enumC12072mN0);
        return (aVar == null || (m21115a = aVar.m21115a()) == null || (keySet = m21115a.keySet()) == null) ? C12994s00.f56619a : AbstractC8207tz.m34825u1(keySet);
    }

    /* renamed from: d */
    public final List<C3640Tc> m22431d(EnumC12072mN0 enumC12072mN0, String str) {
        Map<String, C4902ae.b> m21115a;
        C4902ae.b bVar;
        List<String> m21117a;
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(str, "adUnitId");
        C4902ae.a aVar = m18542g().m19503d().m21112a().get(enumC12072mN0);
        if (aVar != null && (m21115a = aVar.m21115a()) != null && (bVar = m21115a.get(str)) != null && (m21117a = bVar.m21117a()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = m21117a.iterator();
            while (it.hasNext()) {
                C3640Tc c3640Tc = m18542g().m19504e().m21329a().get((String) it.next());
                if (c3640Tc != null) {
                    arrayList.add(c3640Tc);
                }
            }
            return arrayList;
        }
        return C12994s00.f56619a;
    }

    /* renamed from: a */
    public final C3341D0 m22420a(C3478Kb c3478Kb) {
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        return new C3341D0(c3478Kb, m18542g().m19500a().m21564a());
    }

    /* renamed from: a */
    private final InterfaceC3473K6.c m22419a(EnumC12072mN0 enumC12072mN0, String str) {
        C5336t.b m24201b;
        C3713Xd m24209g;
        Map<String, C5336t.b> m24200a;
        C5336t.b bVar;
        C3713Xd m24209g2;
        boolean z = enumC12072mN0 == EnumC12072mN0.f52442d;
        C5336t c5336t = m18542g().m19500a().m21564a().get(enumC12072mN0);
        InterfaceC3473K6.c cVar = null;
        InterfaceC3473K6.c m20190a = (c5336t == null || (m24200a = c5336t.m24200a()) == null || (bVar = m24200a.get(str)) == null || (m24209g2 = bVar.m24209g()) == null) ? null : m24209g2.m20190a();
        if (c5336t != null && (m24201b = c5336t.m24201b()) != null && (m24209g = m24201b.m24209g()) != null) {
            cVar = m24209g.m20190a();
        }
        if (m20190a == null) {
            m20190a = cVar;
        }
        if (m20190a != null) {
            return m20190a;
        }
        if (z) {
            return InterfaceC3473K6.c.f28832c;
        }
        return InterfaceC3473K6.c.f28831b;
    }

    /* renamed from: c */
    public final C5136me m22428c(C3478Kb c3478Kb) {
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        C5336t c5336t = m18542g().m19500a().m21564a().get(EnumC12072mN0.f52442d);
        return new C5136me(c3478Kb, c5336t != null ? c5336t.m24200a() : null, c5336t != null ? c5336t.m24202c() : null);
    }

    /* renamed from: c */
    public final List<C4902ae.c> m22429c(EnumC12072mN0 enumC12072mN0) {
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        return m18542g().m19503d().m21111a(enumC12072mN0);
    }
}
