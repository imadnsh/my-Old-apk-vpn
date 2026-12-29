package p000;

/* renamed from: yf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14072yf1 extends S80 {

    /* renamed from: d */
    public static final C14072yf1 f61322d = new C14072yf1(0, 3, 1);

    @Override // p000.S80
    /* renamed from: c */
    public final void mo263c(C0997Ow c0997Ow, InterfaceC8521yh interfaceC8521yh, C11602jW1 c11602jW1, C13366uG1 c13366uG1, InterfaceC9691Tf1 interfaceC9691Tf1) {
        C9568Qz0 c9568Qz0;
        C11113gW1 c11113gW1 = (C11113gW1) c0997Ow.m5449f(1);
        C1009P7 c1009p7 = (C1009P7) c0997Ow.m5449f(0);
        B80 b80 = (B80) c0997Ow.m5449f(2);
        C11602jW1 m29792f = c11113gW1.m29792f();
        if (interfaceC9691Tf1 != null) {
            try {
                c9568Qz0 = new C9568Qz0(interfaceC9691Tf1, c11602jW1);
            } catch (Throwable th) {
                m29792f.m31566e(false);
                throw th;
            }
        } else {
            c9568Qz0 = null;
        }
        if (!b80.f874g.m31728Y()) {
            AbstractC6613gC.m29747a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        b80.f873f.m31727X(interfaceC8521yh, m29792f, c13366uG1, c9568Qz0);
        m29792f.m31566e(true);
        c11602jW1.m31565d();
        c1009p7.getClass();
        c11602jW1.m31541A(c11113gW1, c11113gW1.m29789a(c1009p7));
        c11602jW1.m31571k();
    }
}
