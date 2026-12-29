package io.sentry.android.core;

import android.app.ApplicationExitInfo;
import io.sentry.C6819J0;
import io.sentry.C6826L;
import io.sentry.C6885a;
import io.sentry.C7230k2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.cache.C6947b;
import io.sentry.android.core.internal.threaddump.C6971a;
import io.sentry.android.core.internal.threaddump.C6972b;
import io.sentry.android.core.internal.threaddump.C6973c;
import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7284c;
import io.sentry.protocol.C7287f;
import io.sentry.protocol.C7297p;
import io.sentry.transport.InterfaceC7369h;
import io.sentry.util.AbstractC7386b;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import p000.C8097sN;

/* renamed from: io.sentry.android.core.A */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6890A implements InterfaceC7369h, InterfaceC6914M {

    /* renamed from: a */
    public final SentryAndroidOptions f47635a;

    @Override // io.sentry.android.core.InterfaceC6914M
    /* renamed from: a */
    public Long mo30684a() {
        return C6947b.m30804n(this.f47635a, "last_anr_report", "ANR");
    }

    @Override // io.sentry.android.core.InterfaceC6914M
    /* renamed from: b */
    public boolean mo30685b() {
        return this.f47635a.isReportHistoricalAnrs();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.android.core.InterfaceC6914M
    /* renamed from: c */
    public C6916N mo30686c(ApplicationExitInfo applicationExitInfo, boolean z) {
        long timestamp;
        int importance;
        C8097sN c8097sN;
        byte[] bArr;
        String applicationExitInfo2;
        InputStream traceInputStream;
        SentryAndroidOptions sentryAndroidOptions = this.f47635a;
        timestamp = applicationExitInfo.getTimestamp();
        importance = applicationExitInfo.getImportance();
        boolean z2 = importance != 100;
        try {
            traceInputStream = applicationExitInfo.getTraceInputStream();
            try {
                if (traceInputStream == null) {
                    c8097sN = new C8097sN(EnumC6898E.NO_DUMP);
                    traceInputStream = traceInputStream;
                    if (traceInputStream != null) {
                        traceInputStream.close();
                        traceInputStream = traceInputStream;
                    }
                } else {
                    byte[] m31025M = AbstractC7152a.m31025M(traceInputStream);
                    traceInputStream.close();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m31025M)));
                        try {
                            ArrayList arrayList = new ArrayList();
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                C6971a c6971a = new C6971a();
                                c6971a.f48016a = readLine;
                                arrayList.add(c6971a);
                            }
                            C6972b c6972b = new C6972b(arrayList);
                            C6973c c6973c = new C6973c(sentryAndroidOptions, z2);
                            c6973c.m30825d(c6972b);
                            ArrayList arrayList2 = c6973c.f48039f;
                            ArrayList arrayList3 = new ArrayList(c6973c.f48038e.values());
                            C7284c c7284c = (C7284c) c6973c.f48040g.f47566b;
                            if (arrayList2.isEmpty()) {
                                c8097sN = new C8097sN(EnumC6898E.NO_DUMP);
                                bufferedReader.close();
                                traceInputStream = bufferedReader;
                            } else {
                                C8097sN c8097sN2 = new C8097sN(EnumC6898E.DUMP, m31025M, arrayList2, arrayList3, c7284c, 7);
                                bufferedReader.close();
                                c8097sN = c8097sN2;
                                traceInputStream = bufferedReader;
                            }
                        } finally {
                        }
                    } catch (Throwable th) {
                        sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to parse ANR thread dump", th);
                        EnumC6898E enumC6898E = EnumC6898E.ERROR;
                        c8097sN = new C8097sN(enumC6898E, m31025M);
                        traceInputStream = enumC6898E;
                    }
                }
            } finally {
            }
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to read ANR thread dump", th2);
            c8097sN = new C8097sN(EnumC6898E.NO_DUMP);
        }
        EnumC6898E enumC6898E2 = (EnumC6898E) c8097sN.f56938b;
        if (enumC6898E2 == EnumC6898E.NO_DUMP) {
            ILogger logger = sentryAndroidOptions.getLogger();
            EnumC7361t2 enumC7361t2 = EnumC7361t2.WARNING;
            applicationExitInfo2 = applicationExitInfo.toString();
            logger.mo30505i(enumC7361t2, "Not reporting ANR event as there was no thread dump for the ANR %s", applicationExitInfo2);
            return null;
        }
        C6894C c6894c = new C6894C(sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getLogger(), timestamp, z, z2);
        C6826L m31265f = AbstractC7386b.m31265f(c6894c);
        C7230k2 c7230k2 = new C7230k2();
        if (enumC6898E2 == EnumC6898E.ERROR) {
            C7297p c7297p = new C7297p();
            c7297p.f49101a = "Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub.";
            c7230k2.f48845q = c7297p;
        } else if (enumC6898E2 == EnumC6898E.DUMP) {
            c7230k2.f48847s = new C6819J0((List) c8097sN.f56940d);
            ArrayList arrayList4 = (ArrayList) c8097sN.f56941e;
            if (arrayList4 != null) {
                C7287f c7287f = new C7287f();
                c7287f.m31219b(arrayList4);
                c7230k2.f47596n = c7287f;
            }
            C7284c c7284c2 = (C7284c) c8097sN.f56942f;
            if (c7284c2 != null) {
                c7230k2.f47584b.mo31167l(c7284c2, "art");
            }
        }
        c7230k2.f48849u = EnumC7361t2.FATAL;
        c7230k2.f48844p = new Date(timestamp);
        if (sentryAndroidOptions.isAttachAnrThreadDump() && (bArr = (byte[]) c8097sN.f56939c) != null) {
            m31265f.f47468f = new C6885a(bArr, "thread-dump.txt", "text/plain");
        }
        return new C6916N(c7230k2, m31265f, c6894c);
    }

    @Override // io.sentry.android.core.InterfaceC6914M
    /* renamed from: d */
    public int mo30687d() {
        return 6;
    }

    @Override // io.sentry.android.core.InterfaceC6914M
    /* renamed from: e */
    public void mo30688e(long j) {
        C6947b.m30805o(this.f47635a, Long.valueOf(j), "last_anr_report", "ANR");
    }

    @Override // io.sentry.android.core.InterfaceC6914M
    public String getLabel() {
        return "ANR";
    }

    @Override // io.sentry.transport.InterfaceC7369h
    public boolean isConnected() {
        int i = AbstractC7034z.f48289a[this.f47635a.getConnectionStatusProvider().mo30618z().ordinal()];
        return i == 1 || i == 2 || i == 3;
    }
}
