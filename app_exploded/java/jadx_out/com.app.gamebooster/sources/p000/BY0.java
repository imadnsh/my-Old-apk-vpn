package p000;

import android.util.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class BY0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f1136a;

    /* renamed from: b */
    public final /* synthetic */ C10251bA2 f1137b;

    /* renamed from: c */
    public final /* synthetic */ Pair f1138c;

    public /* synthetic */ BY0(C10251bA2 c10251bA2, Pair pair, int i) {
        this.f1136a = i;
        this.f1137b = c10251bA2;
        this.f1138c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1136a) {
            case 0:
                InterfaceC0601J7 interfaceC0601J7 = ((GY0) this.f1137b.f21692b).f5061h;
                Pair pair = this.f1138c;
                ((C1483WM) interfaceC0601J7).mo7144l(((Integer) pair.first).intValue(), (C12912rY0) pair.second);
                break;
            case 1:
                InterfaceC0601J7 interfaceC0601J72 = ((GY0) this.f1137b.f21692b).f5061h;
                Pair pair2 = this.f1138c;
                ((C1483WM) interfaceC0601J72).mo7110H(((Integer) pair2.first).intValue(), (C12912rY0) pair2.second);
                break;
            default:
                InterfaceC0601J7 interfaceC0601J73 = ((GY0) this.f1137b.f21692b).f5061h;
                Pair pair3 = this.f1138c;
                ((C1483WM) interfaceC0601J73).mo7140j(((Integer) pair3.first).intValue(), (C12912rY0) pair3.second);
                break;
        }
    }
}
