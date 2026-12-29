package p000;

import android.content.Context;
import android.os.Handler;
import com.adjust.sdk.AdjustTimeoutCallback;
import java.util.ArrayList;

/* renamed from: u4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC8213u4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f58171a;

    /* renamed from: b */
    public final /* synthetic */ AdjustTimeoutCallback f58172b;

    /* renamed from: c */
    public final /* synthetic */ ArrayList f58173c;

    /* renamed from: d */
    public final /* synthetic */ Context f58174d;

    public /* synthetic */ RunnableC8213u4(AdjustTimeoutCallback adjustTimeoutCallback, ArrayList arrayList, Context context, int i) {
        this.f58171a = i;
        this.f58172b = adjustTimeoutCallback;
        this.f58173c = arrayList;
        this.f58174d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f58171a) {
            case 0:
                if (this.f58172b.getOnAdidReadListener() != null) {
                    synchronized (this.f58173c) {
                        this.f58173c.remove(this.f58172b);
                    }
                    new Handler(this.f58174d.getMainLooper()).post(new RunnableC1464W3(this, 1));
                    return;
                }
                return;
            case 1:
                if (this.f58172b.getOnAttributionReadListener() != null) {
                    synchronized (this.f58173c) {
                        this.f58173c.remove(this.f58172b);
                    }
                    new Handler(this.f58174d.getMainLooper()).post(new RunnableC1464W3(this, 2));
                    return;
                }
                return;
            default:
                if (this.f58172b.getOnThirdPartySharingSettingsReadListener() != null) {
                    synchronized (this.f58173c) {
                        this.f58173c.remove(this.f58172b);
                    }
                    new Handler(this.f58174d.getMainLooper()).post(new RunnableC1464W3(this, 3));
                    return;
                }
                return;
        }
    }
}
