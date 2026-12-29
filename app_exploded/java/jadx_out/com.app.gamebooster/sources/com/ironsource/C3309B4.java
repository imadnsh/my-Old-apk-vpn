package com.ironsource;

import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;

/* renamed from: com.ironsource.B4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3309B4 {

    /* renamed from: a */
    private final Throwable f28112a;

    /* renamed from: b */
    private final String f28113b;

    /* renamed from: c */
    private final boolean f28114c;

    public C3309B4(Throwable th) {
        AbstractC10379bz0.m10865q(th, "throwable");
        this.f28112a = th;
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = th.getStackTrace();
        AbstractC10379bz0.m10864p(stackTrace, "getStackTrace(...)");
        sb.append(th.toString());
        sb.append(System.lineSeparator());
        boolean z = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(stackTraceElement.toString());
            sb.append(";" + System.lineSeparator());
            String stackTraceElement2 = stackTraceElement.toString();
            AbstractC10379bz0.m10864p(stackTraceElement2, "toString(...)");
            String m17890e = C3327C4.m17884d().m17890e();
            AbstractC10379bz0.m10864p(m17890e, "getKeyword(...)");
            if (AbstractC13814x12.m35631y0(stackTraceElement2, m17890e, false)) {
                z = true;
            }
        }
        Throwable cause = this.f28112a.getCause();
        if (cause != null) {
            sb.append("--CAUSE");
            sb.append(System.lineSeparator());
            sb.append(cause.toString());
            sb.append(System.lineSeparator());
            StackTraceElement[] stackTrace2 = cause.getStackTrace();
            AbstractC10379bz0.m10864p(stackTrace2, "getStackTrace(...)");
            for (StackTraceElement stackTraceElement3 : stackTrace2) {
                sb.append(stackTraceElement3.toString());
                sb.append(";" + System.lineSeparator());
                String stackTraceElement4 = stackTraceElement3.toString();
                AbstractC10379bz0.m10864p(stackTraceElement4, "toString(...)");
                String m17890e2 = C3327C4.m17884d().m17890e();
                AbstractC10379bz0.m10864p(m17890e2, "getKeyword(...)");
                if (AbstractC13814x12.m35631y0(stackTraceElement4, m17890e2, false)) {
                    z = true;
                }
            }
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        this.f28113b = sb2;
        this.f28114c = z;
    }

    /* renamed from: a */
    public final Throwable m17797a() {
        return this.f28112a;
    }

    /* renamed from: b */
    public final String m17798b() {
        return this.f28113b;
    }

    /* renamed from: c */
    public final Throwable m17799c() {
        return this.f28112a;
    }

    /* renamed from: d */
    public final boolean m17800d() {
        return this.f28114c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3309B4) && AbstractC10379bz0.m10859k(this.f28112a, ((C3309B4) obj).f28112a);
    }

    public int hashCode() {
        return this.f28112a.hashCode();
    }

    public String toString() {
        return "CrashReportWrapper(throwable=" + this.f28112a + ")";
    }

    /* renamed from: a */
    public final C3309B4 m17796a(Throwable th) {
        AbstractC10379bz0.m10865q(th, "throwable");
        return new C3309B4(th);
    }

    /* renamed from: a */
    public static /* synthetic */ C3309B4 m17795a(C3309B4 c3309b4, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = c3309b4.f28112a;
        }
        return c3309b4.m17796a(th);
    }
}
