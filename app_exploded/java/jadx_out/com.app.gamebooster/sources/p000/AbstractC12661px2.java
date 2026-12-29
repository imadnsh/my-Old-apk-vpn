package p000;

import android.content.Context;
import android.util.Log;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.Server;
import com.speedchecker.android.sdk.Public.SpeedTestListener;
import com.speedchecker.android.sdk.Public.SpeedTestOptions;
import com.speedchecker.android.sdk.SpeedcheckerSDK;
import java.net.MalformedURLException;
import java.net.URL;

/* renamed from: px2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12661px2 {

    /* renamed from: a */
    public static SpeedTestListener f55231a;

    /* renamed from: b */
    public static RunnableC13153sy2 f55232b;

    /* renamed from: a */
    public static void m33455a(Context context, Server server, SpeedTestOptions speedTestOptions) {
        try {
            if (!AbstractC10684dr2.m28923a(context).f60821b) {
                EDebug.m27038l("SpeedTest - permission denied!");
                Log.d(EDebug.VISIBLE_LOG_TAG, "04 - permission denied!");
                return;
            }
            if (AbstractC10684dr2.m28924b() && !SpeedcheckerSDK.hasRequiredPermissions(context).booleanValue()) {
                EDebug.m27038l("SpeedTest - need full location permission!");
                Log.d(EDebug.VISIBLE_LOG_TAG, "04 - need full location permissions!");
                return;
            }
            Oz2.m5474b().m5478d(context, Lz2.f9073e, null);
            if (f55231a == null) {
                Log.e(EDebug.VISIBLE_LOG_TAG, "Can't start Speedtest without SpeedTestListener. Please, override SpeedTestListener before.");
                return;
            }
            RunnableC13153sy2 runnableC13153sy2 = f55232b;
            if (runnableC13153sy2 != null && runnableC13153sy2 != null) {
                EDebug.m27038l("!!! SpeedTest::stopTest()");
                runnableC13153sy2.f57430d = true;
            }
            RunnableC13153sy2 runnableC13153sy22 = new RunnableC13153sy2(server);
            f55232b = runnableC13153sy22;
            runnableC13153sy22.f57427a = speedTestOptions;
            if (speedTestOptions == null) {
                runnableC13153sy22.f57427a = new SpeedTestOptions();
            }
            RunnableC13153sy2 runnableC13153sy23 = f55232b;
            runnableC13153sy23.f57436j = f55231a;
            runnableC13153sy23.m34512c(context);
        } catch (Throwable th) {
            EDebug.m27040l(th);
        }
    }

    /* renamed from: b */
    public static void m33456b(Context context, String str, String str2, SpeedTestOptions speedTestOptions) {
        Server server = new Server();
        server.f41267Id = 0;
        try {
            server.Domain = new URL(str).getHost();
        } catch (MalformedURLException e) {
            EDebug.m27040l(e);
        }
        server.CustomDownloadURL = str;
        server.CustomUploadURL = str2;
        m33455a(context, server, speedTestOptions);
    }
}
