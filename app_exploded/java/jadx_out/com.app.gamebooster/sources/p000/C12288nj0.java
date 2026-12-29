package p000;

/* renamed from: nj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12288nj0 implements InterfaceC14267zq1 {

    /* renamed from: a */
    public final InterfaceC7869p7 f53406a;

    /* renamed from: b */
    public final InterfaceC13741wd1 f53407b;

    /* renamed from: c */
    public long f53408c = 0;

    public C12288nj0(InterfaceC7869p7 interfaceC7869p7, InterfaceC13741wd1 interfaceC13741wd1) {
        this.f53406a = interfaceC7869p7;
        this.f53407b = interfaceC13741wd1;
    }

    @Override // p000.InterfaceC14267zq1
    /* renamed from: l */
    public final long mo3985l(C8808Cx0 c8808Cx0, long j, EnumC10270bJ0 enumC10270bJ0, long j2) {
        long mo33518a = this.f53407b.mo33518a();
        if ((9223372034707292159L & mo33518a) == 9205357640488583168L) {
            mo33518a = this.f53408c;
        }
        this.f53408c = mo33518a;
        return C14125yx0.m36234c(C14125yx0.m36234c(c8808Cx0.m1425a(), FB1.m2126A0(mo33518a)), this.f53406a.mo312a(j2, 0L, enumC10270bJ0));
    }
}
