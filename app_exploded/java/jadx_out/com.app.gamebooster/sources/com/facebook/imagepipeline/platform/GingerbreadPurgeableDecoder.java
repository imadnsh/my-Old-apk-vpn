package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.MemoryFile;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import com.facebook.webpsupport.WebpBitmapFactoryImpl;
import java.io.FileDescriptor;
import java.io.OutputStream;
import java.lang.reflect.Method;
import p000.AbstractC12646ps2;
import p000.AbstractC1676ZI;
import p000.AbstractC1922az;
import p000.C0025AN;
import p000.C11607jZ0;
import p000.C11748kO0;
import p000.C12965rq1;
import p000.InterfaceC7679mV;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class GingerbreadPurgeableDecoder extends DalvikPurgeableDecoder {

    /* renamed from: d */
    public static Method f26745d;

    /* renamed from: c */
    public final WebpBitmapFactoryImpl f26746c;

    @InterfaceC7679mV
    public GingerbreadPurgeableDecoder() {
        WebpBitmapFactoryImpl webpBitmapFactoryImpl = null;
        if (!AbstractC12646ps2.f55153a) {
            try {
                webpBitmapFactoryImpl = (WebpBitmapFactoryImpl) WebpBitmapFactoryImpl.class.newInstance();
            } catch (Throwable unused) {
            }
            AbstractC12646ps2.f55153a = true;
        }
        this.f26746c = webpBitmapFactoryImpl;
    }

    /* renamed from: f */
    public static MemoryFile m16120f(C0025AN c0025an, int i, byte[] bArr) {
        OutputStream outputStream;
        C11748kO0 c11748kO0;
        C12965rq1 c12965rq1 = null;
        OutputStream outputStream2 = null;
        MemoryFile memoryFile = new MemoryFile(null, (bArr == null ? 0 : bArr.length) + i);
        memoryFile.allowPurging(false);
        try {
            C12965rq1 c12965rq12 = new C12965rq1((C11607jZ0) c0025an.m169p());
            try {
                c11748kO0 = new C11748kO0(c12965rq12, i);
                try {
                    outputStream2 = memoryFile.getOutputStream();
                    outputStream2.getClass();
                    byte[] bArr2 = new byte[4096];
                    while (true) {
                        int read = c11748kO0.read(bArr2);
                        if (read == -1) {
                            break;
                        }
                        outputStream2.write(bArr2, 0, read);
                    }
                    if (bArr != null) {
                        memoryFile.writeBytes(bArr, 0, i, bArr.length);
                    }
                    c0025an.close();
                    AbstractC1922az.m10493b(c12965rq12);
                    AbstractC1922az.m10493b(c11748kO0);
                    AbstractC1922az.m10492a(outputStream2);
                    return memoryFile;
                } catch (Throwable th) {
                    th = th;
                    outputStream = outputStream2;
                    c12965rq1 = c12965rq12;
                    c0025an.close();
                    AbstractC1922az.m10493b(c12965rq1);
                    AbstractC1922az.m10493b(c11748kO0);
                    AbstractC1922az.m10492a(outputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
                c11748kO0 = null;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
            c11748kO0 = null;
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    /* renamed from: b */
    public final Bitmap mo16114b(C0025AN c0025an, BitmapFactory.Options options) {
        return m16121g(c0025an, ((C11607jZ0) c0025an.m169p()).m31624p(), null, options);
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    /* renamed from: c */
    public final Bitmap mo16115c(C0025AN c0025an, int i, BitmapFactory.Options options) {
        return m16121g(c0025an, i, DalvikPurgeableDecoder.m16113d(i, c0025an) ? null : DalvikPurgeableDecoder.f26737b, options);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap m16121g(p000.C0025AN r2, int r3, byte[] r4, android.graphics.BitmapFactory.Options r5) {
        /*
            r1 = this;
            r0 = 0
            android.os.MemoryFile r2 = m16120f(r2, r3, r4)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            java.io.FileDescriptor r3 = r1.m16122h(r2)     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            com.facebook.webpsupport.WebpBitmapFactoryImpl r4 = r1.f26746c     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            if (r4 == 0) goto L1f
            android.graphics.Bitmap r3 = com.facebook.webpsupport.WebpBitmapFactoryImpl.hookDecodeFileDescriptor(r3, r0, r5)     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            java.lang.String r4 = "BitmapFactory returned null"
            p000.AbstractC8978Ga2.m2708n(r3, r4)     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            r2.close()
            return r3
        L1a:
            r3 = move-exception
            r0 = r2
            goto L2f
        L1d:
            r3 = move-exception
            goto L2b
        L1f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            java.lang.String r4 = "WebpBitmapFactory is null"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
        L27:
            r3 = move-exception
            goto L2f
        L29:
            r3 = move-exception
            r2 = r0
        L2b:
            p000.AbstractC1676ZI.m8914N(r3)     // Catch: java.lang.Throwable -> L1a
            throw r0     // Catch: java.lang.Throwable -> L1a
        L2f:
            if (r0 == 0) goto L34
            r0.close()
        L34:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.platform.GingerbreadPurgeableDecoder.m16121g(AN, int, byte[], android.graphics.BitmapFactory$Options):android.graphics.Bitmap");
    }

    /* renamed from: h */
    public final FileDescriptor m16122h(MemoryFile memoryFile) {
        Method method;
        try {
            synchronized (this) {
                if (f26745d == null) {
                    try {
                        f26745d = MemoryFile.class.getDeclaredMethod("getFileDescriptor", null);
                    } catch (Exception e) {
                        AbstractC1676ZI.m8914N(e);
                        throw null;
                    }
                }
                method = f26745d;
            }
            Object invoke = method.invoke(memoryFile, null);
            invoke.getClass();
            return (FileDescriptor) invoke;
        } catch (Exception e2) {
            AbstractC1676ZI.m8914N(e2);
            throw null;
        }
    }
}
