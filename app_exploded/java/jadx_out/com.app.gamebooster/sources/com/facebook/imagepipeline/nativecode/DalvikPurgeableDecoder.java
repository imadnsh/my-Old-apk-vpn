package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import com.facebook.imagepipeline.common.TooManyBitmapsException;
import java.util.List;
import java.util.Locale;
import p000.AbstractC0922No;
import p000.AbstractC10075a61;
import p000.AbstractC10379bz0;
import p000.AbstractC1676ZI;
import p000.AbstractC8196to;
import p000.AbstractC8742Br0;
import p000.AbstractC9327Mm1;
import p000.C0025AN;
import p000.C11607jZ0;
import p000.C8124so;
import p000.F00;
import p000.GD0;
import p000.InterfaceC12304no1;
import p000.InterfaceC7474jV;
import p000.InterfaceC7679mV;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class DalvikPurgeableDecoder implements InterfaceC12304no1 {

    /* renamed from: b */
    public static final byte[] f26737b;

    /* renamed from: a */
    public final C8124so f26738a;

    @InterfaceC7474jV
    public static class OreoUtils {
        private OreoUtils() {
        }
    }

    static {
        List list = AbstractC8742Br0.f1326a;
        AbstractC10075a61.m9192o0("imagepipeline");
        f26737b = new byte[]{-1, -39};
    }

    public DalvikPurgeableDecoder() {
        if (AbstractC8196to.f58005c == null) {
            synchronized (AbstractC8196to.class) {
                if (AbstractC8196to.f58005c == null) {
                    AbstractC8196to.f58005c = new C8124so(AbstractC8196to.f58004b, AbstractC8196to.f58003a);
                }
            }
        }
        C8124so c8124so = AbstractC8196to.f58005c;
        AbstractC10379bz0.m10862n(c8124so);
        this.f26738a = c8124so;
    }

    /* renamed from: d */
    public static boolean m16113d(int i, C0025AN c0025an) {
        C11607jZ0 c11607jZ0 = (C11607jZ0) c0025an.m169p();
        return i >= 2 && c11607jZ0.m31622h(i + (-2)) == -1 && c11607jZ0.m31622h(i - 1) == -39;
    }

    @InterfaceC7679mV
    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // p000.InterfaceC12304no1
    /* renamed from: a */
    public final C0025AN mo3177a(F00 f00, Bitmap.Config config) {
        int i = f00.f3899g;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        C0025AN m163g = C0025AN.m163g(f00.f3893a);
        m163g.getClass();
        try {
            return m16116e(mo16114b(m163g, options));
        } finally {
            m163g.close();
        }
    }

    /* renamed from: b */
    public abstract Bitmap mo16114b(C0025AN c0025an, BitmapFactory.Options options);

    /* renamed from: c */
    public abstract Bitmap mo16115c(C0025AN c0025an, int i, BitmapFactory.Options options);

    /* renamed from: e */
    public final C0025AN m16116e(Bitmap bitmap) {
        int i;
        long j;
        int i2;
        bitmap.getClass();
        try {
            nativePinBitmap(bitmap);
            C8124so c8124so = this.f26738a;
            synchronized (c8124so) {
                int m5035d = AbstractC0922No.m5035d(bitmap);
                int i3 = c8124so.f57224a;
                if (i3 < c8124so.f57226c) {
                    long j2 = c8124so.f57225b + m5035d;
                    if (j2 <= c8124so.f57227d) {
                        c8124so.f57224a = i3 + 1;
                        c8124so.f57225b = j2;
                        return C0025AN.m162G(bitmap, this.f26738a.f57228e, C0025AN.f204f);
                    }
                }
                int m5035d2 = AbstractC0922No.m5035d(bitmap);
                bitmap.recycle();
                Locale locale = Locale.US;
                C8124so c8124so2 = this.f26738a;
                synchronized (c8124so2) {
                    i = c8124so2.f57224a;
                }
                C8124so c8124so3 = this.f26738a;
                synchronized (c8124so3) {
                    j = c8124so3.f57225b;
                }
                C8124so c8124so4 = this.f26738a;
                synchronized (c8124so4) {
                    i2 = c8124so4.f57226c;
                }
                int m34426b = this.f26738a.m34426b();
                StringBuilder m2533o = GD0.m2533o(m5035d2, "Attempted to pin a bitmap of size ", i, " bytes. The current pool count is ", ", the current pool size is ");
                m2533o.append(j);
                m2533o.append(" bytes. The current pool max count is ");
                m2533o.append(i2);
                throw new TooManyBitmapsException(AbstractC9327Mm1.m4813t(m2533o, ", the current pool max size is ", m34426b, " bytes."));
            }
        } catch (Exception e) {
            bitmap.recycle();
            AbstractC1676ZI.m8914N(e);
            throw null;
        }
    }

    @Override // p000.InterfaceC12304no1
    /* renamed from: i */
    public final C0025AN mo3180i(F00 f00, Bitmap.Config config, int i, ColorSpace colorSpace) {
        int i2 = f00.f3899g;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i2;
        options.inMutable = true;
        if (colorSpace == null) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        options.inPreferredColorSpace = colorSpace;
        C0025AN m163g = C0025AN.m163g(f00.f3893a);
        m163g.getClass();
        try {
            return m16116e(mo16115c(m163g, i, options));
        } finally {
            m163g.close();
        }
    }
}
