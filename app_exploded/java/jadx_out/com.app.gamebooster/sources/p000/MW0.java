package p000;

import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MW0 implements InterfaceC9255Ld1 {

    /* renamed from: a */
    public final /* synthetic */ int f9381a;

    /* renamed from: b */
    public final /* synthetic */ View f9382b;

    /* renamed from: c */
    public final /* synthetic */ int f9383c;

    /* renamed from: d */
    public final /* synthetic */ int f9384d;

    /* renamed from: e */
    public final /* synthetic */ int f9385e;

    public MW0(View view, int i, int i2, int i3, int i4) {
        this.f9381a = i;
        this.f9382b = view;
        this.f9383c = i2;
        this.f9384d = i3;
        this.f9385e = i4;
    }

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        C9670Sw0 mo2445g = qt2.f12764a.mo2445g(519);
        View view2 = this.f9382b;
        int i = this.f9381a;
        if (i >= 0) {
            view2.getLayoutParams().height = i + mo2445g.f14253b;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(this.f9383c + mo2445g.f14252a, this.f9384d + mo2445g.f14253b, this.f9385e + mo2445g.f14254c, view2.getPaddingBottom());
        return qt2;
    }
}
