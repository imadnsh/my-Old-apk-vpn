package p000;

/* renamed from: wp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8392wp extends AbstractC11619jd1 {

    /* renamed from: b */
    public final /* synthetic */ int f59979b = 1;

    /* renamed from: c */
    public final /* synthetic */ Object f59980c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8392wp(Object obj, C0291ER c0291er) {
        super(obj);
        this.f59980c = c0291er;
    }

    @Override // p000.AbstractC11619jd1
    /* renamed from: a */
    public void mo29488a(InterfaceC12711qF0 interfaceC12711qF0, Object obj, Object obj2) {
        switch (this.f59979b) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                if (!AbstractC10379bz0.m10859k(obj, obj2)) {
                    C8461xp c8461xp = (C8461xp) this.f59980c;
                    c8461xp.f60631m = true;
                    c8461xp.invalidateSelf();
                    break;
                }
                break;
            default:
                super.mo29488a(interfaceC12711qF0, obj, obj2);
                break;
        }
    }

    @Override // p000.AbstractC11619jd1
    /* renamed from: b */
    public void mo31638b(InterfaceC12711qF0 interfaceC12711qF0) {
        switch (this.f59979b) {
            case 1:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                if (((C0291ER) this.f59980c).f3374a) {
                    throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
                }
                return;
            default:
                super.mo31638b(interfaceC12711qF0);
                return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C8392wp(p000.C8461xp r2) {
        /*
            r1 = this;
            r0 = 0
            r1.f59979b = r0
            Gp r0 = p000.EnumC0452Gp.f5280b
            r1.f59980c = r2
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8392wp.<init>(xp):void");
    }
}
