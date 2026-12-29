package p000;

import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DH1 extends AbstractC0695KQ {

    /* renamed from: c */
    public final boolean f2554c;

    /* renamed from: d */
    public final InterfaceC9498Pr0 f2555d;

    /* renamed from: e */
    public final InterfaceC13623vs1 f2556e;

    /* renamed from: f */
    public boolean f2557f;

    /* renamed from: g */
    public final C11068gB0 f2558g;

    /* renamed from: h */
    public final /* synthetic */ EH1 f2559h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DH1(EH1 eh1, AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1, boolean z, InterfaceC9498Pr0 interfaceC9498Pr0) {
        super(abstractC7491jm);
        this.f2559h = eh1;
        this.f2557f = false;
        this.f2556e = interfaceC13623vs1;
        C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
        c0249Dm.f2887a.getClass();
        this.f2554c = z;
        this.f2555d = interfaceC9498Pr0;
        this.f2558g = new C11068gB0(eh1.f3270a, new Q71(this));
        c0249Dm.m1589a(new C8784Cl0(this, false, abstractC7491jm, 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x008b  */
    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo224h(int r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.DH1.mo224h(int, java.lang.Object):void");
    }

    /* renamed from: m */
    public final C13133ss0 m1484m(F00 f00, FH1 fh1, C13996y80 c13996y80, String str) {
        String str2;
        long j;
        InterfaceC13623vs1 interfaceC13623vs1 = this.f2556e;
        if (!((C0249Dm) interfaceC13623vs1).f2889c.mo3616j(interfaceC13623vs1, "ResizeAndRotateProducer")) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f00.m2053H();
        sb.append(f00.f3897e);
        sb.append("x");
        f00.m2053H();
        sb.append(f00.f3898f);
        String sb2 = sb.toString();
        if (fh1 != null) {
            str2 = fh1.f4131a + "x" + fh1.f4132b;
        } else {
            str2 = "Unspecified";
        }
        HashMap hashMap = new HashMap();
        f00.m2053H();
        hashMap.put("Image format", String.valueOf(f00.f3894b));
        hashMap.put("Original size", sb2);
        hashMap.put("Requested size", str2);
        C11068gB0 c11068gB0 = this.f2558g;
        synchronized (c11068gB0) {
            j = c11068gB0.f45424i - c11068gB0.f45423h;
        }
        hashMap.put("queueTime", String.valueOf(j));
        hashMap.put("Transcoder id", str);
        hashMap.put("Transcoding result", String.valueOf(c13996y80));
        return new C13133ss0(hashMap);
    }
}
