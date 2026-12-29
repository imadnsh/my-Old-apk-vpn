package p000;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.EitherOfThree;
import java.util.List;
import kotlin.Pair;

/* renamed from: kZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7543kZ extends AbstractC13348u91 {

    /* renamed from: a */
    public final InterfaceC14176zF0 f50978a;

    /* renamed from: b */
    public final InterfaceC14176zF0 f50979b;

    /* renamed from: c */
    public final InterfaceC14176zF0 f50980c;

    /* renamed from: d */
    public final InterfaceC11955lg2 f50981d;

    /* renamed from: e */
    public final InterfaceC11955lg2 f50982e;

    /* renamed from: f */
    public final InterfaceC11955lg2 f50983f;

    /* renamed from: g */
    public final ExpectedType f50984g;

    /* renamed from: h */
    public final ExpectedType f50985h;

    /* renamed from: i */
    public final ExpectedType f50986i;

    public C7543kZ(C12446og2 c12446og2, InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "eitherType");
        GF0 gf0 = (GF0) AbstractC8207tz.m34798T0(0, interfaceC14176zF0.mo493j());
        InterfaceC14176zF0 interfaceC14176zF02 = gf0 != null ? gf0.f4865b : null;
        if (interfaceC14176zF02 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f50978a = interfaceC14176zF02;
        GF0 gf02 = (GF0) AbstractC8207tz.m34798T0(1, interfaceC14176zF0.mo493j());
        InterfaceC14176zF0 interfaceC14176zF03 = gf02 != null ? gf02.f4865b : null;
        if (interfaceC14176zF03 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f50979b = interfaceC14176zF03;
        GF0 gf03 = (GF0) AbstractC8207tz.m34798T0(2, interfaceC14176zF0.mo493j());
        InterfaceC14176zF0 interfaceC14176zF04 = gf03 != null ? gf03.f4865b : null;
        if (interfaceC14176zF04 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f50980c = interfaceC14176zF04;
        InterfaceC11955lg2 mo32512a = c12446og2.mo32512a(interfaceC14176zF02);
        this.f50981d = mo32512a;
        InterfaceC11955lg2 mo32512a2 = c12446og2.mo32512a(interfaceC14176zF03);
        this.f50982e = mo32512a2;
        InterfaceC11955lg2 mo32512a3 = c12446og2.mo32512a(interfaceC14176zF04);
        this.f50983f = mo32512a3;
        this.f50984g = mo32512a.mo58c();
        this.f50985h = mo32512a2.mo58c();
        this.f50986i = mo32512a3.mo58c();
    }

    @Override // p000.AbstractC13348u91, p000.InterfaceC11955lg2
    /* renamed from: b */
    public final boolean mo57b() {
        return false;
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        return C10987fk0.m29550X(this.f50984g, this.f50985h, this.f50986i);
    }

    @Override // p000.AbstractC13348u91
    /* renamed from: d */
    public final Object mo179d(Object obj, C6709hg c6709hg, boolean z) {
        List m7484S = Uv2.m7484S(this.f50978a, this.f50979b, this.f50980c);
        return new EitherOfThree(obj, AbstractC8207tz.m34826v1(AbstractC12776qh2.m33636f(obj, c6709hg, Uv2.m7484S(new Pair(this.f50984g, this.f50981d), new Pair(this.f50985h, this.f50982e), new Pair(this.f50986i, this.f50983f)), m7484S)), m7484S);
    }
}
