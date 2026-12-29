package p000;

import java.util.List;

/* renamed from: y72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13995y72 {

    /* renamed from: a */
    public final C8380wd f60920a;

    /* renamed from: b */
    public final F92 f60921b;

    /* renamed from: e */
    public final boolean f60924e;

    /* renamed from: g */
    public final InterfaceC2015cR f60926g;

    /* renamed from: h */
    public final InterfaceC9033Hb0 f60927h;

    /* renamed from: j */
    public C8097sN f60929j;

    /* renamed from: k */
    public EnumC10270bJ0 f60930k;

    /* renamed from: c */
    public final int f60922c = Integer.MAX_VALUE;

    /* renamed from: d */
    public final int f60923d = 1;

    /* renamed from: f */
    public final int f60925f = 1;

    /* renamed from: i */
    public final List f60928i = C12994s00.f56619a;

    public C13995y72(C8380wd c8380wd, F92 f92, boolean z, InterfaceC2015cR interfaceC2015cR, InterfaceC9033Hb0 interfaceC9033Hb0, int i) {
        this.f60920a = c8380wd;
        this.f60921b = f92;
        this.f60924e = z;
        this.f60926g = interfaceC2015cR;
        this.f60927h = interfaceC9033Hb0;
    }

    /* renamed from: a */
    public final void m35988a(EnumC10270bJ0 enumC10270bJ0) {
        C8097sN c8097sN = this.f60929j;
        if (c8097sN == null || enumC10270bJ0 != this.f60930k || c8097sN.mo30075a()) {
            this.f60930k = enumC10270bJ0;
            c8097sN = new C8097sN(this.f60920a, AbstractC11188gw2.m29885S(this.f60921b, enumC10270bJ0), this.f60928i, this.f60926g, this.f60927h);
        }
        this.f60929j = c8097sN;
    }
}
