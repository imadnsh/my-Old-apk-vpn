package io.sentry.android.core.anr;

import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.cache.tape.AbstractC7142f;
import io.sentry.cache.tape.C7138b;
import io.sentry.cache.tape.C7140d;
import io.sentry.cache.tape.C7145i;
import io.sentry.hints.C7195j;
import java.io.File;
import java.io.IOException;

/* renamed from: io.sentry.android.core.anr.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6939d implements AutoCloseable {

    /* renamed from: a */
    public final AbstractC7142f f47899a;

    public C6939d(C6864U2 c6864u2, File file) {
        C7145i c7145i;
        ILogger logger = c6864u2.getLogger();
        try {
            try {
                try {
                    c7145i = new C7145i(file, C7145i.m30987h0(file, true), 120, true);
                } finally {
                }
            } catch (IOException unused) {
                if (!file.delete()) {
                    throw new IOException("Could not delete file");
                }
                try {
                    c7145i = new C7145i(file, C7145i.m30987h0(file, true), 120, true);
                } finally {
                }
            }
        } catch (IOException e) {
            logger.mo30504f(EnumC7361t2.ERROR, "Failed to create stacktrace queue", e);
            c7145i = null;
        }
        if (c7145i == null) {
            this.f47899a = new C7138b();
        } else {
            this.f47899a = new C7140d(c7145i, new C7195j());
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f47899a.close();
    }
}
