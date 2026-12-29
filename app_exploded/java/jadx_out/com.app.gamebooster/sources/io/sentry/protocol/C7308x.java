package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: io.sentry.protocol.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7308x implements InterfaceC6831M0 {

    /* renamed from: a */
    public final String f49161a;

    /* renamed from: b */
    public final String f49162b;

    /* renamed from: c */
    public HashMap f49163c;

    public C7308x(String str, String str2) {
        this.f49161a = str;
        AbstractC7386b.m31279t(str2, "version is required.");
        this.f49162b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7308x.class == obj.getClass()) {
            C7308x c7308x = (C7308x) obj;
            if (Objects.equals(this.f49161a, c7308x.f49161a) && Objects.equals(this.f49162b, c7308x.f49162b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f49161a, this.f49162b);
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("name").mo30640n(this.f49161a);
        interfaceC7263p1.mo30639l("version").mo30640n(this.f49162b);
        HashMap hashMap = this.f49163c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49163c.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
