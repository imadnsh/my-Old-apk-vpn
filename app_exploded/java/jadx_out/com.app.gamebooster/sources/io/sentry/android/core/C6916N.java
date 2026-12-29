package io.sentry.android.core;

import android.app.ApplicationExitInfo;
import android.content.Context;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import io.sentry.C6826L;
import io.sentry.C6885a;
import io.sentry.C7230k2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.cache.C6947b;
import io.sentry.android.core.internal.tombstone.C6976c;
import io.sentry.config.AbstractC7152a;
import io.sentry.util.AbstractC7386b;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import p000.C11437iV1;

/* renamed from: io.sentry.android.core.N */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6916N implements InterfaceC6914M {

    /* renamed from: a */
    public final Object f47748a;

    /* renamed from: b */
    public final Object f47749b;

    /* renamed from: c */
    public final Object f47750c;

    public /* synthetic */ C6916N(C7230k2 c7230k2, Object obj, Object obj2) {
        this.f47748a = c7230k2;
        this.f47749b = obj;
        this.f47750c = obj2;
    }

    @Override // io.sentry.android.core.InterfaceC6914M
    /* renamed from: a */
    public Long mo30684a() {
        return C6947b.m30804n((SentryAndroidOptions) this.f47748a, "last_tombstone_report", "Tombstone");
    }

    @Override // io.sentry.android.core.InterfaceC6914M
    /* renamed from: b */
    public boolean mo30685b() {
        return ((SentryAndroidOptions) this.f47748a).isReportHistoricalTombstones();
    }

    @Override // io.sentry.android.core.InterfaceC6914M
    /* renamed from: c */
    public C6916N mo30686c(ApplicationExitInfo applicationExitInfo, boolean z) {
        long timestamp;
        InputStream traceInputStream;
        long timestamp2;
        long timestamp3;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f47748a;
        try {
            boolean isAttachRawTombstone = sentryAndroidOptions.isAttachRawTombstone();
            traceInputStream = applicationExitInfo.getTraceInputStream();
            try {
                if (traceInputStream == null) {
                    ILogger logger = sentryAndroidOptions.getLogger();
                    EnumC7361t2 enumC7361t2 = EnumC7361t2.WARNING;
                    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_INSTANT;
                    timestamp3 = applicationExitInfo.getTimestamp();
                    logger.mo30505i(enumC7361t2, "No tombstone InputStream available for ApplicationExitInfo from %s", dateTimeFormatter.format(Instant.ofEpochMilli(timestamp3)));
                    if (traceInputStream == null) {
                        return null;
                    }
                    traceInputStream.close();
                    return null;
                }
                byte[] m31025M = isAttachRawTombstone ? AbstractC7152a.m31025M(traceInputStream) : null;
                C6976c c6976c = new C6976c(isAttachRawTombstone ? new ByteArrayInputStream(m31025M) : traceInputStream, sentryAndroidOptions.getInAppIncludes(), sentryAndroidOptions.getInAppExcludes(), ((Context) this.f47750c).getApplicationInfo().nativeLibraryDir);
                try {
                    C7230k2 m30827c = c6976c.m30827c();
                    c6976c.close();
                    traceInputStream.close();
                    timestamp2 = applicationExitInfo.getTimestamp();
                    m30827c.f48844p = new Date(timestamp2);
                    C6924R0 c6924r0 = new C6924R0(sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getLogger(), timestamp2, z);
                    C6826L m31265f = AbstractC7386b.m31265f(c6924r0);
                    if (m31025M != null) {
                        m31265f.f47469g = new C6885a(m31025M, "tombstone.pb", CommonGatewayClient.HEADER_PROTOBUF);
                    }
                    try {
                        C7230k2 m30728f = m30728f(timestamp2, m30827c, m31265f);
                        if (m30728f != null) {
                            m30827c = m30728f;
                        }
                    } catch (Throwable th) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to merge native event with tombstone, continuing without merge: %s", th.getMessage());
                    }
                    return new C6916N(m30827c, m31265f, c6924r0);
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            ILogger logger2 = sentryAndroidOptions.getLogger();
            EnumC7361t2 enumC7361t22 = EnumC7361t2.WARNING;
            DateTimeFormatter dateTimeFormatter2 = DateTimeFormatter.ISO_INSTANT;
            timestamp = applicationExitInfo.getTimestamp();
            logger2.mo30505i(enumC7361t22, "Failed to parse tombstone from %s: %s", dateTimeFormatter2.format(Instant.ofEpochMilli(timestamp)), th2.getMessage());
            return null;
        }
    }

    @Override // io.sentry.android.core.InterfaceC6914M
    /* renamed from: d */
    public int mo30687d() {
        return 5;
    }

    @Override // io.sentry.android.core.InterfaceC6914M
    /* renamed from: e */
    public void mo30688e(long j) {
        C6947b.m30805o((SentryAndroidOptions) this.f47748a, Long.valueOf(j), "last_tombstone_report", "Tombstone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02bb A[EDGE_INSN: B:121:0x02bb->B:17:0x02bb BREAK  A[LOOP:0: B:5:0x01e4->B:120:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x01ea  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.sentry.C7230k2 m30728f(long r24, io.sentry.C7230k2 r26, io.sentry.C6826L r27) {
        /*
            Method dump skipped, instructions count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C6916N.m30728f(long, io.sentry.k2, io.sentry.L):io.sentry.k2");
    }

    @Override // io.sentry.android.core.InterfaceC6914M
    public String getLabel() {
        return "Tombstone";
    }

    public C6916N(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.f47748a = sentryAndroidOptions;
        this.f47749b = new C11437iV1(sentryAndroidOptions);
        this.f47750c = context;
    }
}
