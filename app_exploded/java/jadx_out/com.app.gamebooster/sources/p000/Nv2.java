package p000;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Nv2 {

    /* renamed from: a */
    public static final ColorDrawable f10541a = new ColorDrawable(0);

    /* renamed from: a */
    public static Drawable m5062a(Drawable drawable, C10273bK1 c10273bK1, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            Paint paint = bitmapDrawable.getPaint();
            c10273bK1.getClass();
            QJ1 qj1 = new QJ1(resources, bitmap, paint);
            m5063b(qj1, c10273bK1);
            return qj1;
        }
        if (drawable instanceof NinePatchDrawable) {
            NinePatchDrawable ninePatchDrawable = (NinePatchDrawable) drawable;
            AbstractC10379bz0.m10865q(ninePatchDrawable, "ninePatchDrawable");
            C10110aK1 c10110aK1 = new C10110aK1(ninePatchDrawable);
            m5063b(c10110aK1, c10273bK1);
            return c10110aK1;
        }
        if (!(drawable instanceof ColorDrawable)) {
            AbstractC13498v50.m35075u("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        RJ1 rj1 = new RJ1(((ColorDrawable) drawable).getColor());
        m5063b(rj1, c10273bK1);
        return rj1;
    }

    /* renamed from: b */
    public static void m5063b(PJ1 pj1, C10273bK1 c10273bK1) {
        c10273bK1.getClass();
        pj1.mo5601m();
        pj1.mo5604s(c10273bK1.f21755b);
        pj1.mo5597g();
        pj1.mo5598h();
        pj1.mo5603r();
        pj1.mo5600k(c10273bK1.f21757d);
        pj1.mo5602n();
    }

    /* renamed from: c */
    public static Drawable m5064c(Drawable drawable, C10273bK1 c10273bK1, Resources resources) {
        try {
            AbstractC12602pe0.m33331F();
            if (drawable != null && c10273bK1 != null && c10273bK1.f21754a == 2) {
                if (!(drawable instanceof C8874Ec0)) {
                    return m5062a(drawable, c10273bK1, resources);
                }
                InterfaceC1035PW interfaceC1035PW = (C8874Ec0) drawable;
                while (true) {
                    Object mo1919q = interfaceC1035PW.mo1919q();
                    if (mo1919q == interfaceC1035PW || !(mo1919q instanceof InterfaceC1035PW)) {
                        break;
                    }
                    interfaceC1035PW = (InterfaceC1035PW) mo1919q;
                }
                interfaceC1035PW.mo1918e(m5062a(interfaceC1035PW.mo1918e(f10541a), c10273bK1, resources));
                return drawable;
            }
            return drawable;
        } finally {
            AbstractC12602pe0.m33331F();
        }
    }

    /* renamed from: d */
    public static Drawable m5065d(Drawable drawable, C10273bK1 c10273bK1) {
        try {
            AbstractC12602pe0.m33331F();
            if (drawable != null && c10273bK1 != null && c10273bK1.f21754a == 1) {
                XJ1 xj1 = new XJ1(drawable);
                m5063b(xj1, c10273bK1);
                xj1.f17596i = c10273bK1.f21756c;
                xj1.invalidateSelf();
                return xj1;
            }
            return drawable;
        } finally {
            AbstractC12602pe0.m33331F();
        }
    }

    /* renamed from: e */
    public static Drawable m5066e(Drawable drawable, WL1 wl1) {
        AbstractC12602pe0.m33331F();
        if (drawable == null || wl1 == null) {
            AbstractC12602pe0.m33331F();
            return drawable;
        }
        TL1 tl1 = new TL1(drawable, wl1);
        AbstractC12602pe0.m33331F();
        return tl1;
    }
}
