package io.sentry;

import io.sentry.hints.InterfaceC7193h;
import io.sentry.util.AbstractC7386b;
import java.io.File;

/* renamed from: io.sentry.E */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6798E extends AbstractC7426z {

    /* renamed from: e */
    public final InterfaceC7182h0 f47365e;

    /* renamed from: f */
    public final InterfaceC7251n0 f47366f;

    /* renamed from: g */
    public final ILogger f47367g;

    public C6798E(InterfaceC7182h0 interfaceC7182h0, InterfaceC7251n0 interfaceC7251n0, ILogger iLogger, long j, int i) {
        super(interfaceC7182h0, iLogger, j, i);
        AbstractC7386b.m31279t(interfaceC7182h0, "Scopes are required.");
        this.f47365e = interfaceC7182h0;
        AbstractC7386b.m31279t(interfaceC7251n0, "Serializer is required.");
        this.f47366f = interfaceC7251n0;
        AbstractC7386b.m31279t(iLogger, "Logger is required.");
        this.f47367g = iLogger;
    }

    /* renamed from: c */
    public static void m30445c(C6798E c6798e, File file, InterfaceC7193h interfaceC7193h) {
        ILogger iLogger = c6798e.f47367g;
        if (interfaceC7193h.mo30794a()) {
            iLogger.mo30505i(EnumC7361t2.INFO, "File not deleted since retry was marked. %s.", file.getAbsolutePath());
            return;
        }
        try {
            if (!file.delete()) {
                iLogger.mo30505i(EnumC7361t2.ERROR, "Failed to delete '%s' %s", file.getAbsolutePath(), "after trying to capture it");
            }
        } catch (Throwable th) {
            iLogger.mo30503d(EnumC7361t2.ERROR, th, "Failed to delete '%s' %s", file.getAbsolutePath(), "after trying to capture it");
        }
        iLogger.mo30505i(EnumC7361t2.DEBUG, "Deleted file %s.", file.getAbsolutePath());
    }

    @Override // io.sentry.AbstractC7426z
    /* renamed from: a */
    public final boolean mo30446a(String str) {
        return str.endsWith(".envelope");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0140, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0117, code lost:
    
        m30445c(r8, r9, (io.sentry.hints.InterfaceC7193h) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0163, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0160, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0115, code lost:
    
        if (r2 != null) goto L56;
     */
    @Override // io.sentry.AbstractC7426z
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo30447b(java.io.File r9, io.sentry.C6826L r10) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C6798E.mo30447b(java.io.File, io.sentry.L):void");
    }
}
