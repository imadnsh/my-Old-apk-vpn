package p000;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: uG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13366uG1 {

    /* renamed from: a */
    public Set f58316a;

    /* renamed from: b */
    public C0606JC f58317b;

    /* renamed from: c */
    public final X31 f58318c;

    /* renamed from: d */
    public P31 f58319d;

    /* renamed from: e */
    public X31 f58320e;

    /* renamed from: f */
    public final X31 f58321f;

    /* renamed from: g */
    public final X31 f58322g;

    /* renamed from: h */
    public P31 f58323h;

    /* renamed from: i */
    public O31 f58324i;

    /* renamed from: j */
    public ArrayList f58325j;

    /* renamed from: k */
    public P31 f58326k;

    public C13366uG1() {
        X31 x31 = new X31(new C13692wG1[16]);
        this.f58318c = x31;
        P31 p31 = YL1.f18506a;
        this.f58319d = new P31();
        this.f58320e = x31;
        this.f58321f = new X31(new Object[16]);
        this.f58322g = new X31(new InterfaceC13254te0[16]);
    }

    /* renamed from: f */
    public static final boolean m34863f(C13692wG1 c13692wG1, X31 x31) {
        Object[] objArr = x31.f17378a;
        int i = x31.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            InterfaceC13529vG1 interfaceC13529vG1 = ((C13692wG1) objArr[i2]).f59620a;
            if (interfaceC13529vG1 instanceof C9597Rm1) {
                X31 x312 = ((C9597Rm1) interfaceC13529vG1).f13342b;
                if (x312.m8115k(c13692wG1) || m34863f(c13692wG1, x312)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m34864a() {
        this.f58316a = null;
        this.f58317b = null;
        X31 x31 = this.f58318c;
        x31.m8112h();
        this.f58319d.m5520b();
        this.f58320e = x31;
        this.f58321f.m8112h();
        this.f58322g.m8112h();
        this.f58323h = null;
        this.f58324i = null;
        this.f58325j = null;
    }

    /* renamed from: b */
    public final void m34865b() {
        Set set = this.f58316a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                InterfaceC13529vG1 interfaceC13529vG1 = (InterfaceC13529vG1) it.next();
                it.remove();
                interfaceC13529vG1.mo1535d();
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: c */
    public final void m34866c() {
        Set set = this.f58316a;
        if (set == null) {
            return;
        }
        this.f58326k = null;
        X31 x31 = this.f58321f;
        if (x31.f17380c != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                P31 p31 = this.f58323h;
                int i = x31.f17380c;
                while (true) {
                    i--;
                    if (-1 >= i) {
                        break;
                    }
                    Object obj = x31.f17378a[i];
                    try {
                        if (obj instanceof C13692wG1) {
                            InterfaceC13529vG1 interfaceC13529vG1 = ((C13692wG1) obj).f59620a;
                            set.remove(interfaceC13529vG1);
                            interfaceC13529vG1.mo1536f();
                        }
                        if (obj instanceof InterfaceC0476HB) {
                            if (p31 == null || !p31.m5521c(obj)) {
                                ((InterfaceC0476HB) obj).mo3008a();
                            } else {
                                ((InterfaceC0476HB) obj).mo3010f();
                            }
                        }
                    } catch (Throwable th) {
                        C0606JC c0606jc = this.f58317b;
                        if (c0606jc != null) {
                            AbstractC13263th0.m34707a0(th, new C1401V9(8, c0606jc, obj));
                        }
                        throw th;
                    }
                }
            } finally {
            }
        }
        X31 x312 = this.f58318c;
        if (x312.f17380c != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set set2 = this.f58316a;
                if (set2 != null) {
                    Object[] objArr = x312.f17378a;
                    int i2 = x312.f17380c;
                    for (int i3 = 0; i3 < i2; i3++) {
                        C13692wG1 c13692wG1 = (C13692wG1) objArr[i3];
                        InterfaceC13529vG1 interfaceC13529vG12 = c13692wG1.f59620a;
                        set2.remove(interfaceC13529vG12);
                        try {
                            interfaceC13529vG12.mo1534b();
                        } catch (Throwable th2) {
                            C0606JC c0606jc2 = this.f58317b;
                            if (c0606jc2 != null) {
                                AbstractC13263th0.m34707a0(th2, new C1401V9(8, c0606jc2, c13692wG1));
                            }
                            throw th2;
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: d */
    public final void m34867d() {
        X31 x31 = this.f58322g;
        if (x31.f17380c != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = x31.f17378a;
                int i = x31.f17380c;
                for (int i2 = 0; i2 < i; i2++) {
                    ((InterfaceC13254te0) objArr[i2]).invoke();
                }
                x31.m8112h();
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    /* renamed from: e */
    public final void m34868e(C13692wG1 c13692wG1) {
        if (!this.f58319d.m5521c(c13692wG1)) {
            P31 p31 = this.f58326k;
            if (p31 == null || !p31.m5521c(c13692wG1)) {
                this.f58321f.m8107b(c13692wG1);
                return;
            }
            return;
        }
        this.f58319d.m5530l(c13692wG1);
        if (!this.f58320e.m8115k(c13692wG1)) {
            X31 x31 = this.f58318c;
            if (!x31.m8115k(c13692wG1)) {
                m34863f(c13692wG1, x31);
            }
        }
        Set set = this.f58316a;
        if (set == null) {
            return;
        }
        set.add(c13692wG1.f59620a);
    }

    /* renamed from: g */
    public final void m34869g(Set set, C0606JC c0606jc) {
        m34864a();
        this.f58316a = set;
        this.f58317b = c0606jc;
    }
}
