package p000;

import android.os.Bundle;

/* renamed from: EI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0282EI implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f3275a;

    /* renamed from: b */
    public final /* synthetic */ int f3276b;

    /* renamed from: c */
    public final /* synthetic */ int f3277c;

    /* renamed from: d */
    public final /* synthetic */ int f3278d;

    /* renamed from: e */
    public final /* synthetic */ int f3279e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f3280f;

    /* renamed from: g */
    public final /* synthetic */ BinderC0347FI f3281g;

    public RunnableC0282EI(BinderC0347FI binderC0347FI, int i, int i2, int i3, int i4, int i5, Bundle bundle) {
        this.f3281g = binderC0347FI;
        this.f3275a = i;
        this.f3276b = i2;
        this.f3277c = i3;
        this.f3278d = i4;
        this.f3279e = i5;
        this.f3280f = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3281g.f4134b.onActivityLayout(this.f3275a, this.f3276b, this.f3277c, this.f3278d, this.f3279e, this.f3280f);
    }
}
