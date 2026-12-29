package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: eN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10768eN0 {

    /* renamed from: A */
    public final C9433Ol1 f44045A;

    /* renamed from: B */
    public final C9433Ol1 f44046B;

    /* renamed from: a */
    public C13995y72 f44047a;

    /* renamed from: b */
    public final ND1 f44048b;

    /* renamed from: c */
    public final InterfaceC13400uX1 f44049c;

    /* renamed from: d */
    public final C11197gz2 f44050d;

    /* renamed from: e */
    public R82 f44051e;

    /* renamed from: f */
    public final C9433Ol1 f44052f;

    /* renamed from: g */
    public final C9433Ol1 f44053g;

    /* renamed from: h */
    public YI0 f44054h;

    /* renamed from: i */
    public final C9433Ol1 f44055i;

    /* renamed from: j */
    public C8380wd f44056j;

    /* renamed from: k */
    public final C9433Ol1 f44057k;

    /* renamed from: l */
    public final C9433Ol1 f44058l;

    /* renamed from: m */
    public final C9433Ol1 f44059m;

    /* renamed from: n */
    public final C9433Ol1 f44060n;

    /* renamed from: o */
    public final C9433Ol1 f44061o;

    /* renamed from: p */
    public boolean f44062p;

    /* renamed from: q */
    public final C9433Ol1 f44063q;

    /* renamed from: r */
    public final C10264bG0 f44064r;

    /* renamed from: s */
    public final C9433Ol1 f44065s;

    /* renamed from: t */
    public final C9433Ol1 f44066t;

    /* renamed from: u */
    public Function1 f44067u;

    /* renamed from: v */
    public final C7459jG f44068v;

    /* renamed from: w */
    public final C7459jG f44069w;

    /* renamed from: x */
    public final C7459jG f44070x;

    /* renamed from: y */
    public final C1760aa f44071y;

    /* renamed from: z */
    public long f44072z;

    public C10768eN0(C13995y72 c13995y72, ND1 nd1, InterfaceC13400uX1 interfaceC13400uX1) {
        this.f44047a = c13995y72;
        this.f44048b = nd1;
        this.f44049c = interfaceC13400uX1;
        C11197gz2 c11197gz2 = new C11197gz2(12, (char) 0);
        C8380wd c8380wd = AbstractC8449xd.f60474a;
        long j = C13512v92.f58875b;
        B82 b82 = new B82(c8380wd, j, (C13512v92) null);
        c11197gz2.f45979b = b82;
        c11197gz2.f45980c = new C1970bj(c8380wd, b82.f883b);
        this.f44050d = c11197gz2;
        Boolean bool = Boolean.FALSE;
        this.f44052f = AbstractC11621je0.m31648I(bool);
        this.f44053g = AbstractC11621je0.m31648I(new C0432GV(0));
        this.f44055i = AbstractC11621je0.m31648I(null);
        this.f44057k = AbstractC11621je0.m31648I(EnumC12453oj0.f54236a);
        this.f44058l = AbstractC11621je0.m31648I(bool);
        this.f44059m = AbstractC11621je0.m31648I(bool);
        this.f44060n = AbstractC11621je0.m31648I(bool);
        this.f44061o = AbstractC11621je0.m31648I(bool);
        this.f44062p = true;
        this.f44063q = AbstractC11621je0.m31648I(Boolean.TRUE);
        this.f44064r = new C10264bG0(interfaceC13400uX1);
        this.f44065s = AbstractC11621je0.m31648I(bool);
        this.f44066t = AbstractC11621je0.m31648I(bool);
        this.f44067u = new SB0(9);
        this.f44068v = new C7459jG(this, 2);
        this.f44069w = new C7459jG(this, 3);
        this.f44070x = new C7459jG(this, 4);
        this.f44071y = H02.m2933e();
        this.f44072z = C8604zz.f62154g;
        this.f44045A = AbstractC11621je0.m31648I(new C13512v92(j));
        this.f44046B = AbstractC11621je0.m31648I(new C13512v92(j));
    }

    /* renamed from: a */
    public final EnumC12453oj0 m29103a() {
        return (EnumC12453oj0) this.f44057k.getValue();
    }

    /* renamed from: b */
    public final boolean m29104b() {
        return ((Boolean) this.f44052f.getValue()).booleanValue();
    }

    /* renamed from: c */
    public final YI0 m29105c() {
        YI0 yi0 = this.f44054h;
        if (yi0 == null || !yi0.mo8553k()) {
            return null;
        }
        return yi0;
    }

    /* renamed from: d */
    public final C10901f92 m29106d() {
        return (C10901f92) this.f44055i.getValue();
    }

    /* renamed from: e */
    public final void m29107e(long j) {
        this.f44046B.setValue(new C13512v92(j));
    }

    /* renamed from: f */
    public final void m29108f(long j) {
        this.f44045A.setValue(new C13512v92(j));
    }
}
