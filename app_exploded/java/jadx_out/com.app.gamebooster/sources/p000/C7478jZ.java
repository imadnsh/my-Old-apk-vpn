package p000;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.EitherOfFour;
import kotlin.Pair;

/* renamed from: jZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7478jZ extends AbstractC13348u91 {

    /* renamed from: a */
    public final InterfaceC14176zF0 f50097a;

    /* renamed from: b */
    public final InterfaceC14176zF0 f50098b;

    /* renamed from: c */
    public final InterfaceC14176zF0 f50099c;

    /* renamed from: d */
    public final InterfaceC14176zF0 f50100d;

    /* renamed from: e */
    public final InterfaceC11955lg2 f50101e;

    /* renamed from: f */
    public final InterfaceC11955lg2 f50102f;

    /* renamed from: g */
    public final InterfaceC11955lg2 f50103g;

    /* renamed from: h */
    public final InterfaceC11955lg2 f50104h;

    /* renamed from: i */
    public final ExpectedType f50105i;

    /* renamed from: j */
    public final ExpectedType f50106j;

    /* renamed from: k */
    public final ExpectedType f50107k;

    /* renamed from: l */
    public final ExpectedType f50108l;

    public C7478jZ(C12446og2 c12446og2, InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "eitherType");
        GF0 gf0 = (GF0) AbstractC8207tz.m34798T0(0, interfaceC14176zF0.mo493j());
        InterfaceC14176zF0 interfaceC14176zF02 = gf0 != null ? gf0.f4865b : null;
        if (interfaceC14176zF02 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f50097a = interfaceC14176zF02;
        GF0 gf02 = (GF0) AbstractC8207tz.m34798T0(1, interfaceC14176zF0.mo493j());
        InterfaceC14176zF0 interfaceC14176zF03 = gf02 != null ? gf02.f4865b : null;
        if (interfaceC14176zF03 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f50098b = interfaceC14176zF03;
        GF0 gf03 = (GF0) AbstractC8207tz.m34798T0(2, interfaceC14176zF0.mo493j());
        InterfaceC14176zF0 interfaceC14176zF04 = gf03 != null ? gf03.f4865b : null;
        if (interfaceC14176zF04 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f50099c = interfaceC14176zF04;
        GF0 gf04 = (GF0) AbstractC8207tz.m34798T0(3, interfaceC14176zF0.mo493j());
        InterfaceC14176zF0 interfaceC14176zF05 = gf04 != null ? gf04.f4865b : null;
        if (interfaceC14176zF05 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f50100d = interfaceC14176zF05;
        InterfaceC11955lg2 mo32512a = c12446og2.mo32512a(interfaceC14176zF02);
        this.f50101e = mo32512a;
        InterfaceC11955lg2 mo32512a2 = c12446og2.mo32512a(interfaceC14176zF03);
        this.f50102f = mo32512a2;
        InterfaceC11955lg2 mo32512a3 = c12446og2.mo32512a(interfaceC14176zF04);
        this.f50103g = mo32512a3;
        InterfaceC11955lg2 mo32512a4 = c12446og2.mo32512a(interfaceC14176zF05);
        this.f50104h = mo32512a4;
        this.f50105i = mo32512a.mo58c();
        this.f50106j = mo32512a2.mo58c();
        this.f50107k = mo32512a3.mo58c();
        this.f50108l = mo32512a4.mo58c();
    }

    @Override // p000.AbstractC13348u91, p000.InterfaceC11955lg2
    /* renamed from: b */
    public final boolean mo57b() {
        return false;
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        return C10987fk0.m29550X(this.f50105i, this.f50106j, this.f50107k, this.f50108l);
    }

    @Override // p000.AbstractC13348u91
    /* renamed from: d */
    public final Object mo179d(Object obj, C6709hg c6709hg, boolean z) {
        InterfaceC14176zF0 interfaceC14176zF0 = this.f50097a;
        InterfaceC14176zF0 interfaceC14176zF02 = this.f50098b;
        InterfaceC14176zF0 interfaceC14176zF03 = this.f50099c;
        InterfaceC14176zF0 interfaceC14176zF04 = this.f50100d;
        return new EitherOfFour(obj, AbstractC8207tz.m34826v1(AbstractC12776qh2.m33636f(obj, c6709hg, Uv2.m7484S(new Pair(this.f50105i, this.f50101e), new Pair(this.f50106j, this.f50102f), new Pair(this.f50107k, this.f50103g), new Pair(this.f50108l, this.f50104h)), Uv2.m7484S(interfaceC14176zF0, interfaceC14176zF02, interfaceC14176zF03, interfaceC14176zF04))), Uv2.m7484S(interfaceC14176zF0, interfaceC14176zF02, interfaceC14176zF03, interfaceC14176zF04));
    }
}
