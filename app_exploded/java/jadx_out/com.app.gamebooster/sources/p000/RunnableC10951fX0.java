package p000;

import android.content.Context;
import com.applovin.impl.C2586g3;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.ironsource.C3589Qe;
import com.ironsource.C3696We;
import com.ironsource.InterfaceC3553Oe;

/* renamed from: fX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC10951fX0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f45028a;

    /* renamed from: b */
    public final /* synthetic */ boolean f45029b;

    /* renamed from: c */
    public final /* synthetic */ Object f45030c;

    /* renamed from: d */
    public final /* synthetic */ Object f45031d;

    /* renamed from: e */
    public final /* synthetic */ Object f45032e;

    /* renamed from: f */
    public final /* synthetic */ Object f45033f;

    public /* synthetic */ RunnableC10951fX0(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.f45028a = i;
        this.f45030c = obj;
        this.f45031d = obj2;
        this.f45029b = z;
        this.f45032e = obj3;
        this.f45033f = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f45028a) {
            case 0:
                ((MaxFullscreenAdImpl.C2663b) this.f45030c).m13223a((MaxAd) this.f45031d, this.f45029b, (C2586g3) this.f45032e, (MaxError) this.f45033f);
                break;
            default:
                C3696We.m20108a((C3696We) this.f45030c, (InterfaceC3553Oe) this.f45031d, this.f45029b, (Context) this.f45032e, (C3589Qe) this.f45033f);
                break;
        }
    }
}
