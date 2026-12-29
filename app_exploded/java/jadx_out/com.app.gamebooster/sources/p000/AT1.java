package p000;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.sharedobjects.SharedRef;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AT1 extends AbstractC13348u91 {

    /* renamed from: a */
    public final InterfaceC14176zF0 f224a;

    /* renamed from: b */
    public final C1712Zr f225b;

    /* renamed from: c */
    public final C13497v42 f226c;

    public AT1(InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "type");
        this.f224a = interfaceC14176zF0;
        this.f225b = new C1712Zr(1);
        this.f226c = AbstractC13019s81.m34078U(new KN1(this, 4));
    }

    @Override // p000.AbstractC13348u91, p000.InterfaceC11955lg2
    /* renamed from: b */
    public final boolean mo57b() {
        this.f225b.getClass();
        return false;
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        return this.f225b.mo58c();
    }

    @Override // p000.AbstractC13348u91
    /* renamed from: d */
    public final Object mo179d(Object obj, C6709hg c6709hg, boolean z) {
        return (SharedRef) this.f225b.mo179d(obj, c6709hg, z);
    }
}
