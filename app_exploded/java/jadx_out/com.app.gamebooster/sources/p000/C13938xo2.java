package p000;

/* renamed from: xo2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13938xo2 extends AbstractC13199tE1 {

    /* renamed from: b */
    public final /* synthetic */ int f60616b;

    /* renamed from: c */
    public final /* synthetic */ Object f60617c;

    public /* synthetic */ C13938xo2(Object obj, int i) {
        this.f60616b = i;
        this.f60617c = obj;
    }

    @Override // p000.AbstractC13199tE1
    public final void onChanged() {
        switch (this.f60616b) {
            case 0:
                Go2 go2 = (Go2) this.f60617c;
                go2.f5263e = true;
                go2.f5270l.f58402l = true;
                break;
            default:
                ((RQ1) this.f60617c).m6395s();
                break;
        }
    }

    @Override // p000.AbstractC13199tE1
    public final void onItemRangeChanged(int i, int i2) {
        onChanged();
    }

    @Override // p000.AbstractC13199tE1
    public final void onItemRangeInserted(int i, int i2) {
        onChanged();
    }

    @Override // p000.AbstractC13199tE1
    public final void onItemRangeMoved(int i, int i2, int i3) {
        onChanged();
    }

    @Override // p000.AbstractC13199tE1
    public final void onItemRangeRemoved(int i, int i2) {
        onChanged();
    }

    @Override // p000.AbstractC13199tE1
    public final void onItemRangeChanged(int i, int i2, Object obj) {
        onChanged();
    }
}
