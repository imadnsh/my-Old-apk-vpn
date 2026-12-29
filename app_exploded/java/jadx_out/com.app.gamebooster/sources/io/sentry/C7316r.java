package io.sentry;

import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7316r extends TimerTask {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f49195a;

    /* renamed from: b */
    public final /* synthetic */ C7358t f49196b;

    public C7316r(C7358t c7358t, ArrayList arrayList) {
        this.f49196b = c7358t;
        this.f49195a = arrayList;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        InterfaceC7317r0 interfaceC7317r0;
        this.f49195a.clear();
        C7318r1 c7318r1 = new C7318r1(this.f49196b.f49341g.getDateProvider().now().mo30442d());
        Iterator it = this.f49196b.f49338d.iterator();
        while (it.hasNext()) {
            ((InterfaceC7158d0) it.next()).mo30847b(c7318r1);
        }
        for (C7353s c7353s : this.f49196b.f49337c.values()) {
            long j = c7318r1.f49203g;
            synchronized (c7353s.f49325a) {
                c7353s.f49325a.add(c7318r1);
            }
            if (c7353s.f49326b != null) {
                if (j > TimeUnit.MILLISECONDS.toNanos(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) + c7353s.f49327c && (interfaceC7317r0 = c7353s.f49326b) != null) {
                    this.f49195a.add(interfaceC7317r0);
                }
            }
        }
        Iterator it2 = this.f49195a.iterator();
        while (it2.hasNext()) {
            this.f49196b.mo30614e((InterfaceC7317r0) it2.next());
        }
    }
}
