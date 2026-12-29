package p000;

import android.content.Context;
import android.net.wifi.WifiManager;
import androidx.media3.common.util.Log;
import com.ironsource.C5047i4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Zs2 {

    /* renamed from: a */
    public final Context f19659a;

    /* renamed from: b */
    public WifiManager.WifiLock f19660b;

    /* renamed from: c */
    public boolean f19661c;

    /* renamed from: d */
    public boolean f19662d;

    public Zs2(Context context) {
        this.f19659a = context.getApplicationContext();
    }

    /* renamed from: a */
    public final void m9081a(boolean z) {
        if (z && this.f19660b == null) {
            WifiManager wifiManager = (WifiManager) this.f19659a.getApplicationContext().getSystemService(C5047i4.f35225b);
            if (wifiManager == null) {
                Log.m10132w("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f19660b = createWifiLock;
                createWifiLock.setReferenceCounted(false);
            }
        }
        this.f19661c = z;
        WifiManager.WifiLock wifiLock = this.f19660b;
        if (wifiLock == null) {
            return;
        }
        if (z && this.f19662d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }
}
