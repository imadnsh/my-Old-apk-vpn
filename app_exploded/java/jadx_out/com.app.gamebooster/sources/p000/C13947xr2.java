package p000;

/* renamed from: xr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13947xr2 {
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004e, code lost:
    
        if (r0.equals("ws") == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059 A[Catch: URISyntaxException -> 0x0089, TryCatch #0 {URISyntaxException -> 0x0089, blocks: (B:3:0x0003, B:5:0x000e, B:14:0x002a, B:17:0x0038, B:18:0x0052, B:20:0x0059, B:23:0x0075, B:25:0x0031, B:28:0x003d, B:32:0x0048), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075 A[Catch: URISyntaxException -> 0x0089, TRY_LEAVE, TryCatch #0 {URISyntaxException -> 0x0089, blocks: (B:3:0x0003, B:5:0x000e, B:14:0x002a, B:17:0x0038, B:18:0x0052, B:20:0x0059, B:23:0x0075, B:25:0x0031, B:28:0x003d, B:32:0x0048), top: B:2:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m35887a(p000.C13947xr2 r5, java.lang.String r6) {
        /*
            r5.getClass()
            java.net.URI r5 = new java.net.URI     // Catch: java.net.URISyntaxException -> L89
            r5.<init>(r6)     // Catch: java.net.URISyntaxException -> L89
            java.lang.String r0 = r5.getScheme()     // Catch: java.net.URISyntaxException -> L89
            if (r0 == 0) goto L50
            int r1 = r0.hashCode()     // Catch: java.net.URISyntaxException -> L89
            r2 = 3804(0xedc, float:5.33E-42)
            java.lang.String r3 = "http"
            if (r1 == r2) goto L48
            r2 = 118039(0x1cd17, float:1.65408E-40)
            java.lang.String r4 = "https"
            if (r1 == r2) goto L3d
            r2 = 3213448(0x310888, float:4.503E-39)
            if (r1 == r2) goto L31
            r2 = 99617003(0x5f008eb, float:2.2572767E-35)
            if (r1 == r2) goto L2a
            goto L50
        L2a:
            boolean r0 = r0.equals(r4)     // Catch: java.net.URISyntaxException -> L89
            if (r0 != 0) goto L38
            goto L50
        L31:
            boolean r0 = r0.equals(r3)     // Catch: java.net.URISyntaxException -> L89
            if (r0 != 0) goto L38
            goto L50
        L38:
            java.lang.String r3 = r5.getScheme()     // Catch: java.net.URISyntaxException -> L89
            goto L52
        L3d:
            java.lang.String r1 = "wss"
            boolean r0 = r0.equals(r1)     // Catch: java.net.URISyntaxException -> L89
            if (r0 != 0) goto L46
            goto L50
        L46:
            r3 = r4
            goto L52
        L48:
            java.lang.String r1 = "ws"
            boolean r0 = r0.equals(r1)     // Catch: java.net.URISyntaxException -> L89
            if (r0 != 0) goto L52
        L50:
            java.lang.String r3 = ""
        L52:
            int r0 = r5.getPort()     // Catch: java.net.URISyntaxException -> L89
            r1 = -1
            if (r0 == r1) goto L75
            java.lang.String r0 = "%s://%s:%s"
            java.lang.String r1 = r5.getHost()     // Catch: java.net.URISyntaxException -> L89
            int r5 = r5.getPort()     // Catch: java.net.URISyntaxException -> L89
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.net.URISyntaxException -> L89
            java.lang.Object[] r5 = new java.lang.Object[]{r3, r1, r5}     // Catch: java.net.URISyntaxException -> L89
            r1 = 3
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)     // Catch: java.net.URISyntaxException -> L89
            java.lang.String r5 = java.lang.String.format(r0, r5)     // Catch: java.net.URISyntaxException -> L89
            return r5
        L75:
            java.lang.String r0 = "%s://%s"
            java.lang.String r5 = r5.getHost()     // Catch: java.net.URISyntaxException -> L89
            java.lang.Object[] r5 = new java.lang.Object[]{r3, r5}     // Catch: java.net.URISyntaxException -> L89
            r1 = 2
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r1)     // Catch: java.net.URISyntaxException -> L89
            java.lang.String r5 = java.lang.String.format(r0, r5)     // Catch: java.net.URISyntaxException -> L89
            return r5
        L89:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unable to set "
            java.lang.String r1 = " as default origin header"
            java.lang.String r6 = p000.AbstractC8323vk.m35203n(r0, r6, r1)
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13947xr2.m35887a(xr2, java.lang.String):java.lang.String");
    }
}
