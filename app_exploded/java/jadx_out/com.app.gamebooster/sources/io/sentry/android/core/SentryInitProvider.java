package io.sentry.android.core;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import io.sentry.AbstractC6855S1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SentryInitProvider extends AbstractC6932Z {
    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        if (SentryInitProvider.class.getName().equals(providerInfo.authority)) {
            throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
        }
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onCreate() {
        /*
            r7 = this;
            io.sentry.android.core.performance.C7013g.m30852e(r7)
            io.sentry.android.core.T r0 = new io.sentry.android.core.T
            r1 = 1
            r0.<init>(r1)
            android.content.Context r1 = r7.getContext()
            r2 = 0
            if (r1 != 0) goto L1d
            io.sentry.t2 r1 = io.sentry.EnumC7361t2.FATAL
            java.lang.String r3 = "App. Context from ContentProvider is null"
            java.lang.Object[] r4 = new java.lang.Object[r2]
            r0.mo30505i(r1, r3, r4)
            io.sentry.android.core.performance.C7013g.m30853f(r7)
            return r2
        L1d:
            r3 = 1
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L44
            r5 = 33
            if (r4 < r5) goto L2d
            vy2 r4 = io.sentry.android.core.AbstractC6925S.f47791d     // Catch: java.lang.Throwable -> L44
            java.lang.Object r4 = r4.m35260g(r1)     // Catch: java.lang.Throwable -> L44
            android.content.pm.ApplicationInfo r4 = (android.content.pm.ApplicationInfo) r4     // Catch: java.lang.Throwable -> L44
            goto L35
        L2d:
            vy2 r4 = io.sentry.android.core.AbstractC6925S.f47792e     // Catch: java.lang.Throwable -> L44
            java.lang.Object r4 = r4.m35260g(r1)     // Catch: java.lang.Throwable -> L44
            android.content.pm.ApplicationInfo r4 = (android.content.pm.ApplicationInfo) r4     // Catch: java.lang.Throwable -> L44
        L35:
            if (r4 == 0) goto L3a
            android.os.Bundle r4 = r4.metaData     // Catch: java.lang.Throwable -> L44
            goto L3b
        L3a:
            r4 = 0
        L3b:
            if (r4 == 0) goto L46
            java.lang.String r5 = "io.sentry.auto-init"
            boolean r4 = io.sentry.android.core.AbstractC6925S.m30761r(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L44
            goto L50
        L44:
            r4 = move-exception
            goto L48
        L46:
            r4 = r3
            goto L50
        L48:
            io.sentry.t2 r5 = io.sentry.EnumC7361t2.ERROR
            java.lang.String r6 = "Failed to read auto-init from android manifest metadata."
            r0.mo30504f(r5, r6, r4)
            goto L46
        L50:
            if (r4 == 0) goto La9
            java.lang.String r4 = r1.getPackageName()
            java.lang.String r5 = ".test"
            boolean r4 = r4.endsWith(r5)
            if (r4 == 0) goto L95
            java.lang.String r4 = "activity"
            java.lang.Object r4 = r1.getSystemService(r4)     // Catch: java.lang.Throwable -> L95
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4     // Catch: java.lang.Throwable -> L95
            java.util.List r4 = r4.getAppTasks()     // Catch: java.lang.Throwable -> L95
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L95
        L6e:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L95
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L95
            android.app.ActivityManager$AppTask r5 = (android.app.ActivityManager.AppTask) r5     // Catch: java.lang.Throwable -> L95
            android.app.ActivityManager$RecentTaskInfo r5 = r5.getTaskInfo()     // Catch: java.lang.Throwable -> L95
            android.content.Intent r5 = io.sentry.android.core.AbstractC6920P.m30737b(r5)     // Catch: java.lang.Throwable -> L95
            android.content.ComponentName r5 = r5.getComponent()     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L6e
            java.lang.String r5 = r5.getClassName()     // Catch: java.lang.Throwable -> L95
            java.lang.String r6 = "androidx.compose.ui.tooling.PreviewActivity"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L6e
            r2 = r3
        L95:
            if (r2 != 0) goto La9
            io.sentry.android.core.x0 r2 = new io.sentry.android.core.x0
            r4 = 0
            r2.<init>(r4)
            io.sentry.android.core.AbstractC7035z0.m30894b(r1, r2, r0)
            io.sentry.r2 r0 = io.sentry.C7319r2.m31227d()
            java.lang.String r1 = "AutoInit"
            r0.m31228a(r1)
        La9:
            io.sentry.android.core.performance.C7013g.m30853f(r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.SentryInitProvider.onCreate():boolean");
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        AbstractC6855S1.m30599b();
    }
}
