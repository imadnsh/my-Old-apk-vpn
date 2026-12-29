package p000;

import android.os.Trace;
import java.util.Iterator;

/* renamed from: z50, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC14149z50 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f61623a;

    /* renamed from: b */
    public final /* synthetic */ A50 f61624b;

    public /* synthetic */ RunnableC14149z50(A50 a50, int i) {
        this.f61623a = i;
        this.f61624b = a50;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f61623a) {
            case 0:
                this.f61624b.m81a();
                return;
            default:
                A50 a50 = this.f61624b;
                a50.f56f = false;
                AbstractC13263th0.m34717h("BatchEventDispatchedListeners");
                try {
                    Iterator it = a50.f54d.iterator();
                    AbstractC10379bz0.m10864p(it, "iterator(...)");
                    while (it.hasNext()) {
                        ((InterfaceC7837on) it.next()).onBatchEventDispatched();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }
}
