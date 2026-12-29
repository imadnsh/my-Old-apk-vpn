package com.safedk.android.utils;

/* renamed from: com.safedk.android.utils.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5661c {

    /* renamed from: a */
    private static final String f41136a = "GzipUtil";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ca A[Catch: IOException -> 0x00c6, TryCatch #4 {IOException -> 0x00c6, blocks: (B:42:0x00c2, B:31:0x00ca, B:33:0x00cf, B:35:0x00d4), top: B:41:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf A[Catch: IOException -> 0x00c6, TryCatch #4 {IOException -> 0x00c6, blocks: (B:42:0x00c2, B:31:0x00ca, B:33:0x00cf, B:35:0x00d4), top: B:41:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4 A[Catch: IOException -> 0x00c6, TRY_LEAVE, TryCatch #4 {IOException -> 0x00c6, blocks: (B:42:0x00c2, B:31:0x00ca, B:33:0x00cf, B:35:0x00d4), top: B:41:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m26830a(byte[] r11) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.utils.C5661c.m26830a(byte[]):java.lang.String");
    }

    /* renamed from: a */
    public static int m26828a(byte[] bArr, byte[] bArr2) {
        int[] m26833d = m26833d(bArr2);
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            while (i > 0 && bArr2[i] != bArr[i2]) {
                i = m26833d[i - 1];
            }
            if (bArr2[i] == bArr[i2]) {
                i++;
            }
            if (i == bArr2.length) {
                return (i2 - bArr2.length) + 1;
            }
        }
        return -1;
    }

    /* renamed from: d */
    private static int[] m26833d(byte[] bArr) {
        int[] iArr = new int[bArr.length];
        int i = 0;
        for (int i2 = 1; i2 < bArr.length; i2++) {
            while (i > 0 && bArr[i] != bArr[i2]) {
                i = iArr[i - 1];
            }
            if (bArr[i] == bArr[i2]) {
                i++;
            }
            iArr[i2] = i;
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] m26831b(byte[] r7) {
        /*
            if (r7 == 0) goto L8d
            int r0 = r7.length
            if (r0 != 0) goto L7
            goto L8d
        L7:
            boolean r0 = m26832c(r7)
            if (r0 != 0) goto Le
            return r7
        Le:
            r0 = 0
            r1 = 2
            r2 = 0
            java.util.zip.GZIPInputStream r3 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L59
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L59
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L59
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L59
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L52
            r5 = 1024(0x400, float:1.435E-42)
            int r7 = r7.length     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L52
            int r7 = r7 * 2
            int r7 = java.lang.Math.max(r5, r7)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L52
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L52
            r7 = 8192(0x2000, float:1.14794E-41)
            byte[] r7 = new byte[r7]     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L7d
        L2f:
            int r5 = r3.read(r7)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L7d
            r6 = -1
            if (r5 == r6) goto L3a
            r4.write(r7, r0, r5)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L7d
            goto L2f
        L3a:
            byte[] r7 = r4.toByteArray()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L7d
            if (r3 == 0) goto L45
            r3.close()     // Catch: java.io.IOException -> L44
            goto L45
        L44:
            r0 = move-exception
        L45:
            if (r4 == 0) goto L4c
            r4.close()     // Catch: java.io.IOException -> L4b
            goto L4c
        L4b:
            r0 = move-exception
        L4c:
            return r7
        L4d:
            r7 = move-exception
            goto L5c
        L4f:
            r7 = move-exception
            r4 = r2
            goto L7e
        L52:
            r7 = move-exception
            r4 = r2
            goto L5c
        L55:
            r7 = move-exception
            r3 = r2
            r4 = r3
            goto L7e
        L59:
            r7 = move-exception
            r3 = r2
            r4 = r3
        L5c:
            java.lang.String r5 = "GzipUtil"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L7d
            java.lang.String r6 = "Exception in unzipToBytes: "
            r1[r0] = r6     // Catch: java.lang.Throwable -> L7d
            r0 = 1
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L7d
            r1[r0] = r7     // Catch: java.lang.Throwable -> L7d
            com.safedk.android.utils.Logger.m26788d(r5, r1)     // Catch: java.lang.Throwable -> L7d
            if (r3 == 0) goto L75
            r3.close()     // Catch: java.io.IOException -> L74
            goto L75
        L74:
            r7 = move-exception
        L75:
            if (r4 == 0) goto L7c
            r4.close()     // Catch: java.io.IOException -> L7b
            goto L7c
        L7b:
            r7 = move-exception
        L7c:
            return r2
        L7d:
            r7 = move-exception
        L7e:
            if (r3 == 0) goto L85
            r3.close()     // Catch: java.io.IOException -> L84
            goto L85
        L84:
            r0 = move-exception
        L85:
            if (r4 == 0) goto L8c
            r4.close()     // Catch: java.io.IOException -> L8b
            goto L8c
        L8b:
            r0 = move-exception
        L8c:
            throw r7
        L8d:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot unzip null or empty bytes"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.utils.C5661c.m26831b(byte[]):byte[]");
    }

    /* renamed from: c */
    public static boolean m26832c(byte[] bArr) {
        return bArr[0] == 31 && bArr[1] == -117;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m26829a(java.lang.String r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.utils.C5661c.m26829a(java.lang.String):java.lang.String");
    }
}
