package p000;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.Either;
import java.util.List;
import kotlin.Pair;

/* renamed from: lZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7617lZ extends AbstractC13348u91 {

    /* renamed from: a */
    public final InterfaceC14176zF0 f51639a;

    /* renamed from: b */
    public final InterfaceC14176zF0 f51640b;

    /* renamed from: c */
    public final InterfaceC11955lg2 f51641c;

    /* renamed from: d */
    public final InterfaceC11955lg2 f51642d;

    /* renamed from: e */
    public final ExpectedType f51643e;

    /* renamed from: f */
    public final ExpectedType f51644f;

    public C7617lZ(C12446og2 c12446og2, InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "eitherType");
        GF0 gf0 = (GF0) AbstractC8207tz.m34798T0(0, interfaceC14176zF0.mo493j());
        InterfaceC14176zF0 interfaceC14176zF02 = gf0 != null ? gf0.f4865b : null;
        if (interfaceC14176zF02 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f51639a = interfaceC14176zF02;
        GF0 gf02 = (GF0) AbstractC8207tz.m34798T0(1, interfaceC14176zF0.mo493j());
        InterfaceC14176zF0 interfaceC14176zF03 = gf02 != null ? gf02.f4865b : null;
        if (interfaceC14176zF03 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f51640b = interfaceC14176zF03;
        InterfaceC11955lg2 mo32512a = c12446og2.mo32512a(interfaceC14176zF02);
        this.f51641c = mo32512a;
        InterfaceC11955lg2 mo32512a2 = c12446og2.mo32512a(interfaceC14176zF03);
        this.f51642d = mo32512a2;
        this.f51643e = mo32512a.mo58c();
        this.f51644f = mo32512a2.mo58c();
    }

    @Override // p000.AbstractC13348u91, p000.InterfaceC11955lg2
    /* renamed from: b */
    public final boolean mo57b() {
        return false;
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        return C10987fk0.m29550X(this.f51643e, this.f51644f);
    }

    @Override // p000.AbstractC13348u91
    /* renamed from: d */
    public final Object mo179d(Object obj, C6709hg c6709hg, boolean z) {
        List m7484S = Uv2.m7484S(this.f51639a, this.f51640b);
        return new Either(obj, AbstractC8207tz.m34826v1(AbstractC12776qh2.m33636f(obj, c6709hg, Uv2.m7484S(new Pair(this.f51643e, this.f51641c), new Pair(this.f51644f, this.f51642d)), m7484S)), m7484S);
    }
}
