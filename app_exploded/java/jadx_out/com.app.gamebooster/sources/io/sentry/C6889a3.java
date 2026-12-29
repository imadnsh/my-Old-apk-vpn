package io.sentry;

import io.sentry.exception.InvalidSentryTraceHeaderException;
import io.sentry.protocol.C7307w;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: io.sentry.a3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6889a3 {

    /* renamed from: d */
    public static final Pattern f47631d = Pattern.compile("^[ \\t]*([0-9a-f]{32})-([0-9a-f]{16})(-[01])?[ \\t]*$", 2);

    /* renamed from: a */
    public final C7307w f47632a;

    /* renamed from: b */
    public final C7226j3 f47633b;

    /* renamed from: c */
    public final Boolean f47634c;

    public C6889a3(C7307w c7307w, C7226j3 c7226j3, Boolean bool) {
        this.f47632a = c7307w;
        this.f47633b = c7226j3;
        this.f47634c = bool;
    }

    /* renamed from: a */
    public final String m30683a() {
        C7226j3 c7226j3 = this.f47633b;
        C7307w c7307w = this.f47632a;
        Boolean bool = this.f47634c;
        if (bool == null) {
            return c7307w + "-" + c7226j3;
        }
        return c7307w + "-" + c7226j3 + "-" + (bool.booleanValue() ? "1" : "0");
    }

    public C6889a3(String str) {
        Matcher matcher = f47631d.matcher(str);
        if (matcher.matches()) {
            this.f47632a = new C7307w(matcher.group(1));
            this.f47633b = new C7226j3(matcher.group(2));
            String group = matcher.group(3);
            this.f47634c = group != null ? Boolean.valueOf("1".equals(group.substring(1))) : null;
            return;
        }
        throw new InvalidSentryTraceHeaderException("sentry-trace header does not conform to expected format: ".concat(str), null);
    }
}
