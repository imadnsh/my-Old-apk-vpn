package p000;

import android.net.Uri;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.FileDataSource$FileDataSourceException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class T60 extends AbstractC7696mm {

    /* renamed from: e */
    public RandomAccessFile f14407e;

    /* renamed from: f */
    public Uri f14408f;

    /* renamed from: g */
    public long f14409g;

    /* renamed from: h */
    public boolean f14410h;

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        this.f14408f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f14407e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new FileDataSource$FileDataSourceException(e, 2000);
            }
        } finally {
            this.f14407e = null;
            if (this.f14410h) {
                this.f14410h = false;
                m32532k();
            }
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        return this.f14408f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        if (r1 != false) goto L39;
     */
    @Override // p000.InterfaceC0955OJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long open(p000.C1221SJ r9) {
        /*
            r8 = this;
            android.net.Uri r0 = r9.f13780a
            long r1 = r9.f13785f
            r8.f14408f = r0
            r8.m32533l()
            r3 = 2000(0x7d0, float:2.803E-42)
            r4 = 2006(0x7d6, float:2.811E-42)
            java.io.RandomAccessFile r5 = new java.io.RandomAccessFile     // Catch: java.lang.RuntimeException -> L55 java.lang.SecurityException -> L57 java.io.FileNotFoundException -> L59
            java.lang.String r6 = r0.getPath()     // Catch: java.lang.RuntimeException -> L55 java.lang.SecurityException -> L57 java.io.FileNotFoundException -> L59
            java.lang.Object r6 = androidx.media3.common.util.Assertions.checkNotNull(r6)     // Catch: java.lang.RuntimeException -> L55 java.lang.SecurityException -> L57 java.io.FileNotFoundException -> L59
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.RuntimeException -> L55 java.lang.SecurityException -> L57 java.io.FileNotFoundException -> L59
            java.lang.String r7 = "r"
            r5.<init>(r6, r7)     // Catch: java.lang.RuntimeException -> L55 java.lang.SecurityException -> L57 java.io.FileNotFoundException -> L59
            r8.f14407e = r5
            r5.seek(r1)     // Catch: java.io.IOException -> L33
            long r4 = r9.f13786g     // Catch: java.io.IOException -> L33
            r6 = -1
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L35
            java.io.RandomAccessFile r0 = r8.f14407e     // Catch: java.io.IOException -> L33
            long r4 = r0.length()     // Catch: java.io.IOException -> L33
            long r4 = r4 - r1
            goto L35
        L33:
            r9 = move-exception
            goto L4f
        L35:
            r8.f14409g = r4     // Catch: java.io.IOException -> L33
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L46
            r0 = 1
            r8.f14410h = r0
            r8.m32534m(r9)
            long r0 = r8.f14409g
            return r0
        L46:
            androidx.media3.datasource.FileDataSource$FileDataSourceException r9 = new androidx.media3.datasource.FileDataSource$FileDataSourceException
            r0 = 2008(0x7d8, float:2.814E-42)
            r1 = 0
            r9.<init>(r0, r1, r1)
            throw r9
        L4f:
            androidx.media3.datasource.FileDataSource$FileDataSourceException r0 = new androidx.media3.datasource.FileDataSource$FileDataSourceException
            r0.<init>(r9, r3)
            throw r0
        L55:
            r9 = move-exception
            goto L5b
        L57:
            r9 = move-exception
            goto L61
        L59:
            r9 = move-exception
            goto L67
        L5b:
            androidx.media3.datasource.FileDataSource$FileDataSourceException r0 = new androidx.media3.datasource.FileDataSource$FileDataSourceException
            r0.<init>(r9, r3)
            throw r0
        L61:
            androidx.media3.datasource.FileDataSource$FileDataSourceException r0 = new androidx.media3.datasource.FileDataSource$FileDataSourceException
            r0.<init>(r9, r4)
            throw r0
        L67:
            java.lang.String r1 = r0.getQuery()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L94
            java.lang.String r1 = r0.getFragment()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L94
            androidx.media3.datasource.FileDataSource$FileDataSourceException r0 = new androidx.media3.datasource.FileDataSource$FileDataSourceException
            int r1 = androidx.media3.common.util.Util.SDK_INT
            r2 = 21
            if (r1 < r2) goto L8e
            java.lang.Throwable r1 = r9.getCause()
            boolean r1 = p000.R60.m6198a(r1)
            if (r1 == 0) goto L8e
            goto L90
        L8e:
            r4 = 2005(0x7d5, float:2.81E-42)
        L90:
            r0.<init>(r9, r4)
            throw r0
        L94:
            androidx.media3.datasource.FileDataSource$FileDataSourceException r1 = new androidx.media3.datasource.FileDataSource$FileDataSourceException
            java.lang.String r2 = r0.getPath()
            java.lang.String r3 = r0.getQuery()
            java.lang.String r0 = r0.getFragment()
            java.lang.String r4 = ",query="
            java.lang.String r5 = ",fragment="
            java.lang.String r6 = "uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path="
            java.lang.StringBuilder r2 = p000.AbstractC13186t92.m34593k(r6, r2, r4, r3, r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 1004(0x3ec, float:1.407E-42)
            r1.<init>(r2, r0, r9)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.T60.open(SJ):long");
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (this.f14409g == 0) {
            return -1;
        }
        try {
            int read = ((RandomAccessFile) Util.castNonNull(this.f14407e)).read(bArr, i, (int) Math.min(this.f14409g, i2));
            if (read > 0) {
                this.f14409g -= read;
                m32531j(read);
            }
            return read;
        } catch (IOException e) {
            throw new FileDataSource$FileDataSourceException(e, 2000);
        }
    }
}
