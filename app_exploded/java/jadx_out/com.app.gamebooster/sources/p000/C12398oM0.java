package p000;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: oM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12398oM0 implements InterfaceC12420oX0 {

    /* renamed from: a */
    public final C12562pM0 f53931a;

    /* renamed from: b */
    public final int f53932b;

    /* renamed from: c */
    public final boolean f53933c;

    /* renamed from: d */
    public final float f53934d;

    /* renamed from: e */
    public final InterfaceC12420oX0 f53935e;

    /* renamed from: f */
    public final float f53936f;

    /* renamed from: g */
    public final boolean f53937g;

    /* renamed from: h */
    public final InterfaceC1218SG f53938h;

    /* renamed from: i */
    public final InterfaceC2015cR f53939i;

    /* renamed from: j */
    public final long f53940j;

    /* renamed from: k */
    public final Object f53941k;

    /* renamed from: l */
    public final int f53942l;

    /* renamed from: m */
    public final int f53943m;

    /* renamed from: n */
    public final int f53944n;

    /* renamed from: o */
    public final EnumC8937Fg1 f53945o;

    /* renamed from: p */
    public final int f53946p;

    /* renamed from: q */
    public final int f53947q;

    public C12398oM0(C12562pM0 c12562pM0, int i, boolean z, float f, InterfaceC12420oX0 interfaceC12420oX0, float f2, boolean z2, InterfaceC1218SG interfaceC1218SG, InterfaceC2015cR interfaceC2015cR, long j, List list, int i2, int i3, int i4, EnumC8937Fg1 enumC8937Fg1, int i5, int i6) {
        this.f53931a = c12562pM0;
        this.f53932b = i;
        this.f53933c = z;
        this.f53934d = f;
        this.f53935e = interfaceC12420oX0;
        this.f53936f = f2;
        this.f53937g = z2;
        this.f53938h = interfaceC1218SG;
        this.f53939i = interfaceC2015cR;
        this.f53940j = j;
        this.f53941k = list;
        this.f53942l = i2;
        this.f53943m = i3;
        this.f53944n = i4;
        this.f53945o = enumC8937Fg1;
        this.f53946p = i5;
        this.f53947q = i6;
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: a */
    public final Map mo510a() {
        return this.f53935e.mo510a();
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: b */
    public final void mo511b() {
        this.f53935e.mo511b();
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: c */
    public final Function1 mo512c() {
        return this.f53935e.mo512c();
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: d */
    public final C12398oM0 m32963d(int i, boolean z) {
        C12562pM0 c12562pM0;
        if (this.f53937g) {
            return null;
        }
        ?? r15 = this.f53941k;
        if (r15.isEmpty() || (c12562pM0 = this.f53931a) == null) {
            return null;
        }
        int i2 = c12562pM0.f54758n;
        int i3 = this.f53932b - i;
        if (i3 < 0 || i3 >= i2) {
            return null;
        }
        C12562pM0 c12562pM02 = (C12562pM0) AbstractC8207tz.m34795Q0(r15);
        C12562pM0 c12562pM03 = (C12562pM0) AbstractC8207tz.m34804Z0(r15);
        if (c12562pM02.f54760p || c12562pM03.f54760p) {
            return null;
        }
        int i4 = this.f53943m;
        int i5 = this.f53942l;
        if (i < 0) {
            if (Math.min((c12562pM02.f54756l + c12562pM02.f54758n) - i5, (c12562pM03.f54756l + c12562pM03.f54758n) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - c12562pM02.f54756l, i4 - c12562pM03.f54756l) <= i) {
            return null;
        }
        int size = ((Collection) r15).size();
        for (int i6 = 0; i6 < size; i6++) {
            C12562pM0 c12562pM04 = (C12562pM0) r15.get(i6);
            boolean z2 = c12562pM04.f54747c;
            int[] iArr = c12562pM04.f54762r;
            if (!c12562pM04.f54760p) {
                c12562pM04.f54756l += i;
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    int i8 = i7 & 1;
                    if ((z2 && i8 != 0) || (!z2 && i8 == 0)) {
                        iArr[i7] = iArr[i7] + i;
                    }
                }
                if (z) {
                    int size2 = c12562pM04.f54746b.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        c12562pM04.f54755k.m516c(i9, c12562pM04.f54753i);
                    }
                }
            }
        }
        return new C12398oM0(this.f53931a, i3, this.f53933c || i > 0, i, this.f53935e, this.f53936f, this.f53937g, this.f53938h, this.f53939i, this.f53940j, r15, this.f53942l, this.f53943m, this.f53944n, this.f53945o, this.f53946p, this.f53947q);
    }

    /* renamed from: e */
    public final long m32964e() {
        InterfaceC12420oX0 interfaceC12420oX0 = this.f53935e;
        return (interfaceC12420oX0.getWidth() << 32) | (interfaceC12420oX0.getHeight() & 4294967295L);
    }

    @Override // p000.InterfaceC12420oX0
    public final int getHeight() {
        return this.f53935e.getHeight();
    }

    @Override // p000.InterfaceC12420oX0
    public final int getWidth() {
        return this.f53935e.getWidth();
    }
}
