package p000;

import android.app.ActivityManager;
import android.os.Build;
import android.provider.Settings;
import com.facebook.react.bridge.ReactApplicationContext;
import com.ironsource.C5126m4;

/* renamed from: ZS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1686ZS implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f19270a;

    /* renamed from: b */
    public final /* synthetic */ C1954bT f19271b;

    public /* synthetic */ C1686ZS(C1954bT c1954bT, int i) {
        this.f19270a = i;
        this.f19271b = c1954bT;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f19270a) {
            case 0:
                this.f19271b.getClass();
                String str = Build.VERSION.BASE_OS;
                AbstractC10379bz0.m10862n(str);
                if (str.length() <= 0) {
                    str = null;
                }
                return str == null ? C5126m4.f35738d : str;
            case 1:
                C1954bT c1954bT = this.f19271b;
                return Build.VERSION.SDK_INT <= 31 ? Settings.Secure.getString(c1954bT.m10659d().getContentResolver(), "bluetooth_name") : Settings.Global.getString(c1954bT.m10659d().getContentResolver(), "device_name");
            case 2:
                ReactApplicationContext m10659d = this.f19271b.m10659d();
                if (Uv2.f15869a == null) {
                    synchronized (Uv2.class) {
                        try {
                            if (Uv2.f15869a == null) {
                                Uv2.f15869a = Integer.valueOf(Uv2.m7522p(m10659d));
                            }
                        } finally {
                        }
                    }
                }
                Integer num = Uv2.f15869a;
                num.getClass();
                return num;
            case 3:
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                Object systemService = this.f19271b.m10659d().getSystemService("activity");
                AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                return Long.valueOf(memoryInfo.totalMem);
            default:
                return Integer.valueOf(Z81.m8817s(this.f19271b.m10659d()).f17681a);
        }
    }
}
