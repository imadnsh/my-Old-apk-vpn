package p000;

import android.app.Activity;
import android.content.Intent;
import com.app.gamebooster.turbomodule.androidoverlay.NativeAndroidOverlayModule;
import com.app.gamebooster.turbomodule.vpn.NativeVpnModule;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: L4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0743L4 {

    /* renamed from: b */
    public static final AtomicInteger f8400b = new AtomicInteger(2000);

    /* renamed from: a */
    public final ConcurrentHashMap f8401a = new ConcurrentHashMap();

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m4238xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    /* renamed from: a */
    public final void m4239a(int i, int i2, Intent intent) {
        C13333u41 c13333u41 = (C13333u41) this.f8401a.remove(Integer.valueOf(i));
        if (c13333u41 == null) {
        }
        switch (c13333u41.f58188a) {
            case 0:
                NativeAndroidOverlayModule.requestOverlayPermission$lambda$2(c13333u41.f58189b, (NativeAndroidOverlayModule) c13333u41.f58190c, i2, intent);
                break;
            default:
                NativeVpnModule.prepareVpn$lambda$2((NativeVpnModule) c13333u41.f58190c, c13333u41.f58189b, i2, intent);
                break;
        }
    }

    /* renamed from: b */
    public final void m4240b(int i) {
        this.f8401a.remove(Integer.valueOf(i));
    }

    /* renamed from: c */
    public final boolean m4241c(int i, Activity activity, Intent intent, C13333u41 c13333u41) {
        Integer valueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = this.f8401a;
        if (concurrentHashMap.putIfAbsent(valueOf, c13333u41) != null) {
            return false;
        }
        try {
            m4238xcc933c3a(activity, intent, i);
            return true;
        } catch (RuntimeException e) {
            concurrentHashMap.remove(Integer.valueOf(i), c13333u41);
            throw e;
        }
    }
}
