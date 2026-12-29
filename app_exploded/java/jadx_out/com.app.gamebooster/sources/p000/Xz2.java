package p000;

import android.content.Context;
import com.applovin.impl.AbstractC2817t7;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Room.AppDatabase;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class Xz2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18174a = 1;

    /* renamed from: b */
    public final /* synthetic */ Context f18175b;

    /* renamed from: c */
    public final /* synthetic */ String f18176c;

    public /* synthetic */ Xz2(Context context, String str) {
        this.f18175b = context;
        this.f18176c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18174a) {
            case 0:
                String str = this.f18176c;
                Context context = this.f18175b;
                try {
                    Gw2 gw2 = new Gw2();
                    gw2.f5375c = "counter_pm_total_active_time";
                    gw2.f5374b = System.currentTimeMillis();
                    gw2.f5376d = str;
                    Xx2 mo27047c = AppDatabase.m27046d(context).mo27047c();
                    mo27047c.m8324A("counter_pm_total_active_time");
                    mo27047c.m8354n(gw2);
                    break;
                } catch (Exception e) {
                    EDebug.m27040l(e);
                    return;
                }
            default:
                AbstractC2817t7.m15167a(this.f18175b, this.f18176c);
                break;
        }
    }

    public /* synthetic */ Xz2(String str, Context context) {
        this.f18176c = str;
        this.f18175b = context;
    }
}
