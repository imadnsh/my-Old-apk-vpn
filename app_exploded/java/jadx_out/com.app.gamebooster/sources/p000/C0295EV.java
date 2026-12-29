package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.DisplayMetrics;
import androidx.media3.common.C1848C;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.ironsource.C5126m4;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;

/* renamed from: EV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0295EV {

    /* renamed from: f */
    public static final C14075yg1 f3422f = C14075yg1.m36169a(EnumC8231uM.f58383c, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* renamed from: g */
    public static final C14075yg1 f3423g = new C14075yg1("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, C14075yg1.f61328e);

    /* renamed from: h */
    public static final C14075yg1 f3424h;

    /* renamed from: i */
    public static final C14075yg1 f3425i;

    /* renamed from: j */
    public static final C14046yV0 f3426j;

    /* renamed from: k */
    public static final ArrayDeque f3427k;

    /* renamed from: a */
    public final InterfaceC0655Jo f3428a;

    /* renamed from: b */
    public final DisplayMetrics f3429b;

    /* renamed from: c */
    public final C13210tK0 f3430c;

    /* renamed from: d */
    public final ArrayList f3431d;

    /* renamed from: e */
    public final C13758wj0 f3432e = C13758wj0.m35497a();

    static {
        C0166CV c0166cv = C0166CV.f1941b;
        Boolean bool = Boolean.FALSE;
        f3424h = C14075yg1.m36169a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f3425i = C14075yg1.m36169a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f3426j = new C14046yV0(20);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = AbstractC10992fl2.f45181a;
        f3427k = new ArrayDeque(0);
    }

    public C0295EV(ArrayList arrayList, DisplayMetrics displayMetrics, InterfaceC0655Jo interfaceC0655Jo, C13210tK0 c13210tK0) {
        this.f3431d = arrayList;
        H02.m2941p(displayMetrics, "Argument must not be null");
        this.f3429b = displayMetrics;
        H02.m2941p(interfaceC0655Jo, "Argument must not be null");
        this.f3428a = interfaceC0655Jo;
        H02.m2941p(c13210tK0, "Argument must not be null");
        this.f3430c = c13210tK0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
    
        throw r5;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap m1894c(p000.C7473jU r9, android.graphics.BitmapFactory.Options r10, p000.InterfaceC0232DV r11, p000.InterfaceC0655Jo r12) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r10.inJustDecodeBounds
            if (r1 != 0) goto L22
            r11.mo1522b()
            int r1 = r9.f50019a
            switch(r1) {
                case 10: goto L22;
                case 11: goto Lf;
                default: goto Le;
            }
        Le:
            goto L22
        Lf:
            java.lang.Object r1 = r9.f50020b
            K71 r1 = (p000.K71) r1
            java.lang.Object r1 = r1.f7670b
            pE1 r1 = (p000.C12547pE1) r1
            monitor-enter(r1)
            byte[] r2 = r1.f54658a     // Catch: java.lang.Throwable -> L1f
            int r2 = r2.length     // Catch: java.lang.Throwable -> L1f
            r1.f54660c = r2     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r1)
            goto L22
        L1f:
            r9 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r9
        L22:
            int r1 = r10.outWidth
            int r2 = r10.outHeight
            java.lang.String r3 = r10.outMimeType
            java.util.concurrent.locks.Lock r4 = p000.Kd2.f8088d
            r4.lock()
            android.graphics.Bitmap r9 = r9.m31528j(r10)     // Catch: java.lang.IllegalArgumentException -> L35 java.lang.Throwable -> L7c
            r4.unlock()
            return r9
        L35:
            r4 = move-exception
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L7c
            java.lang.String r6 = "Exception decoding bitmap, outWidth: "
            java.lang.String r7 = ", outHeight: "
            java.lang.String r8 = ", outMimeType: "
            java.lang.StringBuilder r1 = p000.GD0.m2533o(r1, r6, r2, r7, r8)     // Catch: java.lang.Throwable -> L7c
            r1.append(r3)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r2 = ", inBitmap: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L7c
            android.graphics.Bitmap r2 = r10.inBitmap     // Catch: java.lang.Throwable -> L7c
            java.lang.String r2 = m1895d(r2)     // Catch: java.lang.Throwable -> L7c
            r1.append(r2)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L7c
            r5.<init>(r1, r4)     // Catch: java.lang.Throwable -> L7c
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L66
            java.lang.String r1 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r1, r5)     // Catch: java.lang.Throwable -> L7c
        L66:
            android.graphics.Bitmap r0 = r10.inBitmap     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L7b
            r12.mo3905b(r0)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> L7c
            r0 = 0
            r10.inBitmap = r0     // Catch: java.io.IOException -> L7a java.lang.Throwable -> L7c
            android.graphics.Bitmap r9 = m1894c(r9, r10, r11, r12)     // Catch: java.io.IOException -> L7a java.lang.Throwable -> L7c
            java.util.concurrent.locks.Lock r10 = p000.Kd2.f8088d
            r10.unlock()
            return r9
        L7a:
            throw r5     // Catch: java.lang.Throwable -> L7c
        L7b:
            throw r5     // Catch: java.lang.Throwable -> L7c
        L7c:
            r9 = move-exception
            java.util.concurrent.locks.Lock r10 = p000.Kd2.f8088d
            r10.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0295EV.m1894c(jU, android.graphics.BitmapFactory$Options, DV, Jo):android.graphics.Bitmap");
    }

    /* renamed from: d */
    public static String m1895d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return C5126m4.j.f36037d + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* renamed from: e */
    public static void m1896e(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* renamed from: a */
    public final C0726Ko m1897a(C7473jU c7473jU, int i, int i2, C8721Bg1 c8721Bg1, InterfaceC0232DV interfaceC0232DV) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.f3430c.m34631f(byte[].class, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
        synchronized (C0295EV.class) {
            arrayDeque = f3427k;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                m1896e(options);
            }
        }
        options.inTempStorage = bArr;
        EnumC8231uM enumC8231uM = (EnumC8231uM) c8721Bg1.m711a(f3422f);
        EnumC12313nr1 enumC12313nr1 = (EnumC12313nr1) c8721Bg1.m711a(f3423g);
        C0166CV c0166cv = (C0166CV) c8721Bg1.m711a(C0166CV.f1946g);
        boolean booleanValue = ((Boolean) c8721Bg1.m711a(f3424h)).booleanValue();
        C14075yg1 c14075yg1 = f3425i;
        try {
            C0726Ko m4190b = C0726Ko.m4190b(this.f3428a, m1898b(c7473jU, options, c0166cv, enumC8231uM, enumC12313nr1, c8721Bg1.m711a(c14075yg1) != null && ((Boolean) c8721Bg1.m711a(c14075yg1)).booleanValue(), i, i2, booleanValue, interfaceC0232DV));
            m1896e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            this.f3430c.m34636k(bArr);
            return m4190b;
        } catch (Throwable th) {
            m1896e(options);
            ArrayDeque arrayDeque2 = f3427k;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.f3430c.m34636k(bArr);
                throw th;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0159 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0296 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x043b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0458  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap m1898b(p000.C7473jU r43, android.graphics.BitmapFactory.Options r44, p000.C0166CV r45, p000.EnumC8231uM r46, p000.EnumC12313nr1 r47, boolean r48, int r49, int r50, boolean r51, p000.InterfaceC0232DV r52) {
        /*
            Method dump skipped, instructions count: 1502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0295EV.m1898b(jU, android.graphics.BitmapFactory$Options, CV, uM, nr1, boolean, int, int, boolean, DV):android.graphics.Bitmap");
    }
}
