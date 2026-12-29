package com.vungle.ads.internal.util;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.os.Process;
import android.os.storage.StorageManager;
import android.webkit.URLUtil;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import java.io.File;
import p000.AbstractC10379bz0;
import p000.B70;
import p000.C14155z70;
import p000.C70;
import p000.F70;

/* renamed from: com.vungle.ads.internal.util.b0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC6342b0 {
    /* renamed from: a */
    public static boolean m28504a() {
        return false;
    }

    /* renamed from: a */
    public static boolean m28505a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return URLUtil.isHttpsUrl(str) || URLUtil.isHttpUrl(str);
    }

    /* renamed from: a */
    public static long m28503a(Context context) {
        long j;
        AbstractC10379bz0.m10865q(context, "context");
        try {
            Object systemService = context.getSystemService("storagestats");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
            StorageStats queryStatsForUid = ((StorageStatsManager) systemService).queryStatsForUid(StorageManager.UUID_DEFAULT, Process.myUid());
            AbstractC10379bz0.m10864p(queryStatsForUid, "storageStatsManager.quer…myUid()\n                )");
            return queryStatsForUid.getAppBytes() + queryStatsForUid.getDataBytes();
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Error reading host app data size: ");
            m17298a.append(e.getMessage());
            AbstractC6363v.m28588b("HostAppSize", m17298a.toString());
            long j2 = 0;
            try {
                File file = new File(context.getApplicationInfo().dataDir, "app_webview");
                if (file.exists() && file.exists()) {
                    C14155z70 c14155z70 = new C14155z70(new B70(0, file, C70.f1604a));
                    j = 0;
                    while (c14155z70.hasNext()) {
                        File file2 = (File) c14155z70.next();
                        if (file2.isFile()) {
                            j += file2.length();
                        }
                    }
                } else {
                    j = 0;
                }
                try {
                    File cacheDir = context.getCacheDir();
                    if (!cacheDir.exists()) {
                        return j;
                    }
                    File m2107x0 = F70.m2107x0(cacheDir);
                    if (m2107x0.exists()) {
                        C14155z70 c14155z702 = new C14155z70(new B70(0, m2107x0, C70.f1604a));
                        while (c14155z702.hasNext()) {
                            File file3 = (File) c14155z702.next();
                            if (file3.isFile()) {
                                j2 += file3.length();
                            }
                        }
                    }
                    return j + j2;
                } catch (Exception e2) {
                    e = e2;
                    j2 = j;
                    boolean z2 = AbstractC6364w.f42790a;
                    StringBuilder m17298a2 = AbstractC3251l.m17298a("Error reading WebView data size: ");
                    m17298a2.append(e.getMessage());
                    AbstractC6363v.m28588b("WebViewSize", m17298a2.toString());
                    return j2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
    }
}
