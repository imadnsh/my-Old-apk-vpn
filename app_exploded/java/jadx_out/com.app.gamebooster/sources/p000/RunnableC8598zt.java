package p000;

import android.net.TrafficStats;
import android.os.Process;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.ArrayList;
import java.util.List;

/* renamed from: zt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC8598zt implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f62095a;

    /* renamed from: b */
    public final int f62096b;

    /* renamed from: c */
    public final Object f62097c;

    public /* synthetic */ RunnableC8598zt(Object obj, int i, int i2) {
        this.f62095a = i2;
        this.f62097c = obj;
        this.f62096b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f62095a) {
            case 0:
                AbstractC13100sh0 abstractC13100sh0 = (AbstractC13100sh0) ((CY1) this.f62097c).f2029a;
                if (abstractC13100sh0 != null) {
                    abstractC13100sh0.mo5668P(this.f62096b);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) this.f62097c;
                int size = arrayList.size();
                int i = 0;
                if (this.f62096b == 1) {
                    while (i < size) {
                        ((AbstractC0842MZ) arrayList.get(i)).mo2574b();
                        i++;
                    }
                    break;
                } else {
                    while (i < size) {
                        ((AbstractC0842MZ) arrayList.get(i)).mo2573a();
                        i++;
                    }
                    break;
                }
            case 2:
                ((HW0) this.f62097c).f5817h.smoothScrollToPosition(this.f62096b);
                break;
            case 3:
                ((AbstractC10568d71) this.f62097c).m28745k(this.f62096b);
                break;
            case 4:
                ((SystemForegroundService) this.f62097c).f21522e.cancel(this.f62096b);
                break;
            case 5:
                ((RecyclerView) this.f62097c).smoothScrollToPosition(this.f62096b);
                break;
            default:
                C10708dz2 c10708dz2 = (C10708dz2) this.f62097c;
                EDebug.m27038l("WebView SpeedTest thread started!");
                try {
                    int myUid = Process.myUid();
                    while (C10708dz2.f43725o) {
                        long uidRxBytes = TrafficStats.getUidRxBytes(myUid) + TrafficStats.getUidTxBytes(myUid);
                        long currentTimeMillis = System.currentTimeMillis();
                        try {
                            Thread.sleep(this.f62096b);
                        } catch (InterruptedException unused) {
                        }
                        long uidRxBytes2 = TrafficStats.getUidRxBytes(myUid) + TrafficStats.getUidTxBytes(myUid);
                        c10708dz2.f43732g.add(Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                        c10708dz2.f43731f.add(Long.valueOf(uidRxBytes2 - uidRxBytes));
                    }
                    break;
                } catch (Throwable unused2) {
                }
        }
    }

    public RunnableC8598zt(int i, Eo2 eo2) {
        this.f62095a = 5;
        this.f62096b = i;
        this.f62097c = eo2;
    }

    public RunnableC8598zt(List list, int i, Throwable th) {
        this.f62095a = 1;
        AbstractC12776qh2.m33656q(list, "initCallbacks cannot be null");
        this.f62097c = new ArrayList(list);
        this.f62096b = i;
    }
}
