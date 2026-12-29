package p000;

import android.location.Location;
import com.speedchecker.android.sdk.Workers.ConfigWorker;

/* renamed from: pf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC12605pf0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f54968a;

    /* renamed from: b */
    public final Object f54969b;

    /* renamed from: c */
    public final Object f54970c;

    public /* synthetic */ RunnableC12605pf0(int i, Object obj, Object obj2) {
        this.f54968a = i;
        this.f54969b = obj;
        this.f54970c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b4 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC12605pf0.run():void");
    }

    public String toString() {
        switch (this.f54968a) {
            case 0:
                C7473jU c7473jU = new C7473jU(RunnableC12605pf0.class.getSimpleName(), 21);
                InterfaceC12441of0 interfaceC12441of0 = (InterfaceC12441of0) this.f54970c;
                C9568Qz0 c9568Qz0 = new C9568Qz0();
                ((C9568Qz0) c7473jU.f50022d).f12838b = c9568Qz0;
                c7473jU.f50022d = c9568Qz0;
                c9568Qz0.f12837a = interfaceC12441of0;
                return c7473jU.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC12605pf0(Object obj, boolean z, Object obj2, int i) {
        this.f54968a = i;
        this.f54970c = obj;
        this.f54969b = obj2;
    }

    public RunnableC12605pf0(ConfigWorker configWorker, C13150sx2 c13150sx2, Location location) {
        this.f54968a = 28;
        this.f54970c = configWorker;
        this.f54969b = c13150sx2;
    }
}
