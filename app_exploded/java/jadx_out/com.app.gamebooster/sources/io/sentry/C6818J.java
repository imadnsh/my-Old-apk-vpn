package io.sentry;

import java.util.Objects;
import java.util.regex.Pattern;

/* renamed from: io.sentry.J */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6818J {

    /* renamed from: a */
    public final String f47449a;

    /* renamed from: b */
    public final Pattern f47450b;

    public C6818J(String str) {
        Pattern pattern;
        this.f47449a = str;
        try {
            pattern = Pattern.compile(str);
        } catch (Throwable unused) {
            AbstractC6855S1.m30601d().mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "Only using filter string for String comparison as it could not be parsed as regex: %s", str);
            pattern = null;
        }
        this.f47450b = pattern;
    }

    public final boolean equals(Object obj) {
        if (obj == null || C6818J.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f47449a, ((C6818J) obj).f47449a);
    }

    public final int hashCode() {
        return Objects.hash(this.f47449a);
    }
}
