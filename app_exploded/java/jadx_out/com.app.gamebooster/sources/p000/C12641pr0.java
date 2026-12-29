package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* renamed from: pr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12641pr0 extends AbstractC8526ym {

    /* renamed from: D */
    public final CI0 f55131D;

    /* renamed from: E */
    public final Rect f55132E;

    /* renamed from: F */
    public final Rect f55133F;

    /* renamed from: G */
    public final RectF f55134G;

    /* renamed from: H */
    public final LU0 f55135H;

    /* renamed from: I */
    public C13929xl2 f55136I;

    /* renamed from: J */
    public C13929xl2 f55137J;

    /* renamed from: K */
    public final C0709KX f55138K;

    /* renamed from: L */
    public C12926rd1 f55139L;

    /* renamed from: M */
    public C6454dm f55140M;

    public C12641pr0(IU0 iu0, KI0 ki0) {
        super(iu0, ki0);
        this.f55131D = new CI0(3, 0);
        this.f55132E = new Rect();
        this.f55133F = new Rect();
        this.f55134G = new RectF();
        String str = ki0.f7825g;
        C13393uU0 c13393uU0 = iu0.f6399a;
        this.f55135H = c13393uU0 == null ? null : (LU0) ((HashMap) c13393uU0.m34909c()).get(str);
        C8097sN c8097sN = this.f61401p.f7842x;
        if (c8097sN != null) {
            this.f55138K = new C0709KX(this, this, c8097sN);
        }
    }

    @Override // p000.AbstractC8526ym, p000.InterfaceC7744nX
    /* renamed from: e */
    public final void mo664e(RectF rectF, Matrix matrix, boolean z) {
        super.mo664e(rectF, matrix, z);
        LU0 lu0 = this.f55135H;
        if (lu0 != null) {
            int i = lu0.f8704b;
            int i2 = lu0.f8703a;
            float m31761c = AbstractC11644jl2.m31761c();
            if (this.f61400o.f6413o) {
                rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2 * m31761c, i * m31761c);
            } else {
                if (m33435s() != null) {
                    rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, r1.getWidth() * m31761c, r1.getHeight() * m31761c);
                } else {
                    rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2 * m31761c, i * m31761c);
                }
            }
            this.f61399n.mapRect(rectF);
        }
    }

    @Override // p000.AbstractC8526ym, p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        super.mo665g(c9076Hw0, obj);
        if (obj == NU0.f10160I) {
            this.f55136I = new C13929xl2(c9076Hw0, null);
            return;
        }
        if (obj == NU0.f10163L) {
            this.f55137J = new C13929xl2(c9076Hw0, null);
            return;
        }
        C0709KX c0709kx = this.f55138K;
        if (obj == 5 && c0709kx != null) {
            c0709kx.f8018c.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10156E && c0709kx != null) {
            c0709kx.m4146c(c9076Hw0);
            return;
        }
        if (obj == NU0.f10157F && c0709kx != null) {
            c0709kx.f8020e.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10158G && c0709kx != null) {
            c0709kx.f8021f.m35840j(c9076Hw0);
        } else {
            if (obj != NU0.f10159H || c0709kx == null) {
                return;
            }
            c0709kx.f8022g.m35840j(c9076Hw0);
        }
    }

    @Override // p000.AbstractC8526ym
    /* renamed from: k */
    public final void mo666k(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx) {
        LU0 lu0;
        Bitmap m33435s = m33435s();
        if (m33435s == null || m33435s.isRecycled() || (lu0 = this.f55135H) == null) {
            return;
        }
        float m31761c = AbstractC11644jl2.m31761c();
        CI0 ci0 = this.f55131D;
        ci0.setAlpha(i);
        C13929xl2 c13929xl2 = this.f55136I;
        if (c13929xl2 != null) {
            ci0.setColorFilter((ColorFilter) c13929xl2.mo1903e());
        }
        C0709KX c0709kx = this.f55138K;
        if (c0709kx != null) {
            c0500hx = c0709kx.m4145b(matrix, i);
        }
        int width = m33435s.getWidth();
        int height = m33435s.getHeight();
        Rect rect = this.f55132E;
        rect.set(0, 0, width, height);
        boolean z = this.f61400o.f6413o;
        Rect rect2 = this.f55133F;
        if (z) {
            rect2.set(0, 0, (int) (lu0.f8703a * m31761c), (int) (lu0.f8704b * m31761c));
        } else {
            rect2.set(0, 0, (int) (m33435s.getWidth() * m31761c), (int) (m33435s.getHeight() * m31761c));
        }
        boolean z2 = c0500hx != null;
        if (z2) {
            if (this.f55139L == null) {
                this.f55139L = new C12926rd1();
            }
            if (this.f55140M == null) {
                this.f55140M = new C6454dm(13);
            }
            C6454dm c6454dm = this.f55140M;
            c6454dm.f43601b = 255;
            c6454dm.f43602c = null;
            c0500hx.getClass();
            C0500HX c0500hx2 = new C0500HX(c0500hx);
            c6454dm.f43602c = c0500hx2;
            c0500hx2.m3222b(i);
            float f = rect2.left;
            float f2 = rect2.top;
            float f3 = rect2.right;
            float f4 = rect2.bottom;
            RectF rectF = this.f55134G;
            rectF.set(f, f2, f3, f4);
            matrix.mapRect(rectF);
            canvas = this.f55139L.m33852e(canvas, rectF, this.f55140M);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(m33435s, rect, rect2, ci0);
        if (z2) {
            this.f55139L.m33851c();
            if (this.f55139L.f56260c == 4) {
                return;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r2 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        r1.f6405g = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r4 == r2) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a1  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap m33435s() {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12641pr0.m33435s():android.graphics.Bitmap");
    }
}
