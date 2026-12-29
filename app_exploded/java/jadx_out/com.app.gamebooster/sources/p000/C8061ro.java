package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: ro */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8061ro {

    /* renamed from: a */
    public final AbstractC12141mo1 f56458a;

    /* renamed from: b */
    public final InterfaceC8528yo f56459b;

    /* renamed from: c */
    public final C13893xZ1 f56460c;

    /* renamed from: d */
    public final C8112sc f56461d;

    /* renamed from: e */
    public final boolean f56462e;

    /* renamed from: f */
    public final InterfaceC8593zo f56463f;

    /* renamed from: g */
    public final C8097sN f56464g;

    /* renamed from: h */
    public final Bitmap.Config f56465h;

    /* renamed from: i */
    public final Paint f56466i;

    /* renamed from: j */
    public Rect f56467j;

    /* renamed from: k */
    public int f56468k;

    /* renamed from: l */
    public int f56469l;

    public C8061ro(AbstractC12141mo1 abstractC12141mo1, InterfaceC8528yo interfaceC8528yo, C13893xZ1 c13893xZ1, C8112sc c8112sc, boolean z, InterfaceC8593zo interfaceC8593zo, C8097sN c8097sN) {
        AbstractC10379bz0.m10865q(abstractC12141mo1, "platformBitmapFactory");
        this.f56458a = abstractC12141mo1;
        this.f56459b = interfaceC8528yo;
        this.f56460c = c13893xZ1;
        this.f56461d = c8112sc;
        this.f56462e = z;
        this.f56463f = interfaceC8593zo;
        this.f56464g = c8097sN;
        this.f56465h = Bitmap.Config.ARGB_8888;
        this.f56466i = new Paint(6);
        new Path();
        new Matrix();
        m33965d();
    }

    /* renamed from: a */
    public final void m33962a() {
        if (!this.f56462e) {
            this.f56459b.clear();
            return;
        }
        InterfaceC8593zo interfaceC8593zo = this.f56463f;
        if (interfaceC8593zo != null) {
            interfaceC8593zo.mo6445b();
        }
    }

    /* renamed from: b */
    public final boolean m33963b(int i, C0025AN c0025an, Canvas canvas, int i2) {
        if (c0025an == null || !C0025AN.m160C(c0025an)) {
            return false;
        }
        Bitmap bitmap = (Bitmap) c0025an.m169p();
        Rect rect = this.f56467j;
        Paint paint = this.f56466i;
        if (rect == null) {
            canvas.drawBitmap(bitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
        } else {
            rect.width();
            rect.height();
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
        }
        if (i2 == 3 || this.f56462e) {
            return true;
        }
        this.f56459b.mo8826m(i, c0025an);
        return true;
    }

    /* renamed from: c */
    public final boolean m33964c(Canvas canvas, int i, int i2) {
        C0025AN mo8827p;
        boolean m33963b;
        boolean z;
        boolean m34274f;
        C0025AN c0025an = null;
        try {
            boolean z2 = false;
            int i3 = 1;
            if (this.f56462e) {
                InterfaceC8593zo interfaceC8593zo = this.f56463f;
                C0025AN mo6444a = interfaceC8593zo != null ? interfaceC8593zo.mo6444a(i, canvas.getWidth(), canvas.getHeight()) : null;
                if (mo6444a != null) {
                    try {
                        if (mo6444a.m166A()) {
                            Bitmap bitmap = (Bitmap) mo6444a.m169p();
                            Paint paint = this.f56466i;
                            Rect rect = this.f56467j;
                            if (rect == null) {
                                canvas.drawBitmap(bitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
                            } else {
                                rect.width();
                                rect.height();
                                canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
                            }
                            mo6444a.close();
                            return true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        c0025an = mo6444a;
                        C0025AN.m164h(c0025an);
                        throw th;
                    }
                }
                if (interfaceC8593zo != null) {
                    interfaceC8593zo.mo6447d(canvas.getWidth(), canvas.getHeight());
                }
                C0025AN.m164h(mo6444a);
                return false;
            }
            InterfaceC8528yo interfaceC8528yo = this.f56459b;
            if (i2 != 0) {
                C8112sc c8112sc = this.f56461d;
                if (i2 == 1) {
                    mo8827p = interfaceC8528yo.mo8825l();
                    if (mo8827p != null && mo8827p.m166A()) {
                        z = c8112sc.m34274f(i, (Bitmap) mo8827p.m169p());
                        if (!z) {
                            mo8827p.close();
                        }
                        if (z && m33963b(i, mo8827p, canvas, 1)) {
                            z2 = true;
                        }
                        m33963b = z2;
                        i3 = 2;
                    }
                    z = false;
                    if (z) {
                        z2 = true;
                    }
                    m33963b = z2;
                    i3 = 2;
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            mo8827p = interfaceC8528yo.mo8824j();
                            m33963b = m33963b(i, mo8827p, canvas, 3);
                            i3 = -1;
                        }
                        return false;
                    }
                    try {
                        mo8827p = this.f56458a.mo32539a(this.f56468k, this.f56469l, this.f56465h);
                        if (mo8827p.m166A()) {
                            m34274f = c8112sc.m34274f(i, (Bitmap) mo8827p.m169p());
                            if (!m34274f) {
                                mo8827p.close();
                            }
                        } else {
                            m34274f = false;
                        }
                        if (m34274f && m33963b(i, mo8827p, canvas, 2)) {
                            z2 = true;
                        }
                        m33963b = z2;
                        i3 = 3;
                    } catch (RuntimeException e) {
                        AbstractC13498v50.m35070p(C8061ro.class, "Failed to create frame bitmap", e);
                    }
                }
            } else {
                mo8827p = interfaceC8528yo.mo8827p(i);
                m33963b = m33963b(i, mo8827p, canvas, 0);
            }
            C0025AN.m164h(mo8827p);
            return (m33963b || i3 == -1) ? m33963b : m33964c(canvas, i, i3);
        } catch (Throwable th2) {
            th = th2;
            C0025AN.m164h(c0025an);
            throw th;
        }
    }

    /* renamed from: d */
    public final void m33965d() {
        C8112sc c8112sc = this.f56461d;
        int m16107k = ((C8183tc) c8112sc.f57089c).f57843c.m16107k();
        this.f56468k = m16107k;
        if (m16107k == -1) {
            Rect rect = this.f56467j;
            this.f56468k = rect != null ? rect.width() : -1;
        }
        int m16104h = ((C8183tc) c8112sc.f57089c).f57843c.m16104h();
        this.f56469l = m16104h;
        if (m16104h == -1) {
            Rect rect2 = this.f56467j;
            this.f56469l = rect2 != null ? rect2.height() : -1;
        }
    }
}
