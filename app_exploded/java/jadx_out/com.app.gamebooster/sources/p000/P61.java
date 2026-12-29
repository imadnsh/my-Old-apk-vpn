package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class P61 {

    /* renamed from: a */
    public final InterfaceC12348o30 f11345a;

    public P61(InterfaceC12348o30 interfaceC12348o30) {
        this.f11345a = interfaceC12348o30;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        if (r3 == null) goto L17;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m5539a() {
        /*
            r9 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "Failed to run ping: "
            r2 = 1
            r3 = 0
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.lang.String r5 = "ping"
            java.lang.String r6 = "-c"
            java.lang.String r7 = "1"
            java.lang.String r8 = "8.8.8.8"
            java.lang.String[] r5 = new java.lang.String[]{r5, r6, r7, r8}     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.lang.Process r3 = r4.exec(r5)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.io.InputStream r4 = r3.getInputStream()     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.lang.String r5 = "getInputStream(...)"
            p000.AbstractC10379bz0.m10864p(r4, r5)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.nio.charset.Charset r5 = p000.AbstractC6595fw.f45310a     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            r6.<init>(r4, r5)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            r5 = 8192(0x2000, float:1.14794E-41)
            r4.<init>(r6, r5)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.lang.String r4 = p000.Uv2.m7497c0(r4)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.lang.String r5 = "\n"
            java.lang.String[] r5 = new java.lang.String[]{r5}     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            r6 = 6
            java.util.List r4 = p000.AbstractC13814x12.m35612X0(r4, r5, r6)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.lang.Object r4 = p000.AbstractC8207tz.m34798T0(r2, r4)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            if (r4 != 0) goto L49
            goto L5d
        L49:
            java.lang.String r5 = "time="
            java.lang.String[] r5 = new java.lang.String[]{r5}     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.util.List r4 = p000.AbstractC13814x12.m35612X0(r4, r5, r6)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.lang.Object r4 = p000.AbstractC8207tz.m34798T0(r2, r4)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L63
            if (r4 != 0) goto L5c
            goto L5d
        L5c:
            r0 = r4
        L5d:
            r3.destroy()
            goto L7c
        L61:
            r0 = move-exception
            goto L85
        L63:
            r4 = move-exception
            java.lang.String r5 = "ShellPing"
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L61
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L61
            r6.append(r4)     // Catch: java.lang.Throwable -> L61
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L61
            io.sentry.android.core.AbstractC6925S.m30751h(r5, r1)     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto L7c
            goto L5d
        L7c:
            int r0 = r0.length()
            if (r0 <= 0) goto L83
            goto L84
        L83:
            r2 = 0
        L84:
            return r2
        L85:
            if (r3 == 0) goto L8a
            r3.destroy()
        L8a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.P61.m5539a():boolean");
    }
}
