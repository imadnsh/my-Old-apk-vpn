package io.sentry;

import com.adjust.sdk.Constants;
import io.sentry.hints.InterfaceC7191f;
import io.sentry.hints.InterfaceC7193h;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.util.AbstractC7386b;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import p000.O02;

/* renamed from: io.sentry.q1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7313q1 extends AbstractC7426z {

    /* renamed from: i */
    public static final Charset f49184i = Charset.forName(Constants.ENCODING);

    /* renamed from: e */
    public final InterfaceC7182h0 f49185e;

    /* renamed from: f */
    public final InterfaceC6873X f49186f;

    /* renamed from: g */
    public final InterfaceC7251n0 f49187g;

    /* renamed from: h */
    public final ILogger f49188h;

    public C7313q1(InterfaceC7182h0 interfaceC7182h0, InterfaceC6873X interfaceC6873X, InterfaceC7251n0 interfaceC7251n0, ILogger iLogger, long j, int i) {
        super(interfaceC7182h0, iLogger, j, i);
        AbstractC7386b.m31279t(interfaceC7182h0, "Scopes are required.");
        this.f49185e = interfaceC7182h0;
        AbstractC7386b.m31279t(interfaceC6873X, "Envelope reader is required.");
        this.f49186f = interfaceC6873X;
        AbstractC7386b.m31279t(interfaceC7251n0, "Serializer is required.");
        this.f49187g = interfaceC7251n0;
        AbstractC7386b.m31279t(iLogger, "Logger is required.");
        this.f49188h = iLogger;
    }

    /* renamed from: c */
    public static /* synthetic */ void m31223c(C7313q1 c7313q1, File file, InterfaceC7193h interfaceC7193h) {
        ILogger iLogger = c7313q1.f49188h;
        if (interfaceC7193h.mo30794a()) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            iLogger.mo30505i(EnumC7361t2.ERROR, "Failed to delete: %s", file.getAbsolutePath());
        } catch (RuntimeException e) {
            iLogger.mo30503d(EnumC7361t2.ERROR, e, "Failed to delete: %s", file.getAbsolutePath());
        }
    }

    @Override // io.sentry.AbstractC7426z
    /* renamed from: a */
    public final boolean mo30446a(String str) {
        return (str == null || str.startsWith("session") || str.startsWith("previous_session") || str.startsWith("startup_crash")) ? false : true;
    }

    @Override // io.sentry.AbstractC7426z
    /* renamed from: b */
    public final void mo30447b(File file, C6826L c6826l) {
        boolean mo30446a = mo30446a(file.getName());
        ILogger iLogger = this.f49188h;
        try {
            if (!mo30446a) {
                iLogger.mo30505i(EnumC7361t2.DEBUG, "File '%s' should be ignored.", file.getAbsolutePath());
                return;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    C7213c mo30443a = this.f49186f.mo30443a(bufferedInputStream);
                    if (mo30443a == null) {
                        iLogger.mo30505i(EnumC7361t2.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                    } else {
                        m31225e(mo30443a, c6826l);
                        iLogger.mo30505i(EnumC7361t2.DEBUG, "File '%s' is done.", file.getAbsolutePath());
                    }
                    bufferedInputStream.close();
                    Object m30524b = c6826l.m30524b("sentry:typeCheckHint");
                    if (!InterfaceC7193h.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) || m30524b == null) {
                        AbstractC7386b.m31275p(InterfaceC7193h.class, m30524b, iLogger);
                    } else {
                        m31223c(this, file, (InterfaceC7193h) m30524b);
                    }
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                iLogger.mo30504f(EnumC7361t2.ERROR, "Error processing envelope.", e);
                Object m30524b2 = c6826l.m30524b("sentry:typeCheckHint");
                if (!InterfaceC7193h.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) || m30524b2 == null) {
                    AbstractC7386b.m31275p(InterfaceC7193h.class, m30524b2, iLogger);
                } else {
                    m31223c(this, file, (InterfaceC7193h) m30524b2);
                }
            }
        } catch (Throwable th3) {
            Object m30524b3 = c6826l.m30524b("sentry:typeCheckHint");
            if (!InterfaceC7193h.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) || m30524b3 == null) {
                AbstractC7386b.m31275p(InterfaceC7193h.class, m30524b3, iLogger);
            } else {
                m31223c(this, file, (InterfaceC7193h) m30524b3);
            }
            throw th3;
        }
    }

    /* renamed from: d */
    public final O02 m31224d(C7254n3 c7254n3) {
        String str;
        ILogger iLogger = this.f49188h;
        if (c7254n3 != null && (str = c7254n3.f48892g) != null) {
            try {
                Double valueOf = Double.valueOf(Double.parseDouble(str));
                if (AbstractC7386b.m31274o(valueOf, false)) {
                    String str2 = c7254n3.f48893h;
                    if (str2 != null) {
                        Double valueOf2 = Double.valueOf(Double.parseDouble(str2));
                        if (AbstractC7386b.m31274o(valueOf2, false)) {
                            return new O02(Boolean.TRUE, valueOf, valueOf2);
                        }
                    }
                    return AbstractC7386b.m31261b(new O02(Boolean.TRUE, valueOf));
                }
                iLogger.mo30505i(EnumC7361t2.ERROR, "Invalid sample rate parsed from TraceContext: %s", str);
            } catch (Exception unused) {
                iLogger.mo30505i(EnumC7361t2.ERROR, "Unable to parse sample rate from TraceContext: %s", str);
            }
        }
        return new O02(Boolean.TRUE, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0272 A[ADDED_TO_REGION] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31225e(io.sentry.internal.debugmeta.C7213c r21, io.sentry.C6826L r22) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C7313q1.m31225e(io.sentry.internal.debugmeta.c, io.sentry.L):void");
    }

    /* renamed from: f */
    public final boolean m31226f(C6826L c6826l) {
        Object m30524b = c6826l.m30524b("sentry:typeCheckHint");
        if (m30524b instanceof InterfaceC7191f) {
            return ((InterfaceC7191f) m30524b).mo30797d();
        }
        AbstractC7386b.m31275p(InterfaceC7191f.class, m30524b, this.f49188h);
        return true;
    }
}
