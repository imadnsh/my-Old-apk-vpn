package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class Ed2 implements InterfaceC8258um {

    /* renamed from: a */
    public final /* synthetic */ int f3540a;

    /* renamed from: b */
    public final /* synthetic */ Object f3541b;

    public /* synthetic */ Ed2(Object obj, int i) {
        this.f3540a = i;
        this.f3541b = obj;
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        switch (this.f3540a) {
            case 0:
                ((Fd2) this.f3541b).f4418k = true;
                break;
            case 1:
                ((Fd2) this.f3541b).f4418k = true;
                break;
            case 2:
                ((Fd2) this.f3541b).f4418k = true;
                break;
            default:
                AbstractC8526ym abstractC8526ym = (AbstractC8526ym) this.f3541b;
                boolean z = abstractC8526ym.f61403r.m34135l() == 1.0f;
                if (z != abstractC8526ym.f61409x) {
                    abstractC8526ym.f61409x = z;
                    abstractC8526ym.f61400o.invalidateSelf();
                    break;
                }
                break;
        }
    }
}
