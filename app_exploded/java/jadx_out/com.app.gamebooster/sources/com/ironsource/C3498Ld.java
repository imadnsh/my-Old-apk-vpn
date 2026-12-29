package com.ironsource;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC1204S2;
import p000.AbstractC8272uz;
import p000.C12994s00;
import p000.C6552fG;

/* renamed from: com.ironsource.Ld */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3498Ld implements InterfaceC3414H1 {

    /* renamed from: a */
    public static final C3498Ld f28892a = new C3498Ld();

    /* renamed from: b */
    private static final int f28893b = 0;

    /* renamed from: c */
    private static final int f28894c = 0;

    private C3498Ld() {
    }

    /* renamed from: b */
    private final C3432I1 m18959b(ApplicationExitInfo applicationExitInfo) {
        long timestamp;
        int importance;
        String description;
        int reason;
        int reason2;
        String processName;
        timestamp = applicationExitInfo.getTimestamp();
        importance = applicationExitInfo.getImportance();
        description = applicationExitInfo.getDescription();
        if (description == null) {
            description = "";
        }
        reason = applicationExitInfo.getReason();
        reason2 = applicationExitInfo.getReason();
        boolean z = reason2 == 6;
        processName = applicationExitInfo.getProcessName();
        AbstractC10379bz0.m10864p(processName, "getProcessName(...)");
        return new C3432I1(timestamp, importance, description, reason, z, processName, new C6552fG(applicationExitInfo, 13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final StackTraceElement[] m18960c(ApplicationExitInfo applicationExitInfo) {
        return f28892a.m18958a(applicationExitInfo);
    }

    @Override // com.ironsource.InterfaceC3414H1
    /* renamed from: a */
    public List<C3432I1> mo18502a() {
        Context applicationContext;
        int i = Build.VERSION.SDK_INT;
        C12994s00 c12994s00 = C12994s00.f56619a;
        return (i >= 30 && (applicationContext = ContextProvider.getInstance().getApplicationContext()) != null) ? m18957a(applicationContext) : c12994s00;
    }

    /* renamed from: a */
    private final List<C3432I1> m18957a(Context context) {
        List historicalProcessExitReasons;
        int reason;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        C12994s00 c12994s00 = C12994s00.f56619a;
        if (activityManager == null) {
            return c12994s00;
        }
        try {
            historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 0);
            AbstractC10379bz0.m10864p(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : historicalProcessExitReasons) {
                reason = AbstractC1204S2.m6585i(obj).getReason();
                if (reason != 5) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ApplicationExitInfo m6585i = AbstractC1204S2.m6585i(it.next());
                C3498Ld c3498Ld = f28892a;
                AbstractC10379bz0.m10862n(m6585i);
                arrayList2.add(c3498Ld.m18959b(m6585i));
            }
            return arrayList2;
        } catch (Throwable th) {
            IronLog.INTERNAL.error("anr reporter: failed to read exit reasons: " + th);
            return c12994s00;
        }
    }

    /* renamed from: a */
    private final StackTraceElement[] m18958a(ApplicationExitInfo applicationExitInfo) {
        InputStream traceInputStream;
        StackTraceElement[] m18998a;
        try {
            traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null && (m18998a = C3504M1.f28930a.m18998a(traceInputStream)) != null) {
                return m18998a;
            }
            return new StackTraceElement[0];
        } catch (Throwable th) {
            IronLog.INTERNAL.error("anr reporter: failed to read trace: " + th);
            return new StackTraceElement[0];
        }
    }
}
