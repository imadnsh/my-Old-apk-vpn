package io.sentry.rrweb;

import java.util.Arrays;

/* renamed from: io.sentry.rrweb.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC7341b {

    /* renamed from: a */
    public EnumC7342c f49274a;

    /* renamed from: b */
    public long f49275b = System.currentTimeMillis();

    public AbstractC7341b(EnumC7342c enumC7342c) {
        this.f49274a = enumC7342c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC7341b)) {
            return false;
        }
        AbstractC7341b abstractC7341b = (AbstractC7341b) obj;
        return this.f49275b == abstractC7341b.f49275b && this.f49274a == abstractC7341b.f49274a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49274a, Long.valueOf(this.f49275b)});
    }
}
