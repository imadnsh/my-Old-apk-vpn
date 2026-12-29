package p000;

import android.content.Context;
import com.ironsource.C3589Qe;
import com.ironsource.C3714Xe;
import com.ironsource.InterfaceC3553Oe;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class Rv2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f13506a;

    /* renamed from: b */
    public final /* synthetic */ Context f13507b;

    /* renamed from: c */
    public final /* synthetic */ C3589Qe f13508c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC3553Oe f13509d;

    public /* synthetic */ Rv2(Context context, C3589Qe c3589Qe, InterfaceC3553Oe interfaceC3553Oe, int i) {
        this.f13506a = i;
        this.f13507b = context;
        this.f13508c = c3589Qe;
        this.f13509d = interfaceC3553Oe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13506a) {
            case 0:
                C3714Xe.m20204d(this.f13507b, this.f13508c, this.f13509d);
                break;
            default:
                C3714Xe.m20200b(this.f13507b, this.f13508c, this.f13509d);
                break;
        }
    }
}
