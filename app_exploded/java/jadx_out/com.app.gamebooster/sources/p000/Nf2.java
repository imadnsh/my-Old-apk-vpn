package p000;

import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Nf2 implements InterfaceC12770qf2 {

    /* renamed from: a */
    public final /* synthetic */ int f10369a;

    /* renamed from: b */
    public final /* synthetic */ Object f10370b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC12607pf2 f10371c;

    public /* synthetic */ Nf2(Object obj, AbstractC12607pf2 abstractC12607pf2, int i) {
        this.f10369a = i;
        this.f10370b = obj;
        this.f10371c = abstractC12607pf2;
    }

    @Override // p000.InterfaceC12770qf2
    public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
        switch (this.f10369a) {
            case 0:
                if (rg2.getRawType() == ((Class) this.f10370b)) {
                    return this.f10371c;
                }
                return null;
            case 1:
                Class<?> rawType = rg2.getRawType();
                if (((Class) this.f10370b).isAssignableFrom(rawType)) {
                    return new C8072rz(this, rawType);
                }
                return null;
            default:
                if (rg2.equals((Rg2) this.f10370b)) {
                    return this.f10371c;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f10369a) {
            case 0:
                return "Factory[type=" + ((Class) this.f10370b).getName() + ",adapter=" + this.f10371c + C5126m4.j.f36039e;
            case 1:
                return "Factory[typeHierarchy=" + ((Class) this.f10370b).getName() + ",adapter=" + this.f10371c + C5126m4.j.f36039e;
            default:
                return super.toString();
        }
    }
}
