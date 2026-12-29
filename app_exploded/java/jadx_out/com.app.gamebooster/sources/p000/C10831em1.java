package p000;

import io.sentry.C7358t;
import io.sentry.InterfaceC7158d0;
import java.util.Iterator;
import java.util.TimerTask;

/* renamed from: em1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10831em1 extends TimerTask {

    /* renamed from: a */
    public final /* synthetic */ int f44387a;

    /* renamed from: b */
    public final /* synthetic */ Object f44388b;

    public /* synthetic */ C10831em1(Object obj, int i) {
        this.f44387a = i;
        this.f44388b = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.f44387a) {
            case 0:
                new Thread(new RunnableC12416oV0(this, 17)).start();
                break;
            default:
                Iterator it = ((C7358t) this.f44388b).f49338d.iterator();
                while (it.hasNext()) {
                    ((InterfaceC7158d0) it.next()).mo30846a();
                }
                break;
        }
    }
}
