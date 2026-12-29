package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.config.AbstractC7152a;

/* renamed from: io.sentry.protocol.w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7307w implements InterfaceC6831M0 {

    /* renamed from: b */
    public static final C7307w f49159b = new C7307w("00000000-0000-0000-0000-000000000000".replace("-", ""));

    /* renamed from: a */
    public volatile String f49160a;

    public C7307w(String str) {
        String str2 = str.equals("0000-0000") ? "00000000-0000-0000-0000-000000000000" : str;
        if (str2.length() != 32 && str2.length() != 36) {
            throw new IllegalArgumentException("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: ".concat(str));
        }
        this.f49160a = str2.length() == 36 ? str2.replace("-", "") : str2;
    }

    /* renamed from: a */
    public final String m31222a() {
        String str;
        String str2 = this.f49160a;
        if (str2 != null) {
            return str2;
        }
        synchronized (this) {
            try {
                str = this.f49160a;
                if (str == null) {
                    str = AbstractC7152a.m31052v();
                    this.f49160a = str;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7307w.class != obj.getClass()) {
            return false;
        }
        return m31222a().equals(((C7307w) obj).m31222a());
    }

    public final int hashCode() {
        return m31222a().hashCode();
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.mo30640n(m31222a());
    }

    public final String toString() {
        return m31222a();
    }
}
