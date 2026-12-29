package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Od */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0976Od {

    /* renamed from: c */
    public static final LinkedHashMap f10997c;

    /* renamed from: a */
    public final C11437iV1 f10998a;

    /* renamed from: b */
    public final ConcurrentHashMap f10999b = new ConcurrentHashMap();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EnumC0846Md enumC0846Md : EnumC0846Md.values()) {
            String str = enumC0846Md.f9447a;
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, enumC0846Md);
            }
        }
        f10997c = linkedHashMap;
    }

    public C0976Od(C11437iV1 c11437iV1) {
        this.f10998a = c11437iV1;
    }

    /* renamed from: a */
    public static ArrayList m5288a(Object obj, boolean z) {
        InterfaceC0569Id interfaceC0569Id = (InterfaceC0569Id) obj;
        AbstractC10379bz0.m10865q(interfaceC0569Id, "<this>");
        Map mo2125a = interfaceC0569Id.mo2125a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mo2125a.entrySet()) {
            AbstractC8539yz.m36252x0((!z || AbstractC10379bz0.m10859k((C12352o41) entry.getKey(), KC0.f7770b)) ? m5293j((AbstractC0682KD) entry.getValue()) : C12994s00.f56619a, arrayList);
        }
        return arrayList;
    }

    /* renamed from: c */
    public static Object m5289c(Object obj, C9576Rc0 c9576Rc0) {
        for (Object obj2 : m5291e(obj)) {
            if (AbstractC10379bz0.m10859k(m5290d(obj2), c9576Rc0)) {
                return obj2;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static C9576Rc0 m5290d(Object obj) {
        InterfaceC0569Id interfaceC0569Id = (InterfaceC0569Id) obj;
        AbstractC10379bz0.m10865q(interfaceC0569Id, "<this>");
        return interfaceC0569Id.mo3619b();
    }

    /* renamed from: e */
    public static Iterable m5291e(Object obj) {
        InterfaceC1368Ud annotations;
        InterfaceC0569Id interfaceC0569Id = (InterfaceC0569Id) obj;
        AbstractC10379bz0.m10865q(interfaceC0569Id, "<this>");
        InterfaceC6464dx m3543d = AbstractC0557IR.m3543d(interfaceC0569Id);
        return (m3543d == null || (annotations = m3543d.getAnnotations()) == null) ? C12994s00.f56619a : annotations;
    }

    /* renamed from: f */
    public static boolean m5292f(Object obj, C9576Rc0 c9576Rc0) {
        Iterable m5291e = m5291e(obj);
        if ((m5291e instanceof Collection) && ((Collection) m5291e).isEmpty()) {
            return false;
        }
        Iterator it = m5291e.iterator();
        while (it.hasNext()) {
            if (AbstractC10379bz0.m10859k(m5290d(it.next()), c9576Rc0)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static List m5293j(AbstractC0682KD abstractC0682KD) {
        if (!(abstractC0682KD instanceof C7552ki)) {
            return abstractC0682KD instanceof B10 ? Uv2.m7483R(((B10) abstractC0682KD).f768c.m32912c()) : C12994s00.f56619a;
        }
        Iterable iterable = (Iterable) ((C7552ki) abstractC0682KD).f7786a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(m5293j((AbstractC0682KD) it.next()), arrayList);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ff  */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, java.util.Map] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.SA0 m5294b(p000.SA0 r13, p000.InterfaceC1368Ud r14) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0976Od.m5294b(SA0, Ud):SA0");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        if (r6.equals("ALWAYS") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        if (r6.equals("NEVER") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r6 = p000.EnumC13901xc1.f60468b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007f, code lost:
    
        if (r6.equals("MAYBE") == false) goto L46;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C14063yc1 m5295g(java.lang.Object r6, boolean r7) {
        /*
            r5 = this;
            Rc0 r0 = m5290d(r6)
            r1 = 0
            if (r0 != 0) goto L9
            goto L95
        L9:
            iV1 r2 = r5.f10998a
            java.lang.Object r2 = r2.f47149d
            H r2 = (p000.C0463H) r2
            java.lang.Object r2 = r2.invoke(r0)
            iH1 r2 = (p000.EnumC11409iH1) r2
            r2.getClass()
            iH1 r3 = p000.EnumC11409iH1.f47025b
            if (r2 != r3) goto L1d
            return r1
        L1d:
            java.util.Set r3 = p000.LC0.f8515k
            boolean r3 = r3.contains(r0)
            r4 = 0
            if (r3 == 0) goto L29
            xc1 r6 = p000.EnumC13901xc1.f60469c
            goto L87
        L29:
            java.util.Set r3 = p000.LC0.f8516l
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L34
            xc1 r6 = p000.EnumC13901xc1.f60468b
            goto L87
        L34:
            java.util.Set r3 = p000.LC0.f8517m
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L3f
            xc1 r6 = p000.EnumC13901xc1.f60467a
            goto L87
        L3f:
            Rc0 r3 = p000.LC0.f8511g
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L95
            java.util.ArrayList r6 = m5288a(r6, r4)
            java.lang.Object r6 = p000.AbstractC8207tz.m34796R0(r6)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L85
            int r0 = r6.hashCode()
            switch(r0) {
                case 73135176: goto L79;
                case 74175084: goto L70;
                case 433141802: goto L64;
                case 1933739535: goto L5b;
                default: goto L5a;
            }
        L5a:
            goto L95
        L5b:
            java.lang.String r0 = "ALWAYS"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L95
            goto L85
        L64:
            java.lang.String r0 = "UNKNOWN"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L6d
            goto L95
        L6d:
            xc1 r6 = p000.EnumC13901xc1.f60467a
            goto L87
        L70:
            java.lang.String r0 = "NEVER"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L82
            goto L95
        L79:
            java.lang.String r0 = "MAYBE"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L82
            goto L95
        L82:
            xc1 r6 = p000.EnumC13901xc1.f60468b
            goto L87
        L85:
            xc1 r6 = p000.EnumC13901xc1.f60469c
        L87:
            yc1 r0 = new yc1
            iH1 r1 = p000.EnumC11409iH1.f47026c
            if (r2 != r1) goto L8e
            goto L90
        L8e:
            if (r7 == 0) goto L91
        L90:
            r4 = 1
        L91:
            r0.<init>(r6, r4)
            return r0
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0976Od.m5295g(java.lang.Object, boolean):yc1");
    }

    /* renamed from: h */
    public final EnumC11409iH1 m5296h(Object obj) {
        String str;
        IC0 ic0 = (IC0) this.f10998a.f47148c;
        EnumC11409iH1 enumC11409iH1 = (EnumC11409iH1) ic0.f6234c.get(m5290d(obj));
        if (enumC11409iH1 != null) {
            return enumC11409iH1;
        }
        Object m5289c = m5289c(obj, LC0.f8520p);
        if (m5289c == null || (str = (String) AbstractC8207tz.m34796R0(m5288a(m5289c, false))) == null) {
            return null;
        }
        EnumC11409iH1 enumC11409iH12 = ic0.f6233b;
        if (enumC11409iH12 != null) {
            return enumC11409iH12;
        }
        int hashCode = str.hashCode();
        if (hashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return EnumC11409iH1.f47025b;
            }
            return null;
        }
        if (hashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return EnumC11409iH1.f47027d;
            }
            return null;
        }
        if (hashCode == 2656902 && str.equals("WARN")) {
            return EnumC11409iH1.f47026c;
        }
        return null;
    }

    /* renamed from: i */
    public final Object m5297i(Object obj) {
        Object obj2;
        AbstractC10379bz0.m10865q(obj, "annotation");
        if (!((IC0) this.f10998a.f47148c).f6235d) {
            if (AbstractC8207tz.m34790L0(LC0.f8514j, m5290d(obj)) || m5292f(obj, LC0.f8508d)) {
                return obj;
            }
            if (m5292f(obj, LC0.f8509e)) {
                InterfaceC6464dx m3543d = AbstractC0557IR.m3543d((InterfaceC0569Id) obj);
                AbstractC10379bz0.m10862n(m3543d);
                ConcurrentHashMap concurrentHashMap = this.f10999b;
                Object obj3 = concurrentHashMap.get(m3543d);
                if (obj3 != null) {
                    return obj3;
                }
                Iterator it = m5291e(obj).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = m5297i(it.next());
                    if (obj2 != null) {
                        break;
                    }
                }
                if (obj2 != null) {
                    Object putIfAbsent = concurrentHashMap.putIfAbsent(m3543d, obj2);
                    return putIfAbsent == null ? obj2 : putIfAbsent;
                }
            }
        }
        return null;
    }
}
