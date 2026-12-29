package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* renamed from: Xw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1585Xw {

    /* renamed from: a */
    public final InterfaceC12118mg2 f18115a;

    /* renamed from: b */
    public InterfaceC13254te0 f18116b;

    /* renamed from: c */
    public C13316ty2 f18117c;

    /* renamed from: d */
    public final LinkedHashMap f18118d;

    /* renamed from: e */
    public final LinkedHashMap f18119e;

    /* renamed from: f */
    public final LinkedHashMap f18120f;

    /* renamed from: g */
    public final LinkedHashMap f18121g;

    /* renamed from: h */
    public final LinkedHashMap f18122h;

    /* renamed from: i */
    public final LinkedHashMap f18123i;

    /* renamed from: j */
    public final ArrayList f18124j;

    /* renamed from: k */
    public String f18125k;

    /* renamed from: l */
    public final ArrayList f18126l;

    /* renamed from: m */
    public final Object f18127m;

    /* renamed from: n */
    public final Object f18128n;

    /* renamed from: o */
    public Object f18129o;

    public C1585Xw(AbstractC12180n11 abstractC12180n11) {
        this(abstractC12180n11, false);
    }

    /* renamed from: a */
    public final C0309Ei m8305a(String str) {
        C0309Ei c0309Ei = new C0309Ei(str, this.f18115a);
        this.f18121g.put(str, c0309Ei);
        return c0309Ei;
    }

    /* renamed from: b */
    public final void m8306b(String... strArr) {
        this.f18117c = new C13316ty2((String[]) AbstractC7626li.m32282a0(strArr).toArray(new String[0]));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002f  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.C6399cx m8307c() {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1585Xw.m8307c():cx");
    }

    /* renamed from: d */
    public C12672q11 m8308d() {
        String str = this.f18125k;
        if (str == null) {
            AbstractC12180n11 abstractC12180n11 = (AbstractC12180n11) this.f18127m;
            str = abstractC12180n11 != null ? abstractC12180n11.getClass().getSimpleName() : null;
        }
        String str2 = str;
        if (str2 != null) {
            return new C12672q11(str2, m8309e(), (LinkedHashMap) this.f18128n, (LinkedHashMap) this.f18129o, this.f18126l);
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* renamed from: e */
    public final C9577Rc1 m8309e() {
        LinkedHashMap linkedHashMap;
        C0574Ii c0574Ii;
        C7699mp c7699mp;
        Iterator<E> it = B20.f774e.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            linkedHashMap = this.f18120f;
            if (!hasNext) {
                break;
            }
            B20 b20 = (B20) it.next();
            if (!linkedHashMap.containsKey(b20.f775a)) {
                String str = b20.f775a;
                if (String.class.equals(InterfaceC11830kt1.class)) {
                    c0574Ii = new C0574Ii(str, new C7483je[0], new C0122Bs(2, this, b20));
                } else {
                    GV0 gv0 = AbstractC7688me.f52619a;
                    JF1 jf1 = IF1.f6249a;
                    C7483je c7483je = (C7483je) AbstractC7688me.f52619a.get(new Pair(jf1.mo3768b(String.class), Boolean.FALSE));
                    if (c7483je == null) {
                        c7483je = new C7483je(new C12723qL0(jf1.mo3768b(String.class), false, C11217h61.f46045e), this.f18115a);
                    }
                    C7483je[] c7483jeArr = {c7483je};
                    C6405d2 c6405d2 = new C6405d2(11, this, b20);
                    if (Ti2.class.equals(Integer.TYPE)) {
                        c7699mp = new C7699mp(str, c7483jeArr, c6405d2, false, 3);
                    } else if (Ti2.class.equals(Boolean.TYPE)) {
                        c7699mp = new C7699mp(str, c7483jeArr, c6405d2, false, 0);
                    } else if (Ti2.class.equals(Double.TYPE)) {
                        c7699mp = new C7699mp(str, c7483jeArr, c6405d2, false, 1);
                    } else if (Ti2.class.equals(Float.TYPE)) {
                        c7699mp = new C7699mp(str, c7483jeArr, c6405d2, false, 2);
                    } else if (Ti2.class.equals(String.class)) {
                        c7699mp = new C7699mp(str, c7483jeArr, c6405d2, false, 4);
                    } else {
                        c0574Ii = new C0574Ii(str, c7483jeArr, c6405d2);
                    }
                    c0574Ii = c7699mp;
                }
                linkedHashMap.put(str, c0574Ii);
            }
        }
        LinkedHashMap linkedHashMap2 = this.f18121g;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(AbstractC11112gW0.m29786e0(linkedHashMap2.size()));
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            Object key = entry.getKey();
            M32 m32 = ((C0309Ei) entry.getValue()).f3588c;
            if (m32 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            linkedHashMap3.put(key, m32);
        }
        LinkedHashMap m29450w0 = AbstractC10949fW0.m29450w0(AbstractC10949fW0.m29441n0(linkedHashMap, linkedHashMap3));
        InterfaceC13254te0 interfaceC13254te0 = this.f18116b;
        LinkedHashMap linkedHashMap4 = this.f18119e;
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(AbstractC11112gW0.m29786e0(linkedHashMap4.size()));
        Iterator it2 = linkedHashMap4.entrySet().iterator();
        if (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            entry2.getKey();
            entry2.getValue().getClass();
            throw new ClassCastException();
        }
        LinkedHashMap m29441n0 = AbstractC10949fW0.m29441n0(this.f18118d, linkedHashMap5);
        C13316ty2 c13316ty2 = this.f18117c;
        LinkedHashMap linkedHashMap6 = this.f18122h;
        LinkedHashMap linkedHashMap7 = new LinkedHashMap(AbstractC11112gW0.m29786e0(linkedHashMap6.size()));
        for (Map.Entry entry3 : linkedHashMap6.entrySet()) {
            Object key2 = entry3.getKey();
            C13952xt1 c13952xt1 = (C13952xt1) entry3.getValue();
            linkedHashMap7.put(key2, new C13789wt1(c13952xt1.f60725a, c13952xt1.f60726b));
        }
        LinkedHashMap linkedHashMap8 = this.f18123i;
        LinkedHashMap linkedHashMap9 = new LinkedHashMap(AbstractC11112gW0.m29786e0(linkedHashMap8.size()));
        for (Map.Entry entry4 : linkedHashMap8.entrySet()) {
            Object key3 = entry4.getKey();
            C0607JD c0607jd = (C0607JD) entry4.getValue();
            String str2 = c0607jd.f6958a;
            InterfaceC13254te0 interfaceC13254te02 = c0607jd.f6959b;
            if (interfaceC13254te02 == null) {
                throw new IllegalArgumentException(AbstractC8323vk.m35203n("The constant '", str2, "' doesn't have getter.").toString());
            }
            linkedHashMap9.put(key3, new C0543ID(str2, interfaceC13254te02));
        }
        return new C9577Rc1(interfaceC13254te0, m29441n0, m29450w0, c13316ty2, linkedHashMap7, linkedHashMap9);
    }

    /* renamed from: f */
    public final LinkedHashMap m8310f() {
        return this.f18120f;
    }

    /* renamed from: g */
    public final InterfaceC12118mg2 m8311g() {
        return this.f18115a;
    }

    /* renamed from: h */
    public C7483je m8312h() {
        return (C7483je) this.f18128n;
    }

    /* renamed from: i */
    public final LinkedHashMap m8313i() {
        return this.f18122h;
    }

    /* renamed from: j */
    public void m8314j(Tn2 tn2) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f18128n;
        String str = tn2.f14988a;
        if (str != null) {
            if (linkedHashMap.containsKey(str)) {
                throw new IllegalArgumentException(AbstractC8323vk.m35203n("The module definition defines more than one view with name ", str, ".").toString());
            }
            linkedHashMap.put(str, tn2);
        }
        if (linkedHashMap.containsKey("DEFAULT_MODULE_VIEW")) {
            return;
        }
        linkedHashMap.put("DEFAULT_MODULE_VIEW", tn2);
    }

    public C1585Xw(C6709hg c6709hg, String str, XD0 xd0, C7483je c7483je, InterfaceC12118mg2 interfaceC12118mg2) {
        this(interfaceC12118mg2);
        this.f18125k = str;
        this.f18127m = xd0;
        this.f18128n = c7483je;
        this.f18126l = new ArrayList();
    }

    public C1585Xw(InterfaceC12118mg2 interfaceC12118mg2) {
        this.f18115a = interfaceC12118mg2;
        this.f18116b = new R71(1);
        this.f18118d = new LinkedHashMap();
        this.f18119e = new LinkedHashMap();
        this.f18120f = new LinkedHashMap();
        this.f18121g = new LinkedHashMap();
        this.f18122h = new LinkedHashMap();
        this.f18123i = new LinkedHashMap();
        this.f18124j = new ArrayList();
    }

    public C1585Xw(AbstractC12180n11 abstractC12180n11, boolean z) {
        this((InterfaceC12118mg2) null);
        this.f18127m = abstractC12180n11;
        this.f18128n = new LinkedHashMap();
        this.f18129o = new LinkedHashMap();
        this.f18126l = new ArrayList();
    }
}
