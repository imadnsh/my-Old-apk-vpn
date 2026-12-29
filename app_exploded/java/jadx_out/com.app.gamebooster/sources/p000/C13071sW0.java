package p000;

import java.util.regex.Matcher;

/* renamed from: sW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13071sW0 implements InterfaceC12582pW0 {

    /* renamed from: a */
    public final Matcher f57039a;

    /* renamed from: b */
    public final CharSequence f57040b;

    /* renamed from: c */
    public final C12908rW0 f57041c;

    /* renamed from: d */
    public C12745qW0 f57042d;

    public C13071sW0(Matcher matcher, CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "input");
        this.f57039a = matcher;
        this.f57040b = charSequence;
        this.f57041c = new C12908rW0(this, 0);
    }

    /* renamed from: a */
    public final C13071sW0 m34263a() {
        Matcher matcher = this.f57039a;
        int end = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f57040b;
        if (end > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        AbstractC10379bz0.m10864p(matcher2, "matcher(...)");
        if (matcher2.find(end)) {
            return new C13071sW0(matcher2, charSequence);
        }
        return null;
    }
}
