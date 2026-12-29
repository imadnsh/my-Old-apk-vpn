package com.safedk.android.p017a;

import androidx.media3.common.C1848C;
import com.adjust.sdk.Constants;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.net.MalformedURLException;
import java.net.UnknownHostException;

/* renamed from: com.safedk.android.a.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class RunnableC5509b implements Runnable {

    /* renamed from: a */
    private static final String f38568a = "ConfigDownload";

    /* renamed from: b */
    private static final int f38569b = 2;

    /* renamed from: c */
    private static final int[] f38570c = {60000, 300000};

    /* renamed from: d */
    private C5512e f38571d;

    /* renamed from: e */
    private final String f38572e;

    /* renamed from: f */
    private final String f38573f;

    public RunnableC5509b(C5512e c5512e, String str, String str2) {
        this.f38571d = new C5512e();
        this.f38571d = c5512e;
        this.f38572e = str;
        this.f38573f = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00cf  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.p017a.RunnableC5509b.run():void");
    }

    /* renamed from: a */
    private String m25156a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Constants.ENCODING);
            char[] cArr = new char[C1848C.DEFAULT_BUFFER_SEGMENT_SIZE];
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read == -1) {
                    break;
                }
                sb.append(cArr, 0, read);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            Logger.m26790e(f38568a, "Failed to read configuration from input stream", e);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        if (r1 == null) goto L36;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int m25155a(com.safedk.android.p017a.C5513f r10) throws java.io.IOException, java.net.HttpRetryException {
        /*
            r9 = this;
            int r0 = r10.m25175b()
            java.lang.String r1 = "ConfigDownload"
            r2 = 2
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.String r4 = "response code = "
            r5 = 0
            r3[r5] = r4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r6 = 1
            r3[r6] = r4
            com.safedk.android.utils.Logger.m26788d(r1, r3)
            r1 = 0
            r3 = 300(0x12c, float:4.2E-43)
            if (r0 >= r3) goto L87
            java.io.InputStream r3 = r10.m25183e()     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> L4d java.io.IOException -> L66
            java.lang.String r1 = r9.m25156a(r3)     // Catch: java.lang.Throwable -> L42 java.lang.Throwable -> L45 java.io.IOException -> L48
            java.lang.String r4 = "ConfigDownload"
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L42 java.lang.Throwable -> L45 java.io.IOException -> L48
            java.lang.String r8 = "response = "
            r7[r5] = r8     // Catch: java.lang.Throwable -> L42 java.lang.Throwable -> L45 java.io.IOException -> L48
            r7[r6] = r1     // Catch: java.lang.Throwable -> L42 java.lang.Throwable -> L45 java.io.IOException -> L48
            com.safedk.android.utils.Logger.m26788d(r4, r7)     // Catch: java.lang.Throwable -> L42 java.lang.Throwable -> L45 java.io.IOException -> L48
            com.safedk.android.a.e r4 = r9.f38571d     // Catch: java.lang.Throwable -> L42 java.lang.Throwable -> L45 java.io.IOException -> L48
            java.lang.String r10 = r9.m25158b(r10)     // Catch: java.lang.Throwable -> L42 java.lang.Throwable -> L45 java.io.IOException -> L48
            r4.m25168a(r1, r10)     // Catch: java.lang.Throwable -> L42 java.lang.Throwable -> L45 java.io.IOException -> L48
            if (r3 == 0) goto L94
            r3.close()
            goto L94
        L42:
            r10 = move-exception
            r1 = r3
            goto L81
        L45:
            r10 = move-exception
            r1 = r3
            goto L4e
        L48:
            r10 = move-exception
            r1 = r3
            goto L67
        L4b:
            r10 = move-exception
            goto L81
        L4d:
            r10 = move-exception
        L4e:
            java.lang.String r3 = "ConfigDownload"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L4b
            java.lang.String r4 = "Caught exception"
            r2[r5] = r4     // Catch: java.lang.Throwable -> L4b
            r2[r6] = r10     // Catch: java.lang.Throwable -> L4b
            com.safedk.android.utils.Logger.m26790e(r3, r2)     // Catch: java.lang.Throwable -> L4b
            com.safedk.android.analytics.reporters.CrashReporter r2 = new com.safedk.android.analytics.reporters.CrashReporter     // Catch: java.lang.Throwable -> L4b
            r2.<init>()     // Catch: java.lang.Throwable -> L4b
            r2.caughtException(r10)     // Catch: java.lang.Throwable -> L4b
            if (r1 == 0) goto L94
            goto L7d
        L66:
            r10 = move-exception
        L67:
            java.lang.String r3 = "ConfigDownload"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L4b
            java.lang.String r4 = "Failed to get response from server"
            r2[r5] = r4     // Catch: java.lang.Throwable -> L4b
            r2[r6] = r10     // Catch: java.lang.Throwable -> L4b
            com.safedk.android.utils.Logger.m26790e(r3, r2)     // Catch: java.lang.Throwable -> L4b
            com.safedk.android.a.e r10 = r9.f38571d     // Catch: java.lang.Throwable -> L4b
            java.lang.String r2 = "Failed to read data from connection"
            r10.m25167a(r2)     // Catch: java.lang.Throwable -> L4b
            if (r1 == 0) goto L94
        L7d:
            r1.close()
            goto L94
        L81:
            if (r1 == 0) goto L86
            r1.close()
        L86:
            throw r10
        L87:
            r2 = 304(0x130, float:4.26E-43)
            if (r0 != r2) goto L95
            com.safedk.android.a.e r2 = r9.f38571d
            java.lang.String r10 = r9.m25158b(r10)
            r2.m25168a(r1, r10)
        L94:
            return r0
        L95:
            java.io.InputStream r10 = r10.m25185g()
            java.lang.String r1 = r9.m25156a(r10)
            com.safedk.android.a.e r2 = r9.f38571d
            r2.m25167a(r1)
            if (r10 == 0) goto La7
            r10.close()
        La7:
            java.net.HttpRetryException r10 = new java.net.HttpRetryException
            r10.<init>(r1, r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.p017a.RunnableC5509b.m25155a(com.safedk.android.a.f):int");
    }

    /* renamed from: a */
    private int m25154a(int i) {
        return f38570c[i];
    }

    /* renamed from: a */
    private boolean m25157a(Exception exc) {
        if (exc.getClass().isInstance(InterruptedIOException.class) || exc.getClass().isInstance(UnknownHostException.class) || exc.getClass().isInstance(MalformedURLException.class)) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    private String m25158b(C5513f c5513f) {
        return c5513f.m25176b("ETag");
    }
}
