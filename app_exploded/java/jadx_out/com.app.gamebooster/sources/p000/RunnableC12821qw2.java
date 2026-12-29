package p000;

import android.os.Looper;
import android.telephony.TelephonyManager;
import com.speedchecker.android.sdk.Public.EDebug;

/* renamed from: qw2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RunnableC12821qw2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f55859a;

    /* renamed from: b */
    public final /* synthetic */ TelephonyManager f55860b;

    /* renamed from: c */
    public final /* synthetic */ Integer[] f55861c;

    public /* synthetic */ RunnableC12821qw2(TelephonyManager telephonyManager, Integer[] numArr, int i) {
        this.f55859a = i;
        this.f55860b = telephonyManager;
        this.f55861c = numArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f55859a) {
            case 0:
                try {
                    Looper.prepare();
                    this.f55860b.listen(new C9645Sj1(this, 1), 1048576);
                    Looper.loop();
                    break;
                } catch (Exception e) {
                    EDebug.m27040l(e);
                    return;
                }
            default:
                try {
                    Looper.prepare();
                    this.f55860b.listen(new C9645Sj1(this, 2), 64);
                    Looper.loop();
                    break;
                } catch (Exception e2) {
                    EDebug.m27040l(e2);
                }
        }
    }
}
