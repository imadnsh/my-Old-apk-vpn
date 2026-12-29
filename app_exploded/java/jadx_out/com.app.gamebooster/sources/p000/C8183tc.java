package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.facebook.animated.gif.GifFrame;
import com.facebook.animated.gif.GifImage;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: tc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8183tc {

    /* renamed from: a */
    public final Z81 f57841a;

    /* renamed from: b */
    public final C0173Cc f57842b;

    /* renamed from: c */
    public final GifImage f57843c;

    /* renamed from: d */
    public final Rect f57844d;

    /* renamed from: e */
    public final int[] f57845e;

    /* renamed from: f */
    public final int f57846f;

    /* renamed from: g */
    public final C8314vc[] f57847g;

    /* renamed from: h */
    public final boolean f57848h;

    /* renamed from: i */
    public final Paint f57849i;

    /* renamed from: j */
    public Bitmap f57850j;

    public C8183tc(Z81 z81, C0173Cc c0173Cc, Rect rect, boolean z) {
        new Rect();
        new Rect();
        this.f57841a = z81;
        this.f57842b = c0173Cc;
        GifImage gifImage = c0173Cc.f2084a;
        this.f57843c = gifImage;
        int[] m16102f = gifImage.m16102f();
        this.f57845e = m16102f;
        z81.getClass();
        AbstractC10379bz0.m10865q(m16102f, "frameDurationMs");
        int length = m16102f.length;
        for (int i = 0; i < length; i++) {
            if (m16102f[i] < 11) {
                m16102f[i] = 100;
            }
        }
        Z81 z812 = this.f57841a;
        int[] iArr = this.f57845e;
        z812.getClass();
        AbstractC10379bz0.m10865q(iArr, "frameDurationMs");
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        this.f57846f = i2;
        Z81 z813 = this.f57841a;
        int[] iArr2 = this.f57845e;
        z813.getClass();
        AbstractC10379bz0.m10865q(iArr2, "frameDurationsMs");
        int[] iArr3 = new int[iArr2.length];
        int length2 = iArr2.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length2; i5++) {
            iArr3[i5] = i4;
            i4 += iArr2[i5];
        }
        this.f57844d = m34662a(this.f57843c, rect);
        this.f57848h = z;
        this.f57847g = new C8314vc[this.f57843c.m16101e()];
        for (int i6 = 0; i6 < this.f57843c.m16101e(); i6++) {
            this.f57847g[i6] = this.f57843c.m16103g(i6);
        }
        Paint paint = new Paint();
        this.f57849i = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* renamed from: a */
    public static Rect m34662a(GifImage gifImage, Rect rect) {
        return rect == null ? new Rect(0, 0, gifImage.m16107k(), gifImage.m16104h()) : new Rect(0, 0, Math.min(rect.width(), gifImage.m16107k()), Math.min(rect.height(), gifImage.m16104h()));
    }

    /* renamed from: b */
    public final synchronized Bitmap m34663b(int i, int i2) {
        try {
            Bitmap bitmap = this.f57850j;
            if (bitmap != null) {
                if (bitmap.getWidth() >= i) {
                    if (this.f57850j.getHeight() < i2) {
                    }
                }
                synchronized (this) {
                    Bitmap bitmap2 = this.f57850j;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        this.f57850j = null;
                    }
                }
            }
            if (this.f57850j == null) {
                this.f57850j = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            }
            this.f57850j.eraseColor(0);
        } catch (Throwable th) {
            throw th;
        }
        return this.f57850j;
    }

    /* renamed from: c */
    public final void m34664c(Canvas canvas, int i) {
        GifFrame m16100d = this.f57843c.m16100d(i);
        try {
            if (m16100d.m16093d() > 0 && m16100d.m16092c() > 0) {
                m34665d(canvas, m16100d);
            }
        } finally {
            m16100d.m16090a();
        }
    }

    /* renamed from: d */
    public final void m34665d(Canvas canvas, GifFrame gifFrame) {
        int m16093d;
        int m16092c;
        int m16094e;
        int m16095f;
        if (this.f57848h) {
            float max = Math.max(gifFrame.m16093d() / Math.min(gifFrame.m16093d(), canvas.getWidth()), gifFrame.m16092c() / Math.min(gifFrame.m16092c(), canvas.getHeight()));
            m16093d = (int) (gifFrame.m16093d() / max);
            m16092c = (int) (gifFrame.m16092c() / max);
            m16094e = (int) (gifFrame.m16094e() / max);
            m16095f = (int) (gifFrame.m16095f() / max);
        } else {
            m16093d = gifFrame.m16093d();
            m16092c = gifFrame.m16092c();
            m16094e = gifFrame.m16094e();
            m16095f = gifFrame.m16095f();
        }
        synchronized (this) {
            Bitmap m34663b = m34663b(m16093d, m16092c);
            this.f57850j = m34663b;
            gifFrame.m16096g(m16093d, m16092c, m34663b);
            canvas.save();
            canvas.translate(m16094e, m16095f);
            canvas.drawBitmap(this.f57850j, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (Paint) null);
            canvas.restore();
        }
    }

    /* renamed from: e */
    public final void m34666e(Canvas canvas, GifFrame gifFrame, C8314vc c8314vc, C8314vc c8314vc2) {
        Rect rect = this.f57844d;
        if (rect == null || rect.width() <= 0 || this.f57844d.height() <= 0) {
            return;
        }
        float width = canvas.getWidth() / this.f57844d.width();
        if (c8314vc2 != null && c8314vc2.f59198e == 2) {
            int ceil = (int) Math.ceil(c8314vc2.f59196c * width);
            int ceil2 = (int) Math.ceil(c8314vc2.f59197d * width);
            int ceil3 = (int) Math.ceil(c8314vc2.f59194a * width);
            int ceil4 = (int) Math.ceil(c8314vc2.f59195b * width);
            canvas.drawRect(new Rect(ceil3, ceil4, ceil + ceil3, ceil2 + ceil4), this.f57849i);
        }
        int m16093d = gifFrame.m16093d();
        int m16092c = gifFrame.m16092c();
        Rect rect2 = new Rect(0, 0, m16093d, m16092c);
        int i = (int) (m16093d * width);
        int i2 = (int) (m16092c * width);
        int m16094e = (int) (gifFrame.m16094e() * width);
        int m16095f = (int) (gifFrame.m16095f() * width);
        Rect rect3 = new Rect(m16094e, m16095f, i + m16094e, i2 + m16095f);
        synchronized (this) {
            Bitmap m34663b = m34663b(m16093d, m16092c);
            gifFrame.m16096g(m16093d, m16092c, m34663b);
            canvas.drawBitmap(m34663b, rect2, rect3, (Paint) null);
        }
    }
}
