package p000;

import com.ironsource.C5008g3;

/* renamed from: zz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC14295zz2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f62162a;

    /* renamed from: b */
    public final /* synthetic */ C5008g3 f62163b;

    public /* synthetic */ RunnableC14295zz2(C5008g3 c5008g3, int i) {
        this.f62162a = i;
        this.f62163b = c5008g3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f62162a) {
            case 0:
                C5008g3.m21774d(this.f62163b);
                break;
            case 1:
                C5008g3.m21772b(this.f62163b);
                break;
            default:
                C5008g3.m21773c(this.f62163b);
                break;
        }
    }
}
