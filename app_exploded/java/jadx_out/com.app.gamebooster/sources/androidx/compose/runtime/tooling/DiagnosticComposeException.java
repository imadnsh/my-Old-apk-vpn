package androidx.compose.runtime.tooling;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC8207tz;
import p000.C1080QB;
import p000.C1213SB;
import p000.C12745qW0;
import p000.Uv2;
import p000.XO0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, m32050d2 = {"Landroidx/compose/runtime/tooling/DiagnosticComposeException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "runtime"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class DiagnosticComposeException extends RuntimeException {

    /* renamed from: a */
    public final C1080QB f20620a;

    public DiagnosticComposeException(C1080QB c1080qb) {
        this.f20620a = c1080qb;
        if (c1080qb.m5932a()) {
            return;
        }
        ArrayList m34728u = AbstractC13263th0.m34728u(c1080qb);
        int size = m34728u.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size];
        for (int i = 0; i < size; i++) {
            stackTraceElementArr[i] = new StackTraceElement("$$compose", "m$" + ((C1213SB) m34728u.get(i)).f13731a, "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        C1080QB c1080qb = this.f20620a;
        if (!c1080qb.m5932a()) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        int i = 0;
        if (c1080qb.m5932a()) {
            XO0 m7534x = Uv2.m7534x();
            C12745qW0 m34785G0 = AbstractC8207tz.m34785G0(c1080qb.f12288a);
            int size = m34785G0.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((C1213SB) m34785G0.get(i2)).getClass();
            }
            C12745qW0 m34785G02 = AbstractC8207tz.m34785G0(Uv2.m7518n(m7534x));
            int size2 = m34785G02.size();
            while (i < size2) {
                String str = (String) m34785G02.get(i);
                sb.append("\tat ");
                sb.append(str);
                sb.append('\n');
                i++;
            }
        } else {
            ArrayList m34728u = AbstractC13263th0.m34728u(c1080qb);
            int size3 = m34728u.size();
            while (i < size3) {
                C1213SB c1213sb = (C1213SB) m34728u.get(i);
                sb.append("\tat $$compose.m$");
                sb.append(c1213sb.f13731a);
                sb.append("(SourceFile:1)\n");
                i++;
            }
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}
