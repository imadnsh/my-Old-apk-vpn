package io.sentry.android.core;

import io.sentry.util.AbstractC7386b;
import java.util.Arrays;

/* renamed from: io.sentry.android.core.P0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6921P0 {

    /* renamed from: a */
    public final Integer f47779a;

    /* renamed from: b */
    public final Boolean f47780b;

    public C6921P0(Integer num, Boolean bool) {
        this.f47779a = num;
        this.f47780b = bool;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6921P0)) {
            return false;
        }
        C6921P0 c6921p0 = (C6921P0) obj;
        return AbstractC7386b.m31268i(this.f47779a, c6921p0.f47779a) && AbstractC7386b.m31268i(this.f47780b, c6921p0.f47780b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f47779a, this.f47780b});
    }
}
