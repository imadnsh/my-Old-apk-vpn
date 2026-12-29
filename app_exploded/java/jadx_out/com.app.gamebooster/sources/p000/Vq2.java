package p000;

import android.content.Context;
import android.os.PowerManager;
import androidx.media3.common.util.Log;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Vq2 {

    /* renamed from: a */
    public final Context f16508a;

    /* renamed from: b */
    public PowerManager.WakeLock f16509b;

    /* renamed from: c */
    public boolean f16510c;

    /* renamed from: d */
    public boolean f16511d;

    public Vq2(Context context) {
        this.f16508a = context.getApplicationContext();
    }

    /* renamed from: a */
    public final void m7754a(boolean z) {
        if (z && this.f16509b == null) {
            PowerManager powerManager = (PowerManager) this.f16508a.getSystemService("power");
            if (powerManager == null) {
                Log.m10132w("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f16509b = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        this.f16510c = z;
        PowerManager.WakeLock wakeLock = this.f16509b;
        if (wakeLock == null) {
            return;
        }
        if (z && this.f16511d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }
}
