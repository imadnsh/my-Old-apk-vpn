package p000;

import android.util.Pair;
import androidx.media3.common.util.Assertions;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class AY0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f272a;

    /* renamed from: b */
    public final /* synthetic */ C10251bA2 f273b;

    /* renamed from: c */
    public final /* synthetic */ Pair f274c;

    /* renamed from: d */
    public final /* synthetic */ C11279hY0 f275d;

    public /* synthetic */ AY0(C10251bA2 c10251bA2, Pair pair, C11279hY0 c11279hY0, int i) {
        this.f272a = i;
        this.f273b = c10251bA2;
        this.f274c = pair;
        this.f275d = c11279hY0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f272a) {
            case 0:
                InterfaceC0601J7 interfaceC0601J7 = ((GY0) this.f273b.f21692b).f5061h;
                Pair pair = this.f274c;
                ((C1483WM) interfaceC0601J7).mo7129d(((Integer) pair.first).intValue(), (C12912rY0) Assertions.checkNotNull((C12912rY0) pair.second), this.f275d);
                break;
            default:
                InterfaceC0601J7 interfaceC0601J72 = ((GY0) this.f273b.f21692b).f5061h;
                Pair pair2 = this.f274c;
                ((C1483WM) interfaceC0601J72).mo7146v(((Integer) pair2.first).intValue(), (C12912rY0) pair2.second, this.f275d);
                break;
        }
    }
}
