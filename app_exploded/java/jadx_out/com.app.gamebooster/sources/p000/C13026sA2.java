package p000;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;
import java.lang.Thread;
import org.json.JSONObject;

/* renamed from: sA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13026sA2 implements Pw2 {

    /* renamed from: a */
    public Context f56780a;

    /* renamed from: b */
    public Location f56781b;

    /* renamed from: c */
    public int f56782c;

    /* renamed from: d */
    public volatile long f56783d;

    /* renamed from: e */
    public HandlerThread f56784e;

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5775a(JSONObject jSONObject) {
        long j;
        if (!mo5776a()) {
            EDebug.m27038l("TimerModule::getJsonResult: INVALID result");
            return;
        }
        System.currentTimeMillis();
        try {
            int i = this.f56782c;
            if (i != 0) {
                jSONObject.put("TotalCollectingTime", i);
                C13642vy2 m35254b = C13642vy2.m35254b();
                Context context = this.f56780a;
                int i2 = this.f56782c;
                JSONObject m35257d = m35254b.m35257d(context);
                try {
                    j = m35257d.getLong(AnalyticsEventTypeAdapter.COUNTER);
                } catch (Exception e) {
                    EDebug.m27040l(e);
                    j = 0;
                }
                try {
                    m35257d.put(AnalyticsEventTypeAdapter.COUNTER, j + i2);
                } catch (Exception e2) {
                    EDebug.m27040l(e2);
                }
                m35254b.m35256c(context, m35257d);
                m35254b.m35258e(context, m35257d);
            }
        } catch (Exception e3) {
            EDebug.m27040l(e3);
        }
        this.f56783d = -1L;
    }

    @Override // p000.Pw2
    /* renamed from: b */
    public final String mo5777b() {
        return "Timer";
    }

    @Override // p000.Pw2
    /* renamed from: c */
    public final void mo5778c() {
        HandlerThread handlerThread = this.f56784e;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    @Override // p000.Pw2
    /* renamed from: d */
    public final void mo5779d() {
        this.f56782c = 0;
        this.f56783d = -1L;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final boolean mo5776a() {
        return this.f56782c > 0 && this.f56781b != null;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5774a(Location location, PState... pStateArr) {
        HandlerThread handlerThread = this.f56784e;
        if (handlerThread == null || handlerThread.getState() == Thread.State.TERMINATED) {
            HandlerThread handlerThread2 = new HandlerThread("Timer");
            this.f56784e = handlerThread2;
            handlerThread2.start();
        }
        if (location != null) {
            this.f56781b = new Location(location);
        }
        new Handler(this.f56784e.getLooper()).post(new K82(this, 13));
    }
}
