package p000;

/* renamed from: rV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12906rV0 implements InterfaceC14267zq1 {

    /* renamed from: a */
    public final K71 f56177a;

    /* renamed from: b */
    public C9024Gx0 f56178b;

    /* renamed from: c */
    public EnumC10270bJ0 f56179c;

    /* renamed from: d */
    public C9024Gx0 f56180d;

    /* renamed from: e */
    public C14125yx0 f56181e;

    public C12906rV0(K71 k71) {
        this.f56177a = k71;
    }

    @Override // p000.InterfaceC14267zq1
    /* renamed from: l */
    public final long mo3985l(C8808Cx0 c8808Cx0, long j, EnumC10270bJ0 enumC10270bJ0, long j2) {
        C14125yx0 c14125yx0 = this.f56181e;
        if (c14125yx0 != null) {
            C9024Gx0 c9024Gx0 = this.f56178b;
            if ((c9024Gx0 == null ? false : C9024Gx0.m2832a(c9024Gx0.f5379a, j)) && this.f56179c == enumC10270bJ0) {
                C9024Gx0 c9024Gx02 = this.f56180d;
                if (c9024Gx02 != null ? C9024Gx0.m2832a(c9024Gx02.f5379a, j2) : false) {
                    return c14125yx0.f61522a;
                }
            }
        }
        long mo3985l = this.f56177a.mo3985l(c8808Cx0, j, enumC10270bJ0, j2);
        this.f56178b = new C9024Gx0(j);
        this.f56179c = enumC10270bJ0;
        this.f56180d = new C9024Gx0(j2);
        this.f56181e = new C14125yx0(mo3985l);
        return mo3985l;
    }
}
