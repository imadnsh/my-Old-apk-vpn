package com.vungle.ads.internal.signals;

import com.vungle.ads.internal.model.C6027d4;
import java.util.List;
import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.signals.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6260a implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6260a f42533a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42534b;

    static {
        C6260a c6260a = new C6260a();
        f42533a = c6260a;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.signals.SessionData", c6260a, 12);
        c9009Gp1.m2796k("103", false);
        c9009Gp1.m2796k("101", true);
        c9009Gp1.m2796k("100", true);
        c9009Gp1.m2796k("106", true);
        c9009Gp1.m2796k("102", true);
        c9009Gp1.m2796k("104", true);
        c9009Gp1.m2796k("105", true);
        c9009Gp1.m2796k("112", true);
        c9009Gp1.m2796k("113", true);
        c9009Gp1.m2796k("114", true);
        c9009Gp1.m2796k("115", true);
        c9009Gp1.m2796k("116", true);
        f42534b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C1372Uh c1372Uh = new C1372Uh(C6270k.f42564a, 0);
        C1372Uh c1372Uh2 = new C1372Uh(C6027d4.f41976a, 0);
        C8916Ex0 c8916Ex0 = C8916Ex0.f3867a;
        QT0 qt0 = QT0.f12489a;
        return new InterfaceC14014yF0[]{c8916Ex0, C13488v12.f58779a, qt0, c1372Uh, qt0, c8916Ex0, c1372Uh2, c8916Ex0, c8916Ex0, c8916Ex0, c8916Ex0, c8916Ex0};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42534b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        String str = null;
        long j = 0;
        long j2 = 0;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        Object obj2 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            switch (mo4084x) {
                case -1:
                    z = false;
                    break;
                case 0:
                    i2 = mo2187c.mo2197l(c9009Gp1, 0);
                    i |= 1;
                    break;
                case 1:
                    str = mo2187c.mo2194i(c9009Gp1, 1);
                    i |= 2;
                    break;
                case 2:
                    j = mo2187c.mo2202r(c9009Gp1, 2);
                    i |= 4;
                    break;
                case 3:
                    obj2 = mo2187c.mo2209z(c9009Gp1, 3, new C1372Uh(C6270k.f42564a, 0), obj2);
                    i |= 8;
                    break;
                case 4:
                    j2 = mo2187c.mo2202r(c9009Gp1, 4);
                    i |= 16;
                    break;
                case 5:
                    i3 = mo2187c.mo2197l(c9009Gp1, 5);
                    i |= 32;
                    break;
                case 6:
                    obj = mo2187c.mo2209z(c9009Gp1, 6, new C1372Uh(C6027d4.f41976a, 0), obj);
                    i |= 64;
                    break;
                case 7:
                    i4 = mo2187c.mo2197l(c9009Gp1, 7);
                    i |= 128;
                    break;
                case 8:
                    i5 = mo2187c.mo2197l(c9009Gp1, 8);
                    i |= 256;
                    break;
                case 9:
                    i6 = mo2187c.mo2197l(c9009Gp1, 9);
                    i |= 512;
                    break;
                case 10:
                    i7 = mo2187c.mo2197l(c9009Gp1, 10);
                    i |= 1024;
                    break;
                case 11:
                    i8 = mo2187c.mo2197l(c9009Gp1, 11);
                    i |= 2048;
                    break;
                default:
                    throw new UnknownFieldException(mo4084x);
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6262c(i, i2, str, j, (List) obj2, j2, i3, (List) obj, i4, i5, i6, i7, i8);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42534b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6262c c6262c = (C6262c) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6262c, "value");
        C9009Gp1 c9009Gp1 = f42534b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6262c.m28331a(c6262c, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
