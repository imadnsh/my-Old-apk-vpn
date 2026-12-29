package com.adjust.sdk.sig;

/* renamed from: com.adjust.sdk.sig.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC2394g {

    /* renamed from: a */
    public static final int f22993a;

    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    static {
        /*
            r0 = 0
            java.lang.String r1 = "kotlinx.serialization.json.pool.size"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L69
            int r2 = r1.length()     // Catch: java.lang.Throwable -> L4f
            if (r2 != 0) goto L11
            goto L69
        L11:
            r3 = 0
            char r4 = r1.charAt(r3)     // Catch: java.lang.Throwable -> L4f
            r5 = 48
            r6 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r4 >= r5) goto L31
            r5 = 1
            if (r2 != r5) goto L21
            goto L69
        L21:
            r7 = 43
            if (r4 == r7) goto L2e
            r6 = 45
            if (r4 == r6) goto L2a
            goto L69
        L2a:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r5
            goto L33
        L2e:
            r4 = r5
            r5 = r3
            goto L33
        L31:
            r4 = r3
            r5 = r4
        L33:
            r7 = -59652323(0xfffffffffc71c71d, float:-5.0215282E36)
            r8 = r7
        L37:
            if (r4 >= r2) goto L5c
            char r9 = r1.charAt(r4)     // Catch: java.lang.Throwable -> L4f
            r10 = 10
            int r9 = java.lang.Character.digit(r9, r10)     // Catch: java.lang.Throwable -> L4f
            if (r9 >= 0) goto L46
            goto L69
        L46:
            if (r3 >= r8) goto L51
            if (r8 != r7) goto L69
            int r8 = r6 / 10
            if (r3 >= r8) goto L51
            goto L69
        L4f:
            r1 = move-exception
            goto L6b
        L51:
            int r3 = r3 * 10
            int r10 = r6 + r9
            if (r3 >= r10) goto L58
            goto L69
        L58:
            int r3 = r3 - r9
            int r4 = r4 + 1
            goto L37
        L5c:
            if (r5 == 0) goto L63
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L4f
            goto L71
        L63:
            int r1 = -r3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L4f
            goto L71
        L69:
            r1 = r0
            goto L71
        L6b:
            com.adjust.sdk.sig.j2 r2 = new com.adjust.sdk.sig.j2
            r2.<init>(r1)
            r1 = r2
        L71:
            boolean r2 = r1 instanceof com.adjust.sdk.sig.C2412j2
            if (r2 == 0) goto L77
            goto L78
        L77:
            r0 = r1
        L78:
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L81
            int r0 = r0.intValue()
            goto L83
        L81:
            r0 = 2097152(0x200000, float:2.938736E-39)
        L83:
            com.adjust.sdk.sig.AbstractC2394g.f22993a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adjust.sdk.sig.AbstractC2394g.<clinit>():void");
    }
}
