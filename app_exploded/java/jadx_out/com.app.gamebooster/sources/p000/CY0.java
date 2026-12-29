package p000;

import android.util.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class CY0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f2024a;

    /* renamed from: b */
    public final /* synthetic */ C10251bA2 f2025b;

    /* renamed from: c */
    public final /* synthetic */ Pair f2026c;

    /* renamed from: d */
    public final /* synthetic */ YP0 f2027d;

    /* renamed from: e */
    public final /* synthetic */ C11279hY0 f2028e;

    public /* synthetic */ CY0(C10251bA2 c10251bA2, Pair pair, YP0 yp0, C11279hY0 c11279hY0, int i) {
        this.f2024a = i;
        this.f2025b = c10251bA2;
        this.f2026c = pair;
        this.f2027d = yp0;
        this.f2028e = c11279hY0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2024a) {
            case 0:
                InterfaceC0601J7 interfaceC0601J7 = ((GY0) this.f2025b.f21692b).f5061h;
                Pair pair = this.f2026c;
                ((C1483WM) interfaceC0601J7).mo7150z(((Integer) pair.first).intValue(), (C12912rY0) pair.second, this.f2027d, this.f2028e);
                break;
            case 1:
                InterfaceC0601J7 interfaceC0601J72 = ((GY0) this.f2025b.f21692b).f5061h;
                Pair pair2 = this.f2026c;
                ((C1483WM) interfaceC0601J72).mo7147w(((Integer) pair2.first).intValue(), (C12912rY0) pair2.second, this.f2027d, this.f2028e);
                break;
            default:
                InterfaceC0601J7 interfaceC0601J73 = ((GY0) this.f2025b.f21692b).f5061h;
                Pair pair3 = this.f2026c;
                ((C1483WM) interfaceC0601J73).mo7108C(((Integer) pair3.first).intValue(), (C12912rY0) pair3.second, this.f2027d, this.f2028e);
                break;
        }
    }
}
