package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: sk2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13111sk2 implements InterfaceC0344FG {

    /* renamed from: a */
    public final C13111sk2 f57205a;

    /* renamed from: b */
    public final C0022AK f57206b;

    public C13111sk2(C13111sk2 c13111sk2, C0022AK c0022ak) {
        this.f57205a = c13111sk2;
        this.f57206b = c0022ak;
    }

    /* renamed from: a */
    public final void m34413a(C0022AK c0022ak) {
        if (this.f57206b == c0022ak) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        C13111sk2 c13111sk2 = this.f57205a;
        if (c13111sk2 != null) {
            c13111sk2.m34413a(c0022ak);
        }
    }

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0344FG
    public final InterfaceC0409GG getKey() {
        return Y81.f18286k;
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34154H(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        return AbstractC13032sC2.m34158L(this, interfaceC0481HG);
    }
}
