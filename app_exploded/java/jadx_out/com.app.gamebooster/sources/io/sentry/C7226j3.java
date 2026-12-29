package io.sentry;

import io.sentry.util.AbstractC7399o;
import io.sentry.util.AbstractC7402r;
import java.util.Objects;

/* renamed from: io.sentry.j3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7226j3 implements InterfaceC6831M0 {

    /* renamed from: b */
    public static final C7226j3 f48839b = new C7226j3("00000000-0000-0000-0000-000000000000".replace("-", "").substring(0, 16));

    /* renamed from: a */
    public volatile String f48840a;

    public C7226j3(String str) {
        Objects.requireNonNull(str, "value is required");
        this.f48840a = str;
    }

    /* renamed from: a */
    public final String m31148a() {
        String str;
        String str2 = this.f48840a;
        if (str2 != null) {
            return str2;
        }
        synchronized (this) {
            try {
                str = this.f48840a;
                if (str == null) {
                    byte[] bArr = new byte[8];
                    AbstractC7399o.m31303a().m31299b(bArr);
                    byte b = (byte) (bArr[6] & 15);
                    bArr[6] = b;
                    bArr[6] = (byte) (b | 64);
                    long j = 0;
                    for (int i = 0; i < 8; i++) {
                        j = (j << 8) | (bArr[i] & 255);
                    }
                    char[] cArr = new char[16];
                    AbstractC7402r.m31309a(cArr, j);
                    String str3 = new String(cArr);
                    this.f48840a = str3;
                    str = str3;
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
        if (obj == null || C7226j3.class != obj.getClass()) {
            return false;
        }
        return m31148a().equals(((C7226j3) obj).m31148a());
    }

    public final int hashCode() {
        return m31148a().hashCode();
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.mo30640n(m31148a());
    }

    public final String toString() {
        return m31148a();
    }
}
