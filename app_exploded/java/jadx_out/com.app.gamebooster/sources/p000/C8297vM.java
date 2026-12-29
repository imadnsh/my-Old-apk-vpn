package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: vM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8297vM {

    /* renamed from: a */
    public final ArrayList f58996a = new ArrayList();

    /* renamed from: b */
    public final ArrayList f58997b = new ArrayList();

    /* renamed from: c */
    public C13589vh0 f58998c;

    /* renamed from: d */
    public Object f58999d;

    /* renamed from: e */
    public int f59000e;

    /* renamed from: f */
    public int f59001f;

    /* renamed from: g */
    public Class f59002g;

    /* renamed from: h */
    public C13642vy2 f59003h;

    /* renamed from: i */
    public C8721Bg1 f59004i;

    /* renamed from: j */
    public Map f59005j;

    /* renamed from: k */
    public Class f59006k;

    /* renamed from: l */
    public boolean f59007l;

    /* renamed from: m */
    public boolean f59008m;

    /* renamed from: n */
    public KF0 f59009n;

    /* renamed from: o */
    public EnumC10359bs1 f59010o;

    /* renamed from: p */
    public C7741nU f59011p;

    /* renamed from: q */
    public boolean f59012q;

    /* renamed from: r */
    public boolean f59013r;

    /* renamed from: a */
    public final ArrayList m35120a() {
        boolean z = this.f59008m;
        ArrayList arrayList = this.f58997b;
        if (!z) {
            this.f59008m = true;
            arrayList.clear();
            ArrayList m35121b = m35121b();
            int size = m35121b.size();
            for (int i = 0; i < size; i++) {
                U01 u01 = (U01) m35121b.get(i);
                KF0 kf0 = u01.f15132a;
                List list = u01.f15133b;
                if (!arrayList.contains(kf0)) {
                    arrayList.add(u01.f15132a);
                }
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (!arrayList.contains(list.get(i2))) {
                        arrayList.add((KF0) list.get(i2));
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final ArrayList m35121b() {
        boolean z = this.f59007l;
        ArrayList arrayList = this.f58996a;
        if (!z) {
            this.f59007l = true;
            arrayList.clear();
            List m29412f = this.f58998c.m35184a().m29412f(this.f58999d);
            int size = m29412f.size();
            for (int i = 0; i < size; i++) {
                U01 mo297b = ((V01) m29412f.get(i)).mo297b(this.f58999d, this.f59000e, this.f59001f, this.f59004i);
                if (mo297b != null) {
                    arrayList.add(mo297b);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final ZP0 m35122c(Class cls) {
        ZP0 zp0;
        Class cls2;
        Class cls3;
        Class cls4;
        ZP0 zp02;
        ArrayList arrayList;
        ZH1 zh1;
        Class cls5 = cls;
        C10918fG1 m35184a = this.f58998c.m35184a();
        Class cls6 = this.f59002g;
        Class cls7 = this.f59006k;
        C10121aQ0 c10121aQ0 = m35184a.f44856i;
        G21 g21 = (G21) c10121aQ0.f20048b.getAndSet(null);
        if (g21 == null) {
            g21 = new G21();
        }
        g21.f4744a = cls5;
        g21.f4745b = cls6;
        g21.f4746c = cls7;
        synchronized (c10121aQ0.f20047a) {
            zp0 = (ZP0) c10121aQ0.f20047a.get(g21);
        }
        c10121aQ0.f20048b.set(g21);
        m35184a.f44856i.getClass();
        if (C10121aQ0.f20046c.equals(zp0)) {
            return null;
        }
        if (zp0 != null) {
            return zp0;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = m35184a.f44850c.m5582i(cls5, cls6).iterator();
        while (it.hasNext()) {
            Class<?> cls8 = (Class) it.next();
            Iterator it2 = m35184a.f44853f.m5656a(cls8, cls7).iterator();
            while (it2.hasNext()) {
                Class cls9 = (Class) it2.next();
                PH1 ph1 = m35184a.f44850c;
                synchronized (ph1) {
                    arrayList = new ArrayList();
                    Iterator it3 = ((ArrayList) ph1.f11464a).iterator();
                    while (it3.hasNext()) {
                        List<OH1> list = (List) ((HashMap) ph1.f11465b).get((String) it3.next());
                        if (list != null) {
                            for (OH1 oh1 : list) {
                                if (oh1.f10798a.isAssignableFrom(cls5) && cls8.isAssignableFrom(oh1.f10799b)) {
                                    arrayList.add(oh1.f10800c);
                                }
                            }
                        }
                    }
                }
                C1040Pb c1040Pb = m35184a.f44853f;
                synchronized (c1040Pb) {
                    if (!cls9.isAssignableFrom(cls8)) {
                        Iterator it4 = c1040Pb.f11669a.iterator();
                        while (it4.hasNext()) {
                            C13253td2 c13253td2 = (C13253td2) it4.next();
                            if (c13253td2.f57872a.isAssignableFrom(cls8) && cls9.isAssignableFrom(c13253td2.f57873b)) {
                                zh1 = c13253td2.f57874c;
                            } else {
                                cls5 = cls;
                            }
                        }
                        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                    }
                    zh1 = X81.f17446l;
                }
                arrayList2.add(new C8564zM(cls5, cls8, cls9, arrayList, zh1, m35184a.f44857j));
                cls5 = cls;
            }
            cls5 = cls;
        }
        if (arrayList2.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            zp02 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            zp02 = new ZP0(cls2, cls3, cls4, arrayList2, m35184a.f44857j);
        }
        C10121aQ0 c10121aQ02 = m35184a.f44856i;
        synchronized (c10121aQ02.f20047a) {
            c10121aQ02.f20047a.put(new G21(cls2, cls3, cls4), zp02 != null ? zp02 : C10121aQ0.f20046c);
        }
        return zp02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        r1 = r3.f7554b;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.J00 m35123d(java.lang.Object r6) {
        /*
            r5 = this;
            vh0 r0 = r5.f58998c
            fG1 r0 = r0.m35184a()
            T41 r0 = r0.f44849b
            java.lang.Class r1 = r6.getClass()
            monitor-enter(r0)
            java.lang.Object r2 = r0.f14375b     // Catch: java.lang.Throwable -> L2d
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L2d
        L15:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L2d
            K00 r3 = (p000.K00) r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Class r4 = r3.f7553a     // Catch: java.lang.Throwable -> L2d
            boolean r4 = r4.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L15
            J00 r1 = r3.f7554b     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)
            goto L31
        L2d:
            r6 = move-exception
            goto L44
        L2f:
            monitor-exit(r0)
            r1 = 0
        L31:
            if (r1 == 0) goto L34
            return r1
        L34:
            com.bumptech.glide.Registry$NoSourceEncoderAvailableException r0 = new com.bumptech.glide.Registry$NoSourceEncoderAvailableException
            java.lang.Class r6 = r6.getClass()
            java.lang.String r1 = "Failed to find source encoder for data class: "
            java.lang.String r6 = p000.AbstractC9327Mm1.m4809p(r6, r1)
            r0.<init>(r6)
            throw r0
        L44:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8297vM.m35123d(java.lang.Object):J00");
    }

    /* renamed from: e */
    public final Id2 m35124e(Class cls) {
        Id2 id2 = (Id2) this.f59005j.get(cls);
        if (id2 == null) {
            Iterator it = this.f59005j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    id2 = (Id2) entry.getValue();
                    break;
                }
            }
        }
        if (id2 != null) {
            return id2;
        }
        if (this.f59005j.isEmpty() && this.f59012q) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4811r("Missing transformation for ", ". If you wish to ignore unknown resource types, use the optional transformation methods.", cls));
        }
        return Wi2.f17152b;
    }
}
