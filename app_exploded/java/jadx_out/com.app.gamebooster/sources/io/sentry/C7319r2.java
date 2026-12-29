package io.sentry;

import io.sentry.protocol.C7308x;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: io.sentry.r2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7319r2 {

    /* renamed from: c */
    public static volatile C7319r2 f49204c;

    /* renamed from: d */
    public static final C7385a f49205d = new C7385a();

    /* renamed from: e */
    public static volatile Boolean f49206e = null;

    /* renamed from: f */
    public static final C7385a f49207f = new C7385a();

    /* renamed from: a */
    public final CopyOnWriteArraySet f49208a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public final CopyOnWriteArraySet f49209b = new CopyOnWriteArraySet();

    /* renamed from: d */
    public static C7319r2 m31227d() {
        if (f49204c == null) {
            C7385a c7385a = f49205d;
            c7385a.m31259c();
            try {
                if (f49204c == null) {
                    f49204c = new C7319r2();
                }
                c7385a.close();
            } catch (Throwable th) {
                try {
                    c7385a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return f49204c;
    }

    /* renamed from: a */
    public final void m31228a(String str) {
        AbstractC7386b.m31279t(str, "integration is required.");
        this.f49208a.add(str);
    }

    /* renamed from: b */
    public final void m31229b(String str, String str2) {
        AbstractC7386b.m31279t(str2, "version is required.");
        this.f49209b.add(new C7308x(str, str2));
        C7385a c7385a = f49207f;
        c7385a.m31259c();
        try {
            f49206e = null;
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: c */
    public final boolean m31230c(ILogger iLogger) {
        Boolean bool = f49206e;
        if (bool != null) {
            return bool.booleanValue();
        }
        C7385a c7385a = f49207f;
        c7385a.m31259c();
        try {
            Iterator it = this.f49209b.iterator();
            boolean z = false;
            while (it.hasNext()) {
                C7308x c7308x = (C7308x) it.next();
                if (c7308x.f49161a.startsWith("maven:io.sentry:") && !"8.55.0".equalsIgnoreCase(c7308x.f49162b)) {
                    iLogger.mo30505i(EnumC7361t2.ERROR, "The Sentry SDK has been configured with mixed versions. Expected %s to match core SDK version %s but was %s", c7308x.f49161a, "8.55.0", c7308x.f49162b);
                    z = true;
                }
            }
            if (z) {
                EnumC7361t2 enumC7361t2 = EnumC7361t2.ERROR;
                iLogger.mo30505i(enumC7361t2, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.mo30505i(enumC7361t2, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.mo30505i(enumC7361t2, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
                iLogger.mo30505i(enumC7361t2, "^^^^^^^^^^^^^^^^^^^^^^^^^^^^", new Object[0]);
            }
            f49206e = Boolean.valueOf(z);
            c7385a.close();
            return z;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
