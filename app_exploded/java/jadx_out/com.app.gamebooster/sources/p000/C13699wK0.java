package p000;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: wK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13699wK0 implements InterfaceC12420oX0 {

    /* renamed from: a */
    public final C14024yK0 f59646a;

    /* renamed from: b */
    public final int f59647b;

    /* renamed from: c */
    public final boolean f59648c;

    /* renamed from: d */
    public final float f59649d;

    /* renamed from: e */
    public final InterfaceC12420oX0 f59650e;

    /* renamed from: f */
    public final float f59651f;

    /* renamed from: g */
    public final boolean f59652g;

    /* renamed from: h */
    public final InterfaceC1218SG f59653h;

    /* renamed from: i */
    public final InterfaceC2015cR f59654i;

    /* renamed from: j */
    public final int f59655j;

    /* renamed from: k */
    public final Function1 f59656k;

    /* renamed from: l */
    public final Function1 f59657l;

    /* renamed from: m */
    public final Object f59658m;

    /* renamed from: n */
    public final int f59659n;

    /* renamed from: o */
    public final int f59660o;

    /* renamed from: p */
    public final int f59661p;

    /* renamed from: q */
    public final EnumC8937Fg1 f59662q;

    /* renamed from: r */
    public final int f59663r;

    /* renamed from: s */
    public final int f59664s;

    public C13699wK0(C14024yK0 c14024yK0, int i, boolean z, float f, InterfaceC12420oX0 interfaceC12420oX0, float f2, boolean z2, InterfaceC1218SG interfaceC1218SG, InterfaceC2015cR interfaceC2015cR, int i2, Function1 function1, Function1 function12, List list, int i3, int i4, int i5, EnumC8937Fg1 enumC8937Fg1, int i6, int i7) {
        this.f59646a = c14024yK0;
        this.f59647b = i;
        this.f59648c = z;
        this.f59649d = f;
        this.f59650e = interfaceC12420oX0;
        this.f59651f = f2;
        this.f59652g = z2;
        this.f59653h = interfaceC1218SG;
        this.f59654i = interfaceC2015cR;
        this.f59655j = i2;
        this.f59656k = function1;
        this.f59657l = function12;
        this.f59658m = list;
        this.f59659n = i3;
        this.f59660o = i4;
        this.f59661p = i5;
        this.f59662q = enumC8937Fg1;
        this.f59663r = i6;
        this.f59664s = i7;
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: a */
    public final Map mo510a() {
        return this.f59650e.mo510a();
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: b */
    public final void mo511b() {
        this.f59650e.mo511b();
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: c */
    public final Function1 mo512c() {
        return this.f59650e.mo512c();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: d */
    public final C13699wK0 m35349d(int i, boolean z) {
        C14024yK0 c14024yK0;
        int i2;
        if (this.f59652g) {
            return null;
        }
        ?? r2 = this.f59658m;
        if (r2.isEmpty() || (c14024yK0 = this.f59646a) == null) {
            return null;
        }
        int i3 = c14024yK0.f61035g;
        int i4 = this.f59647b - i;
        if (i4 < 0 || i4 >= i3) {
            return null;
        }
        C13862xK0 c13862xK0 = (C13862xK0) AbstractC8207tz.m34795Q0(r2);
        C13862xK0 c13862xK02 = (C13862xK0) AbstractC8207tz.m34804Z0(r2);
        if (c13862xK0.f60296r || c13862xK02.f60296r) {
            return null;
        }
        int i5 = this.f59660o;
        int i6 = this.f59659n;
        EnumC8937Fg1 enumC8937Fg1 = this.f59662q;
        if (i < 0) {
            if (Math.min((U51.m7229B(c13862xK0, enumC8937Fg1) + c13862xK0.f60290l) - i6, (U51.m7229B(c13862xK02, enumC8937Fg1) + c13862xK02.f60290l) - i5) <= (-i)) {
                return null;
            }
        } else if (Math.min(i6 - U51.m7229B(c13862xK0, enumC8937Fg1), i5 - U51.m7229B(c13862xK02, enumC8937Fg1)) <= i) {
            return null;
        }
        int size = ((Collection) r2).size();
        int i7 = 0;
        while (i7 < size) {
            C13862xK0 c13862xK03 = (C13862xK0) r2.get(i7);
            c13862xK03.getClass();
            if (c13862xK03.f60296r) {
                i2 = i4;
            } else {
                long j = c13862xK03.f60293o;
                i2 = i4;
                c13862xK03.f60293o = (((int) (j >> 32)) << 32) | ((((int) (j & 4294967295L)) + i) & 4294967295L);
                if (z) {
                    int size2 = c13862xK03.f60283e.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        c13862xK03.f60286h.m516c(i8, c13862xK03.f60280b);
                    }
                }
            }
            i7++;
            i4 = i2;
        }
        return new C13699wK0(this.f59646a, i4, this.f59648c || i > 0, i, this.f59650e, this.f59651f, this.f59652g, this.f59653h, this.f59654i, this.f59655j, this.f59656k, this.f59657l, r2, this.f59659n, this.f59660o, this.f59661p, enumC8937Fg1, this.f59663r, this.f59664s);
    }

    /* renamed from: e */
    public final long m35350e() {
        InterfaceC12420oX0 interfaceC12420oX0 = this.f59650e;
        return (interfaceC12420oX0.getWidth() << 32) | (interfaceC12420oX0.getHeight() & 4294967295L);
    }

    @Override // p000.InterfaceC12420oX0
    public final int getHeight() {
        return this.f59650e.getHeight();
    }

    @Override // p000.InterfaceC12420oX0
    public final int getWidth() {
        return this.f59650e.getWidth();
    }
}
