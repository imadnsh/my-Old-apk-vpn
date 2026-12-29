package com.facebook.imagepipeline.nativecode;

import android.graphics.ColorSpace;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p000.AbstractC0225DO;
import p000.AbstractC12602pe0;
import p000.AbstractC12864rB0;
import p000.AbstractC1922az;
import p000.AbstractC8978Ga2;
import p000.C10845er0;
import p000.C11770kZ0;
import p000.C12481os0;
import p000.C13996y80;
import p000.F00;
import p000.FH1;
import p000.InterfaceC7679mV;
import p000.InterfaceC9444Or0;
import p000.LJ1;
import p000.Y51;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class NativeJpegTranscoder implements InterfaceC9444Or0 {

    /* renamed from: a */
    public boolean f26739a;

    /* renamed from: b */
    public int f26740b;

    /* renamed from: c */
    public boolean f26741c;

    /* renamed from: e */
    public static void m16118e(InputStream inputStream, C11770kZ0 c11770kZ0, int i, int i2, int i3) {
        Y51.m8437v();
        if (!(i2 >= 1)) {
            throw new IllegalArgumentException();
        }
        if (!(i2 <= 16)) {
            throw new IllegalArgumentException();
        }
        if (!(i3 >= 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i3 <= 100)) {
            throw new IllegalArgumentException();
        }
        C12481os0 c12481os0 = AbstractC12864rB0.f55997a;
        if (!(i >= 0 && i <= 270 && i % 90 == 0)) {
            throw new IllegalArgumentException();
        }
        AbstractC8978Ga2.m2704l((i2 == 8 && i == 0) ? false : true, "no transformation requested");
        nativeTranscodeJpeg(inputStream, c11770kZ0, i, i2, i3);
    }

    /* renamed from: f */
    public static void m16119f(InputStream inputStream, C11770kZ0 c11770kZ0, int i, int i2, int i3) {
        boolean z;
        Y51.m8437v();
        if (!(i2 >= 1)) {
            throw new IllegalArgumentException();
        }
        if (!(i2 <= 16)) {
            throw new IllegalArgumentException();
        }
        if (!(i3 >= 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i3 <= 100)) {
            throw new IllegalArgumentException();
        }
        C12481os0 c12481os0 = AbstractC12864rB0.f55997a;
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z = true;
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            throw new IllegalArgumentException();
        }
        AbstractC8978Ga2.m2704l((i2 == 8 && i == 1) ? false : true, "no transformation requested");
        nativeTranscodeJpegWithExifOrientation(inputStream, c11770kZ0, i, i2, i3);
    }

    @InterfaceC7679mV
    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    @InterfaceC7679mV
    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i, int i2, int i3) throws IOException;

    @Override // p000.InterfaceC9444Or0
    /* renamed from: a */
    public final String mo1207a() {
        return "NativeJpegTranscoder";
    }

    @Override // p000.InterfaceC9444Or0
    /* renamed from: b */
    public final boolean mo1208b(F00 f00, LJ1 lj1, FH1 fh1) {
        if (lj1 == null) {
            lj1 = LJ1.f8622b;
        }
        return AbstractC12864rB0.m33779c(lj1, fh1, f00, this.f26739a) < 8;
    }

    @Override // p000.InterfaceC9444Or0
    /* renamed from: c */
    public final C13996y80 mo1209c(F00 f00, C11770kZ0 c11770kZ0, LJ1 lj1, FH1 fh1, ColorSpace colorSpace) {
        Integer num = 85;
        if (lj1 == null) {
            lj1 = LJ1.f8622b;
        }
        int m33383v = AbstractC12602pe0.m33383v(lj1, fh1, f00, this.f26740b);
        try {
            int m33779c = AbstractC12864rB0.m33779c(lj1, fh1, f00, this.f26739a);
            int max = Math.max(1, 8 / m33383v);
            if (this.f26741c) {
                m33779c = max;
            }
            InputStream m2056i = f00.m2056i();
            C12481os0 c12481os0 = AbstractC12864rB0.f55997a;
            f00.m2053H();
            if (c12481os0.contains(Integer.valueOf(f00.f3896d))) {
                int m33777a = AbstractC12864rB0.m33777a(lj1, f00);
                AbstractC8978Ga2.m2708n(m2056i, "Cannot transcode from null input stream!");
                m16119f(m2056i, c11770kZ0, m33777a, m33779c, num.intValue());
            } else {
                int m33778b = AbstractC12864rB0.m33778b(lj1, f00);
                AbstractC8978Ga2.m2708n(m2056i, "Cannot transcode from null input stream!");
                m16118e(m2056i, c11770kZ0, m33778b, m33779c, num.intValue());
            }
            AbstractC1922az.m10493b(m2056i);
            return new C13996y80(m33383v != 1 ? 0 : 1, 7);
        } catch (Throwable th) {
            AbstractC1922az.m10493b(null);
            throw th;
        }
    }

    @Override // p000.InterfaceC9444Or0
    /* renamed from: d */
    public final boolean mo1210d(C10845er0 c10845er0) {
        return c10845er0 == AbstractC0225DO.f2634a;
    }
}
