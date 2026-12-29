package io.sentry.clientreport;

import io.sentry.util.AbstractC7386b;
import java.util.Arrays;

/* renamed from: io.sentry.clientreport.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7148c {

    /* renamed from: a */
    public final String f48648a;

    /* renamed from: b */
    public final String f48649b;

    public C7148c(String str, String str2) {
        this.f48648a = str;
        this.f48649b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7148c)) {
            return false;
        }
        C7148c c7148c = (C7148c) obj;
        return AbstractC7386b.m31268i(this.f48648a, c7148c.f48648a) && AbstractC7386b.m31268i(this.f48649b, c7148c.f48649b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f48648a, this.f48649b});
    }
}
