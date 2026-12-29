package p000;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;

/* renamed from: nX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12256nX1 {

    /* renamed from: a */
    public final Function1 f53284a;

    /* renamed from: c */
    public boolean f53286c;

    /* renamed from: h */
    public WX0 f53291h;

    /* renamed from: i */
    public C12093mX1 f53292i;

    /* renamed from: b */
    public final AtomicReference f53285b = new AtomicReference(null);

    /* renamed from: d */
    public final C2025ca f53287d = new C2025ca(this, 14);

    /* renamed from: e */
    public final C11441iX1 f53288e = new C11441iX1(this, 1);

    /* renamed from: f */
    public final X31 f53289f = new X31(new C12093mX1[16]);

    /* renamed from: g */
    public final Object f53290g = new Object();

    /* renamed from: j */
    public long f53293j = -1;

    public C12256nX1(Function1 function1) {
        this.f53284a = function1;
    }

    /* renamed from: a */
    public final void m32749a() {
        synchronized (this.f53290g) {
            X31 x31 = this.f53289f;
            Object[] objArr = x31.f17378a;
            int i = x31.f17380c;
            for (int i2 = 0; i2 < i; i2++) {
                C12093mX1 c12093mX1 = (C12093mX1) objArr[i2];
                c12093mX1.f52542e.m5129a();
                c12093mX1.f52543f.m5129a();
                c12093mX1.f52549l.m5129a();
                c12093mX1.f52550m.clear();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final boolean m32750b() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.f53290g) {
            z = this.f53286c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.f53285b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                List list = null;
                List list2 = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        AbstractC6613gC.m29748b("Unexpected notification");
                        throw new KotlinNothingValueException();
                    }
                    List list3 = (List) obj;
                    Set set3 = (Set) list3.get(0);
                    if (list3.size() == 2) {
                        list2 = list3.get(1);
                    } else if (list3.size() > 2) {
                        list2 = list3.subList(1, list3.size());
                    }
                    set2 = set3;
                    list = list2;
                }
                while (!atomicReference.compareAndSet(obj, list)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set = set2;
                break;
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.f53290g) {
                X31 x31 = this.f53289f;
                Object[] objArr = x31.f17378a;
                int i = x31.f17380c;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((C12093mX1) objArr[i2]).m32493a(set) || z2;
                }
            }
        }
    }

    /* renamed from: c */
    public final void m32751c(Object obj, Function1 function1, InterfaceC13254te0 interfaceC13254te0) {
        Object obj2;
        C12093mX1 c12093mX1;
        boolean z;
        A31 a31;
        OW1 c12930re2;
        OW1 m5222j;
        Object obj3;
        Object obj4;
        long[] jArr;
        int i;
        long[] jArr2;
        long j;
        synchronized (this.f53290g) {
            X31 x31 = this.f53289f;
            Object[] objArr = x31.f17378a;
            int i2 = x31.f17380c;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i3];
                if (((C12093mX1) obj2).f52538a == function1) {
                    break;
                } else {
                    i3++;
                }
            }
            c12093mX1 = (C12093mX1) obj2;
            z = true;
            if (c12093mX1 == null) {
                AbstractC10379bz0.m10863o(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                Cg2.m1340p(1, function1);
                c12093mX1 = new C12093mX1(function1);
                x31.m8107b(c12093mX1);
            }
        }
        C12093mX1 c12093mX12 = this.f53292i;
        long j2 = this.f53293j;
        if (j2 != -1 && j2 != AbstractC1609YI.m8525g()) {
            StringBuilder m4815v = AbstractC9327Mm1.m4815v(j2, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
            m4815v.append(AbstractC1609YI.m8525g());
            m4815v.append(", name=");
            m4815v.append(Thread.currentThread().getName());
            m4815v.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            AbstractC9119Iq1.m3678a(m4815v.toString());
        }
        try {
            this.f53292i = c12093mX1;
            this.f53293j = AbstractC1609YI.m8525g();
            C11441iX1 c11441iX1 = this.f53288e;
            Object obj5 = c12093mX1.f52539b;
            A31 a312 = c12093mX1.f52540c;
            int i4 = c12093mX1.f52541d;
            c12093mX1.f52539b = obj;
            c12093mX1.f52540c = (A31) c12093mX1.f52543f.m5135g(obj);
            if (c12093mX1.f52541d == -1) {
                c12093mX1.f52541d = Long.hashCode(VW1.m7650j().mo5219g());
            }
            C6480eC c6480eC = c12093mX1.f52546i;
            X31 m31690s = AbstractC11621je0.m31690s();
            try {
                m31690s.m8107b(c6480eC);
                if (c11441iX1 == null) {
                    interfaceC13254te0.invoke();
                    a31 = a312;
                } else {
                    OW1 ow1 = (OW1) VW1.f16302b.get();
                    if (ow1 instanceof C12930re2) {
                        a31 = a312;
                        if (((C12930re2) ow1).f56299t == AbstractC1609YI.m8525g()) {
                            Function1 function12 = ((C12930re2) ow1).f56297r;
                            Function1 function13 = ((C12930re2) ow1).f56298s;
                            try {
                                ((C12930re2) ow1).f56297r = VW1.m7651k(c11441iX1, function12, true);
                                ((C12930re2) ow1).f56298s = function13;
                                interfaceC13254te0.invoke();
                                ((C12930re2) ow1).f56297r = function12;
                                ((C12930re2) ow1).f56298s = function13;
                            } catch (Throwable th) {
                                ((C12930re2) ow1).f56297r = function12;
                                ((C12930re2) ow1).f56298s = function13;
                                throw th;
                            }
                        }
                    } else {
                        a31 = a312;
                    }
                    try {
                        try {
                            if (ow1 != null && !(ow1 instanceof T31)) {
                                c12930re2 = ow1.mo3870u(c11441iX1);
                                m5222j = c12930re2.m5222j();
                                interfaceC13254te0.invoke();
                                OW1.m5213q(m5222j);
                                c12930re2.mo3866c();
                            }
                            interfaceC13254te0.invoke();
                            OW1.m5213q(m5222j);
                            c12930re2.mo3866c();
                        } catch (Throwable th2) {
                            try {
                                OW1.m5213q(m5222j);
                                throw th2;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    c12930re2.mo3866c();
                                    throw th;
                                } catch (Throwable th4) {
                                    th = th4;
                                    m31690s.m8116l(m31690s.f17380c - 1);
                                    throw th;
                                }
                            }
                        }
                        m5222j = c12930re2.m5222j();
                    } catch (Throwable th5) {
                        th = th5;
                    }
                    c12930re2 = new C12930re2(ow1 instanceof T31 ? (T31) ow1 : null, c11441iX1, null, true, false);
                }
                m31690s.m8116l(m31690s.f17380c - 1);
                Object obj6 = c12093mX1.f52539b;
                AbstractC10379bz0.m10862n(obj6);
                int i5 = c12093mX1.f52541d;
                A31 a313 = c12093mX1.f52540c;
                if (a313 != null) {
                    long[] jArr3 = a313.f37a;
                    int length = jArr3.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j3 = jArr3[i6];
                            boolean z2 = z;
                            obj4 = obj5;
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8 - ((~(i6 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j3 & 255) < 128) {
                                        i = i8;
                                        int i9 = (i6 << 3) + i;
                                        jArr2 = jArr3;
                                        Object obj7 = a313.f38b[i9];
                                        j = j3;
                                        boolean z3 = a313.f39c[i9] != i5 ? z2 : false;
                                        if (z3) {
                                            c12093mX1.m32495c(obj6, obj7);
                                        }
                                        if (z3) {
                                            a313.m73f(i9);
                                        }
                                    } else {
                                        i = i8;
                                        jArr2 = jArr3;
                                        j = j3;
                                    }
                                    j3 = j >> 8;
                                    i8 = i + 1;
                                    jArr3 = jArr2;
                                }
                                jArr = jArr3;
                                if (i7 != 8) {
                                    break;
                                }
                            } else {
                                jArr = jArr3;
                            }
                            if (i6 == length) {
                                break;
                            }
                            i6++;
                            z = z2;
                            obj5 = obj4;
                            jArr3 = jArr;
                        }
                        obj3 = obj4;
                        c12093mX1.f52539b = obj3;
                        c12093mX1.f52540c = a31;
                        c12093mX1.f52541d = i4;
                        this.f53292i = c12093mX12;
                        this.f53293j = j2;
                    }
                }
                obj3 = obj5;
                c12093mX1.f52539b = obj3;
                c12093mX1.f52540c = a31;
                c12093mX1.f52541d = i4;
                this.f53292i = c12093mX12;
                this.f53293j = j2;
            } catch (Throwable th6) {
                th = th6;
                m31690s.m8116l(m31690s.f17380c - 1);
                throw th;
            }
        } finally {
            this.f53292i = c12093mX12;
            this.f53293j = j2;
        }
    }

    /* renamed from: d */
    public final void m32752d() {
        C2025ca c2025ca = this.f53287d;
        VW1.m7645e(VW1.f16301a);
        synchronized (VW1.f16303c) {
            VW1.f16308h = AbstractC8207tz.m34811g1((Collection) VW1.f16308h, c2025ca);
        }
        this.f53291h = new WX0(c2025ca, 18);
    }
}
