package p000;

import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import com.speedchecker.android.sdk.Public.EDebug;

/* renamed from: sw2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13147sw2 extends PhoneStateListener {

    /* renamed from: a */
    public final /* synthetic */ int f57381a;

    /* renamed from: b */
    public final /* synthetic */ TelephonyManager f57382b;

    /* renamed from: c */
    public final /* synthetic */ Runnable f57383c;

    public /* synthetic */ C13147sw2(Runnable runnable, TelephonyManager telephonyManager, int i) {
        this.f57381a = i;
        this.f57383c = runnable;
        this.f57382b = telephonyManager;
    }

    @Override // android.telephony.PhoneStateListener
    public void onServiceStateChanged(ServiceState serviceState) {
        switch (this.f57381a) {
            case 0:
                RunnableC12529p80 runnableC12529p80 = (RunnableC12529p80) this.f57383c;
                try {
                    super.onServiceStateChanged(serviceState);
                    ((C10868ey2) runnableC12529p80.f54600c).getClass();
                } catch (Exception e) {
                    EDebug.m27040l(e);
                    C10868ey2 c10868ey2 = (C10868ey2) runnableC12529p80.f54600c;
                    if (c10868ey2 != null) {
                        c10868ey2.getClass();
                    }
                }
                this.f57382b.listen(this, 0);
                boolean z = Looper.getMainLooper().getThread() == Thread.currentThread();
                if (Looper.myLooper() != null && !z) {
                    Looper.myLooper().quit();
                    break;
                }
                break;
            default:
                super.onServiceStateChanged(serviceState);
                break;
        }
    }

    @Override // android.telephony.PhoneStateListener
    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
        switch (this.f57381a) {
            case 1:
                try {
                    ((SignalStrength[]) ((RunnableC11357hy2) this.f57383c).f46733c)[0] = signalStrength;
                    boolean z = Looper.getMainLooper().getThread() == Thread.currentThread();
                    this.f57382b.listen(this, 0);
                    if (Looper.myLooper() != null && !z) {
                        Looper.myLooper().quit();
                        break;
                    }
                } catch (Exception e) {
                    EDebug.m27038l("@ GetSignalStrengthString::onSignalStrengthsChanged() -> " + e.getMessage());
                    return;
                }
                break;
            default:
                super.onSignalStrengthsChanged(signalStrength);
                break;
        }
    }
}
