package p000;

import androidx.media3.common.util.Util;

/* renamed from: Uj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1374Uj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f15680a;

    /* renamed from: b */
    public final /* synthetic */ int f15681b;

    /* renamed from: c */
    public final /* synthetic */ long f15682c;

    /* renamed from: d */
    public final /* synthetic */ long f15683d;

    /* renamed from: e */
    public final /* synthetic */ Object f15684e;

    public /* synthetic */ RunnableC1374Uj(Object obj, int i, long j, long j2, int i2) {
        this.f15680a = i2;
        this.f15684e = obj;
        this.f15681b = i;
        this.f15682c = j;
        this.f15683d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15680a) {
            case 0:
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) ((C10251bA2) this.f15684e).f21692b)).onAudioUnderrun(this.f15681b, this.f15682c, this.f15683d);
                break;
            default:
                C1483WM c1483wm = (C1483WM) ((C1249Sl) this.f15684e).f14110b;
                C1414VM c1414vm = c1483wm.f16870d;
                C0877N7 m7905c = c1483wm.m7905c(c1414vm.f16217b.isEmpty() ? null : (C12912rY0) AbstractC13032sC2.m34149C(c1414vm.f16217b));
                c1483wm.m7909k(m7905c, 1006, new C1351UM(m7905c, this.f15681b, this.f15682c, this.f15683d));
                break;
        }
    }
}
