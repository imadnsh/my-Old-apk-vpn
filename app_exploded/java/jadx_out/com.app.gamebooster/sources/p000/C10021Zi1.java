package p000;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.media3.common.C1848C;
import com.ironsource.C5266r2;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Zi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C10021Zi1 implements InterfaceC12663py1, InterfaceC10914fE1, InterfaceC13170t41, W01, InterfaceC12465om2 {

    /* renamed from: a */
    public final /* synthetic */ int f19531a;

    public /* synthetic */ C10021Zi1(int i) {
        this.f19531a = i;
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C12999s12(c1320Ts.m7115Q(Uri.class, ParcelFileDescriptor.class), 0);
    }

    /* renamed from: c */
    public void m9036c(InterfaceC1368Ud interfaceC1368Ud, InterfaceC1368Ud interfaceC1368Ud2) {
        HashSet hashSet = new HashSet();
        Iterator it = interfaceC1368Ud.iterator();
        while (it.hasNext()) {
            hashSet.add(((InterfaceC0569Id) it.next()).mo3619b());
        }
        Iterator it2 = interfaceC1368Ud2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(((InterfaceC0569Id) it2.next()).mo3619b());
        }
    }

    /* renamed from: d */
    public KU1 m9037d(RQ1 rq1, C10651dg2 c10651dg2, boolean z, int i, boolean z2) {
        C10651dg2 m30025c;
        Rl2 rl2 = Rl2.f13333c;
        InterfaceC10161ag2 interfaceC10161ag2 = (InterfaceC10161ag2) rq1.f13110b;
        Ig2 m9038e = m9038e(new IZ1(((C7609lS) interfaceC10161ag2).m32216J0(), rl2), rq1, null, i);
        AbstractC13206tI0 mo3231b = m9038e.mo3231b();
        AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
        KU1 m33645k = AbstractC12776qh2.m33645k(mo3231b);
        if (AbstractC12602pe0.m33328C(m33645k)) {
            return m33645k;
        }
        m9038e.mo3230a();
        m9036c(m33645k.getAnnotations(), AbstractC1630Yd.m8644a(c10651dg2));
        if (!AbstractC12602pe0.m33328C(m33645k)) {
            if (AbstractC12602pe0.m33328C(m33645k)) {
                m30025c = m33645k.mo361o0();
            } else {
                C10651dg2 mo361o0 = m33645k.mo361o0();
                C11250hJ1 c11250hJ1 = C10651dg2.f43522b;
                AbstractC10379bz0.m10865q(mo361o0, C5266r2.f37146d);
                if (c10651dg2.isEmpty() && mo361o0.isEmpty()) {
                    m30025c = c10651dg2;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Collection values = ((ConcurrentHashMap) c11250hJ1.f46215a).values();
                    AbstractC10379bz0.m10864p(values, "<get-values>(...)");
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        C1565Xd c1565Xd = (C1565Xd) c10651dg2.f44338a.get(intValue);
                        C1565Xd c1565Xd2 = (C1565Xd) mo361o0.f44338a.get(intValue);
                        if (c1565Xd != null) {
                            if (c1565Xd2 != null) {
                                c1565Xd = new C1565Xd(AbstractC0492HP.m3134r(c1565Xd.f17798a, c1565Xd2.f17798a));
                            }
                            c1565Xd2 = c1565Xd;
                        } else if (c1565Xd2 == null) {
                            c1565Xd2 = null;
                        } else if (c1565Xd != null) {
                            c1565Xd2 = new C1565Xd(AbstractC0492HP.m3134r(c1565Xd2.f17798a, c1565Xd.f17798a));
                        }
                        AbstractC10369bv2.m10786h(arrayList, c1565Xd2);
                    }
                    m30025c = C11250hJ1.m30025c(arrayList);
                }
            }
            m33645k = AbstractC12776qh2.m33646k0(m33645k, null, m30025c, 1);
        }
        KU1 m7396i = Ug2.m7396i(m33645k, z);
        if (!z2) {
            return m7396i;
        }
        C7444j2 c7444j2 = ((C7609lS) interfaceC10161ag2).f51569i;
        AbstractC10379bz0.m10864p(c7444j2, "getTypeConstructor(...)");
        return U51.m7241N(m7396i, AbstractC11621je0.m31657R(ZY0.f19402b, c10651dg2, c7444j2, (List) rq1.f13111c, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public Ig2 m9038e(Ig2 ig2, RQ1 rq1, Eg2 eg2, int i) {
        Rl2 rl2;
        Rl2 rl22;
        Rl2 rl23;
        InterfaceC7602lM interfaceC7602lM = (InterfaceC10161ag2) rq1.f13110b;
        if (i > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + ((AbstractC7670mM) interfaceC7602lM).getName());
        }
        if (ig2.mo3232c()) {
            AbstractC10379bz0.m10862n(eg2);
            return Ug2.m7397j(eg2);
        }
        AbstractC13206tI0 mo3231b = ig2.mo3231b();
        AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
        InterfaceC11466ig2 mo362r0 = mo3231b.mo362r0();
        AbstractC10379bz0.m10865q(mo362r0, "constructor");
        InterfaceC8602zx mo1043c = mo362r0.mo1043c();
        Ig2 ig22 = mo1043c instanceof Eg2 ? (Ig2) ((Map) rq1.f13112d).get(mo1043c) : null;
        if (ig22 == null) {
            KU1 m33645k = AbstractC12776qh2.m33645k(ig2.mo3231b().mo6344v0());
            if (!AbstractC12602pe0.m33328C(m33645k) && Ug2.m7390c(m33645k, OF1.f10766y, null)) {
                InterfaceC11466ig2 mo362r02 = m33645k.mo362r0();
                InterfaceC8602zx mo1043c2 = mo362r02.mo1043c();
                mo362r02.getParameters().size();
                m33645k.mo360l0().size();
                if (!(mo1043c2 instanceof Eg2)) {
                    int i2 = 0;
                    if (mo1043c2 instanceof InterfaceC10161ag2) {
                        InterfaceC10161ag2 interfaceC10161ag2 = (InterfaceC10161ag2) mo1043c2;
                        if (rq1.m6392m(interfaceC10161ag2)) {
                            return new IZ1(X10.m8101c(W10.f16654f, ((AbstractC7670mM) interfaceC10161ag2).getName().f53731a), Rl2.f13333c);
                        }
                        List mo360l0 = m33645k.mo360l0();
                        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(mo360l0, 10));
                        for (Object obj : mo360l0) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                Uv2.m7523p0();
                                throw null;
                            }
                            arrayList.add(m9038e((Ig2) obj, rq1, (Eg2) mo362r02.getParameters().get(i2), i + 1));
                            i2 = i3;
                        }
                        return new IZ1(U51.m7241N(m9037d(AbstractC10075a61.m9132D(rq1, interfaceC10161ag2, arrayList), m33645k.mo361o0(), m33645k.mo363t0(), i + 1, false), m9040g(m33645k, rq1, i)), ig2.mo3230a());
                    }
                    KU1 m9040g = m9040g(m33645k, rq1, i);
                    Qg2.m6075d(m9040g);
                    for (Object obj2 : m9040g.mo360l0()) {
                        int i4 = i2 + 1;
                        if (i2 < 0) {
                            Uv2.m7523p0();
                            throw null;
                        }
                        Ig2 ig23 = (Ig2) obj2;
                        if (!ig23.mo3232c()) {
                            AbstractC13206tI0 mo3231b2 = ig23.mo3231b();
                            AbstractC10379bz0.m10864p(mo3231b2, "getType(...)");
                            if (!Ug2.m7390c(mo3231b2, OF1.f10765x, null)) {
                            }
                        }
                        i2 = i4;
                    }
                    return new IZ1(m9040g, ig2.mo3230a());
                }
            }
            return ig2;
        }
        if (ig22.mo3232c()) {
            AbstractC10379bz0.m10862n(eg2);
            return Ug2.m7397j(eg2);
        }
        AbstractC11967lk2 mo6344v0 = ig22.mo3231b().mo6344v0();
        Rl2 mo3230a = ig22.mo3230a();
        AbstractC10379bz0.m10864p(mo3230a, "getProjectionKind(...)");
        Rl2 mo3230a2 = ig2.mo3230a();
        AbstractC10379bz0.m10864p(mo3230a2, "getProjectionKind(...)");
        if (mo3230a2 != mo3230a && mo3230a2 != (rl23 = Rl2.f13333c)) {
            if (mo3230a == rl23) {
                mo3230a = mo3230a2;
            } else {
                AbstractC10379bz0.m10865q(interfaceC7602lM, "typeAlias");
            }
        }
        if (eg2 == null || (rl2 = eg2.mo1944s()) == null) {
            rl2 = Rl2.f13333c;
        }
        if (rl2 != mo3230a && rl2 != (rl22 = Rl2.f13333c)) {
            if (mo3230a == rl22) {
                mo3230a = rl22;
            } else {
                AbstractC10379bz0.m10865q(interfaceC7602lM, "typeAlias");
            }
        }
        m9036c(mo3231b.getAnnotations(), mo6344v0.getAnnotations());
        KU1 m7396i = Ug2.m7396i(AbstractC12776qh2.m33645k(mo6344v0), mo3231b.mo363t0());
        C10651dg2 mo361o0 = mo3231b.mo361o0();
        if (!AbstractC12602pe0.m33328C(m7396i)) {
            if (AbstractC12602pe0.m33328C(m7396i)) {
                mo361o0 = m7396i.mo361o0();
            } else {
                C10651dg2 mo361o02 = m7396i.mo361o0();
                mo361o0.getClass();
                C11250hJ1 c11250hJ1 = C10651dg2.f43522b;
                AbstractC10379bz0.m10865q(mo361o02, C5266r2.f37146d);
                if (!mo361o0.isEmpty() || !mo361o02.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Collection values = ((ConcurrentHashMap) c11250hJ1.f46215a).values();
                    AbstractC10379bz0.m10864p(values, "<get-values>(...)");
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        C1565Xd c1565Xd = (C1565Xd) mo361o0.f44338a.get(intValue);
                        C1565Xd c1565Xd2 = (C1565Xd) mo361o02.f44338a.get(intValue);
                        if (c1565Xd != null) {
                            if (c1565Xd2 != null) {
                                c1565Xd = new C1565Xd(AbstractC0492HP.m3134r(c1565Xd.f17798a, c1565Xd2.f17798a));
                            }
                            c1565Xd2 = c1565Xd;
                        } else if (c1565Xd2 == null) {
                            c1565Xd2 = null;
                        } else if (c1565Xd != null) {
                            c1565Xd2 = new C1565Xd(AbstractC0492HP.m3134r(c1565Xd2.f17798a, c1565Xd.f17798a));
                        }
                        AbstractC10369bv2.m10786h(arrayList2, c1565Xd2);
                    }
                    mo361o0 = C11250hJ1.m30025c(arrayList2);
                }
            }
            m7396i = AbstractC12776qh2.m33646k0(m7396i, null, mo361o0, 1);
        }
        return new IZ1(m7396i, mo3230a);
    }

    /* renamed from: f */
    public void mo9039f(C13943xq1 c13943xq1, int i, int i2) {
    }

    /* renamed from: g */
    public KU1 m9040g(KU1 ku1, RQ1 rq1, int i) {
        InterfaceC11466ig2 mo362r0 = ku1.mo362r0();
        List mo360l0 = ku1.mo360l0();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(mo360l0, 10));
        int i2 = 0;
        for (Object obj : mo360l0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                Uv2.m7523p0();
                throw null;
            }
            Ig2 ig2 = (Ig2) obj;
            Ig2 m9038e = m9038e(ig2, rq1, (Eg2) mo362r0.getParameters().get(i2), i + 1);
            if (!m9038e.mo3232c()) {
                m9038e = new IZ1(Ug2.m7395h(m9038e.mo3231b(), ig2.mo3231b().mo363t0()), m9038e.mo3230a());
            }
            arrayList.add(m9038e);
            i2 = i3;
        }
        return AbstractC12776qh2.m33646k0(ku1, arrayList, null, 2);
    }

    @Override // p000.InterfaceC13170t41
    public String getEventName() {
        switch (this.f19531a) {
            case 5:
                return "topDidAppear";
            default:
                return "topDidDisappear";
        }
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public String mo7068h() {
        switch (this.f19531a) {
            case 5:
                return "onDidAppear";
            default:
                return "onDidDisappear";
        }
    }

    @Override // p000.InterfaceC12465om2
    /* renamed from: i */
    public int mo244i() {
        return 0;
    }

    @Override // p000.InterfaceC12465om2
    /* renamed from: k */
    public int mo246k() {
        return 0;
    }

    @Override // p000.InterfaceC10914fE1
    /* renamed from: o */
    public boolean mo3364o(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC13237tX1[] abstractC13237tX1Arr) {
        if (!(unsatisfiedLinkError instanceof C13074sX1) || (unsatisfiedLinkError instanceof C12911rX1)) {
            return false;
        }
        String str = ((C13074sX1) unsatisfiedLinkError).f57046a;
        StringBuilder sb = new StringBuilder("Reunpacking NonApk UnpackingSoSources due to ");
        sb.append(unsatisfiedLinkError);
        sb.append(str == null ? "" : ", retrying for specific library ".concat(str));
        AbstractC6925S.m30751h("SoLoader", sb.toString());
        for (AbstractC13237tX1 abstractC13237tX1 : abstractC13237tX1Arr) {
            if (abstractC13237tX1 instanceof Hj2) {
                Hj2 hj2 = (Hj2) abstractC13237tX1;
                if (hj2 instanceof C0723Kl) {
                    continue;
                } else {
                    try {
                        AbstractC6925S.m30751h("SoLoader", "Runpacking " + hj2.mo4174b());
                        hj2.mo3307d(2);
                    } catch (Exception e) {
                        AbstractC6925S.m30752i("SoLoader", "Encountered an exception while reunpacking " + hj2.mo4174b() + " for library " + str + ": ", e);
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: q */
    public AbstractC7902pd mo251q(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return abstractC7902pd3;
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: t */
    public AbstractC7902pd mo254t(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return j < ((long) 0) * C1848C.MICROS_PER_SECOND ? abstractC7902pd : abstractC7902pd2;
    }
}
