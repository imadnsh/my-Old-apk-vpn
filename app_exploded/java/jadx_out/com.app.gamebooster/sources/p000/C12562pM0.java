package p000;

import java.util.List;
import kotlin.KotlinNothingValueException;

/* renamed from: pM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12562pM0 implements IL0 {

    /* renamed from: a */
    public final int f54745a;

    /* renamed from: b */
    public final List f54746b;

    /* renamed from: c */
    public final boolean f54747c;

    /* renamed from: d */
    public final InterfaceC7587l7 f54748d;

    /* renamed from: e */
    public final InterfaceC7718n7 f54749e;

    /* renamed from: f */
    public final EnumC10270bJ0 f54750f;

    /* renamed from: g */
    public final int f54751g;

    /* renamed from: h */
    public final long f54752h;

    /* renamed from: i */
    public final Object f54753i;

    /* renamed from: j */
    public final Object f54754j;

    /* renamed from: k */
    public final BL0 f54755k;

    /* renamed from: l */
    public int f54756l;

    /* renamed from: m */
    public final int f54757m;

    /* renamed from: n */
    public final int f54758n;

    /* renamed from: o */
    public final int f54759o;

    /* renamed from: p */
    public boolean f54760p;

    /* renamed from: q */
    public int f54761q = Integer.MIN_VALUE;

    /* renamed from: r */
    public final int[] f54762r;

    public C12562pM0(int i, List list, boolean z, InterfaceC7587l7 interfaceC7587l7, InterfaceC7718n7 interfaceC7718n7, EnumC10270bJ0 enumC10270bJ0, int i2, int i3, int i4, long j, Object obj, Object obj2, BL0 bl0, long j2) {
        this.f54745a = i;
        this.f54746b = list;
        this.f54747c = z;
        this.f54748d = interfaceC7587l7;
        this.f54749e = interfaceC7718n7;
        this.f54750f = enumC10270bJ0;
        this.f54751g = i4;
        this.f54752h = j;
        this.f54753i = obj;
        this.f54754j = obj2;
        this.f54755k = bl0;
        int size = list.size();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            AbstractC10837eo1 abstractC10837eo1 = (AbstractC10837eo1) list.get(i7);
            boolean z2 = this.f54747c;
            i5 += z2 ? abstractC10837eo1.f44410b : abstractC10837eo1.f44409a;
            i6 = Math.max(i6, !z2 ? abstractC10837eo1.f44410b : abstractC10837eo1.f44409a);
        }
        this.f54757m = i5;
        int i8 = i5 + this.f54751g;
        this.f54758n = i8 >= 0 ? i8 : 0;
        this.f54759o = i6;
        this.f54762r = new int[this.f54746b.size() * 2];
    }

    /* renamed from: a */
    public final void m33215a(AbstractC10674do1 abstractC10674do1) {
        if (this.f54761q == Integer.MIN_VALUE) {
            AbstractC13634vw0.m35244a("position() should be called first");
        }
        List list = this.f54746b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC10837eo1 abstractC10837eo1 = (AbstractC10837eo1) list.get(i);
            boolean z = this.f54747c;
            if (z) {
                int i2 = abstractC10837eo1.f44410b;
            } else {
                int i3 = abstractC10837eo1.f44409a;
            }
            long mo3527k = mo3527k(i);
            this.f54755k.m516c(i, this.f54753i);
            long m36234c = C14125yx0.m36234c(mo3527k, this.f54752h);
            if (z) {
                AbstractC10674do1.m28917x(abstractC10674do1, abstractC10837eo1, m36234c);
            } else {
                AbstractC10674do1.m28915v(abstractC10674do1, abstractC10837eo1, m36234c);
            }
        }
    }

    /* renamed from: b */
    public final void m33216b(int i, int i2, int i3) {
        int i4;
        this.f54756l = i;
        boolean z = this.f54747c;
        this.f54761q = z ? i3 : i2;
        List list = this.f54746b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC10837eo1 abstractC10837eo1 = (AbstractC10837eo1) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.f54762r;
            if (z) {
                InterfaceC7587l7 interfaceC7587l7 = this.f54748d;
                if (interfaceC7587l7 == null) {
                    AbstractC13634vw0.m35245b("null horizontalAlignment when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                iArr[i6] = interfaceC7587l7.mo849a(abstractC10837eo1.f44409a, i2, this.f54750f);
                iArr[i6 + 1] = i;
                i4 = abstractC10837eo1.f44410b;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                InterfaceC7718n7 interfaceC7718n7 = this.f54749e;
                if (interfaceC7718n7 == null) {
                    AbstractC13634vw0.m35245b("null verticalAlignment when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                iArr[i7] = ((C0184Cn) interfaceC7718n7).m1393a(abstractC10837eo1.f44410b, i3);
                i4 = abstractC10837eo1.f44409a;
            }
            i += i4;
        }
    }

    @Override // p000.IL0
    /* renamed from: c */
    public final int mo3519c() {
        return 1;
    }

    @Override // p000.IL0
    /* renamed from: d */
    public final int mo3520d() {
        return this.f54746b.size();
    }

    @Override // p000.IL0
    /* renamed from: e */
    public final boolean mo3521e() {
        return this.f54760p;
    }

    @Override // p000.IL0
    /* renamed from: f */
    public final boolean mo3522f() {
        return this.f54747c;
    }

    @Override // p000.IL0
    /* renamed from: g */
    public final int mo3523g() {
        return this.f54758n;
    }

    @Override // p000.IL0
    public final int getIndex() {
        return this.f54745a;
    }

    @Override // p000.IL0
    public final Object getKey() {
        return this.f54753i;
    }

    @Override // p000.IL0
    /* renamed from: h */
    public final Object mo3524h(int i) {
        return ((AbstractC10837eo1) this.f54746b.get(i)).mo3081t();
    }

    @Override // p000.IL0
    /* renamed from: i */
    public final void mo3525i() {
        this.f54760p = true;
    }

    @Override // p000.IL0
    /* renamed from: j */
    public final void mo3526j(int i, int i2, int i3) {
        m33216b(i, i2, i3);
    }

    @Override // p000.IL0
    /* renamed from: k */
    public final long mo3527k(int i) {
        if (i == 0 && this.f54746b.size() == 0) {
            if (this.f54747c) {
                return (4294967295L & this.f54756l) | (0 << 32);
            }
            return (4294967295L & 0) | (this.f54756l << 32);
        }
        int[] iArr = this.f54762r;
        return (4294967295L & iArr[r7 + 1]) | (iArr[i * 2] << 32);
    }

    @Override // p000.IL0
    /* renamed from: l */
    public final int mo3528l() {
        return 0;
    }
}
