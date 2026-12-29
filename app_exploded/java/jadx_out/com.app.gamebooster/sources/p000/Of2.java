package p000;

import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Of2 implements InterfaceC12770qf2 {

    /* renamed from: a */
    public final /* synthetic */ Class f11042a;

    /* renamed from: b */
    public final /* synthetic */ Class f11043b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC12607pf2 f11044c;

    public Of2(Class cls, Class cls2, AbstractC12607pf2 abstractC12607pf2) {
        this.f11042a = cls;
        this.f11043b = cls2;
        this.f11044c = abstractC12607pf2;
    }

    @Override // p000.InterfaceC12770qf2
    public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
        Class rawType = rg2.getRawType();
        if (rawType == this.f11042a || rawType == this.f11043b) {
            return this.f11044c;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.f11043b.getName() + "+" + this.f11042a.getName() + ",adapter=" + this.f11044c + C5126m4.j.f36039e;
    }
}
