package p000;

import android.os.CancellationSignal;

/* renamed from: PB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1013PB implements CancellationSignal.OnCancelListener {

    /* renamed from: a */
    public final /* synthetic */ int f11402a;

    /* renamed from: b */
    public final /* synthetic */ Object f11403b;

    public /* synthetic */ C1013PB(Object obj, int i) {
        this.f11402a = i;
        this.f11403b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        switch (this.f11402a) {
            case 0:
                ((C14217zZ1) this.f11403b).mo8854c(null);
                break;
            default:
                C12694q82 c12694q82 = (C12694q82) this.f11403b;
                if (c12694q82 != null) {
                    C10768eN0 c10768eN0 = c12694q82.f55338d;
                    if (c10768eN0 != null) {
                        c10768eN0.m29107e(C13512v92.f58875b);
                    }
                    C10768eN0 c10768eN02 = c12694q82.f55338d;
                    if (c10768eN02 != null) {
                        c10768eN02.m29108f(C13512v92.f58875b);
                        break;
                    }
                }
                break;
        }
    }
}
