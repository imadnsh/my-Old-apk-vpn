package p000;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* renamed from: cG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10428cG1 implements Serializable {

    /* renamed from: a */
    public final Pattern f22355a;

    public C10428cG1(String str) {
        Pattern compile = Pattern.compile(str);
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        this.f22355a = compile;
    }

    /* renamed from: a */
    public final boolean m11015a(String str) {
        AbstractC10379bz0.m10865q(str, "input");
        return this.f22355a.matcher(str).find();
    }

    /* renamed from: b */
    public final C13071sW0 m11016b(CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "input");
        Matcher matcher = this.f22355a.matcher(charSequence);
        AbstractC10379bz0.m10864p(matcher, "matcher(...)");
        if (matcher.find(0)) {
            return new C13071sW0(matcher, charSequence);
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m11017c(CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "input");
        return this.f22355a.matcher(charSequence).matches();
    }

    /* renamed from: d */
    public final String m11018d(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "input");
        String replaceAll = this.f22355a.matcher(str).replaceAll(str2);
        AbstractC10379bz0.m10864p(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    /* renamed from: e */
    public final String m11019e(String str, Function1 function1) {
        AbstractC10379bz0.m10865q(str, "input");
        C13071sW0 m11016b = m11016b(str);
        if (m11016b == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        do {
            Matcher matcher = m11016b.f57039a;
            sb.append((CharSequence) str, i, C10987fk0.m29598w0(matcher.start(), matcher.end()).f62137a);
            sb.append((CharSequence) function1.invoke(m11016b));
            i = C10987fk0.m29598w0(matcher.start(), matcher.end()).f62138b + 1;
            m11016b = m11016b.m34263a();
            if (i >= length) {
                break;
            }
        } while (m11016b != null);
        if (i < length) {
            sb.append((CharSequence) str, i, length);
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    public final String toString() {
        String pattern = this.f22355a.toString();
        AbstractC10379bz0.m10864p(pattern, "toString(...)");
        return pattern;
    }

    public C10428cG1(String str, int i) {
        EnumC10592dG1[] enumC10592dG1Arr = EnumC10592dG1.f43272a;
        Pattern compile = Pattern.compile(str, 66);
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        this.f22355a = compile;
    }
}
