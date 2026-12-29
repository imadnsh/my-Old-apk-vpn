package p000;

import android.content.Context;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.WifiSpeedTestListener;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Nr2 {

    /* renamed from: a */
    public static WeakReference f10493a;

    /* renamed from: b */
    public static WifiSpeedTestListener f10494b;

    /* renamed from: c */
    public static RunnableC12987rx2 f10495c;

    /* renamed from: a */
    public static void m5050a(Context context, Integer num, Double d) {
        try {
            if (!AbstractC10684dr2.m28923a(context).f60822c) {
                EDebug.m27038l("WifiSpeedTest - permission denied");
                Log.d(EDebug.VISIBLE_LOG_TAG, "05 - permission denied!");
                return;
            }
            Oz2.m5474b().m5478d(context, Lz2.f9072d, null);
            if (f10494b == null) {
                Log.e(EDebug.VISIBLE_LOG_TAG, "Can't start WifiSpeedtest without WifiSpeedTestListener. Please, override WifiSpeedTestListener before.");
                return;
            }
            RunnableC12987rx2 runnableC12987rx2 = f10495c;
            if (runnableC12987rx2 != null && runnableC12987rx2 != null) {
                EDebug.m27038l("!!! WifiSpeedTest::stopTest()");
                runnableC12987rx2.f56575d = true;
            }
            RunnableC12987rx2 runnableC12987rx22 = new RunnableC12987rx2();
            double d2 = -1.0d;
            runnableC12987rx22.f56589r = -1.0d;
            runnableC12987rx22.f56590s = 10000;
            runnableC12987rx22.f56591t = -1.0f;
            runnableC12987rx22.f56593v = false;
            runnableC12987rx22.f56594w = false;
            runnableC12987rx22.f56595x = false;
            runnableC12987rx22.f56575d = false;
            f10495c = runnableC12987rx22;
            if (num != null) {
                int intValue = num.intValue();
                runnableC12987rx22.f56590s = intValue < 4 ? Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE : intValue * 1000;
            }
            if (d != null) {
                RunnableC12987rx2 runnableC12987rx23 = f10495c;
                double doubleValue = d.doubleValue();
                runnableC12987rx23.getClass();
                if (doubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    d2 = doubleValue;
                }
                runnableC12987rx23.f56589r = d2;
            }
            RunnableC12987rx2 runnableC12987rx24 = f10495c;
            runnableC12987rx24.f56592u = f10494b;
            runnableC12987rx24.m34032c(context);
        } catch (Throwable th) {
            EDebug.m27040l(th);
        }
    }
}
