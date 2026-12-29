package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.chip.Chip;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* renamed from: xw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8468xw extends RW0 implements Drawable.Callback, C72 {

    /* renamed from: P0 */
    public static final int[] f60755P0 = {R.attr.state_enabled};

    /* renamed from: Q0 */
    public static final ShapeDrawable f60756Q0 = new ShapeDrawable(new OvalShape());

    /* renamed from: A0 */
    public int f60757A0;

    /* renamed from: B0 */
    public boolean f60758B0;

    /* renamed from: C0 */
    public int f60759C0;

    /* renamed from: D0 */
    public int f60760D0;

    /* renamed from: E0 */
    public ColorFilter f60761E0;

    /* renamed from: F0 */
    public PorterDuffColorFilter f60762F0;

    /* renamed from: G0 */
    public ColorStateList f60763G0;

    /* renamed from: H */
    public ColorStateList f60764H;

    /* renamed from: H0 */
    public PorterDuff.Mode f60765H0;

    /* renamed from: I */
    public ColorStateList f60766I;

    /* renamed from: I0 */
    public int[] f60767I0;

    /* renamed from: J */
    public float f60768J;

    /* renamed from: J0 */
    public ColorStateList f60769J0;

    /* renamed from: K */
    public float f60770K;

    /* renamed from: K0 */
    public WeakReference f60771K0;

    /* renamed from: L */
    public ColorStateList f60772L;

    /* renamed from: L0 */
    public TextUtils.TruncateAt f60773L0;

    /* renamed from: M */
    public float f60774M;

    /* renamed from: M0 */
    public boolean f60775M0;

    /* renamed from: N */
    public ColorStateList f60776N;

    /* renamed from: N0 */
    public int f60777N0;

    /* renamed from: O */
    public CharSequence f60778O;

    /* renamed from: O0 */
    public boolean f60779O0;

    /* renamed from: P */
    public boolean f60780P;

    /* renamed from: Q */
    public Drawable f60781Q;

    /* renamed from: R */
    public ColorStateList f60782R;

    /* renamed from: S */
    public float f60783S;

    /* renamed from: T */
    public boolean f60784T;

    /* renamed from: U */
    public boolean f60785U;

    /* renamed from: V */
    public Drawable f60786V;

    /* renamed from: W */
    public RippleDrawable f60787W;

    /* renamed from: X */
    public ColorStateList f60788X;

    /* renamed from: Y */
    public float f60789Y;

    /* renamed from: Z */
    public SpannableStringBuilder f60790Z;

    /* renamed from: a0 */
    public boolean f60791a0;

    /* renamed from: b0 */
    public boolean f60792b0;

    /* renamed from: c0 */
    public Drawable f60793c0;

    /* renamed from: d0 */
    public ColorStateList f60794d0;

    /* renamed from: e0 */
    public C10716e21 f60795e0;

    /* renamed from: f0 */
    public C10716e21 f60796f0;

    /* renamed from: g0 */
    public float f60797g0;

    /* renamed from: h0 */
    public float f60798h0;

    /* renamed from: i0 */
    public float f60799i0;

    /* renamed from: j0 */
    public float f60800j0;

    /* renamed from: k0 */
    public float f60801k0;

    /* renamed from: l0 */
    public float f60802l0;

    /* renamed from: m0 */
    public float f60803m0;

    /* renamed from: n0 */
    public float f60804n0;

    /* renamed from: o0 */
    public final Context f60805o0;

    /* renamed from: p0 */
    public final Paint f60806p0;

    /* renamed from: q0 */
    public final Paint.FontMetrics f60807q0;

    /* renamed from: r0 */
    public final RectF f60808r0;

    /* renamed from: s0 */
    public final PointF f60809s0;

    /* renamed from: t0 */
    public final Path f60810t0;

    /* renamed from: u0 */
    public final D72 f60811u0;

    /* renamed from: v0 */
    public int f60812v0;

    /* renamed from: w0 */
    public int f60813w0;

    /* renamed from: x0 */
    public int f60814x0;

    /* renamed from: y0 */
    public int f60815y0;

    /* renamed from: z0 */
    public int f60816z0;

    public C8468xw(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968832, 2132018629);
        this.f60770K = -1.0f;
        this.f60806p0 = new Paint(1);
        this.f60807q0 = new Paint.FontMetrics();
        this.f60808r0 = new RectF();
        this.f60809s0 = new PointF();
        this.f60810t0 = new Path();
        this.f60760D0 = 255;
        this.f60765H0 = PorterDuff.Mode.SRC_IN;
        this.f60771K0 = new WeakReference(null);
        m6413m(context);
        this.f60805o0 = context;
        D72 d72 = new D72(this);
        this.f60811u0 = d72;
        this.f60778O = "";
        d72.f2447a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f60755P0;
        setState(iArr);
        m35915U(iArr);
        this.f60775M0 = true;
        f60756Q0.setTint(-1);
    }

    /* renamed from: B */
    public static boolean m35894B(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: C */
    public static boolean m35895C(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: d0 */
    public static void m35896d0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: A */
    public final float m35897A() {
        if (!this.f60779O0) {
            return this.f60770K;
        }
        float[] fArr = this.f13168C;
        return fArr != null ? fArr[3] : this.f13172b.f11613a.mo631c().f2682e.mo1136a(m6407g());
    }

    /* renamed from: D */
    public final void m35898D() {
        InterfaceC8399ww interfaceC8399ww = (InterfaceC8399ww) this.f60771K0.get();
        if (interfaceC8399ww != null) {
            Chip chip = (Chip) interfaceC8399ww;
            chip.m16437c(chip.f27095p);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014d  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m35899E(int[] r10, int[] r11) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8468xw.m35899E(int[], int[]):boolean");
    }

    /* renamed from: F */
    public final void m35900F(boolean z) {
        if (this.f60791a0 != z) {
            this.f60791a0 = z;
            float m35926y = m35926y();
            if (!z && this.f60758B0) {
                this.f60758B0 = false;
            }
            float m35926y2 = m35926y();
            invalidateSelf();
            if (m35926y != m35926y2) {
                m35898D();
            }
        }
    }

    /* renamed from: G */
    public final void m35901G(Drawable drawable) {
        if (this.f60793c0 != drawable) {
            float m35926y = m35926y();
            this.f60793c0 = drawable;
            float m35926y2 = m35926y();
            m35896d0(this.f60793c0);
            m35924w(this.f60793c0);
            invalidateSelf();
            if (m35926y != m35926y2) {
                m35898D();
            }
        }
    }

    /* renamed from: H */
    public final void m35902H(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f60794d0 != colorStateList) {
            this.f60794d0 = colorStateList;
            if (this.f60792b0 && (drawable = this.f60793c0) != null && this.f60791a0) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: I */
    public final void m35903I(boolean z) {
        if (this.f60792b0 != z) {
            boolean m35921a0 = m35921a0();
            this.f60792b0 = z;
            boolean m35921a02 = m35921a0();
            if (m35921a0 != m35921a02) {
                if (m35921a02) {
                    m35924w(this.f60793c0);
                } else {
                    m35896d0(this.f60793c0);
                }
                invalidateSelf();
                m35898D();
            }
        }
    }

    /* renamed from: J */
    public final void m35904J(float f) {
        if (this.f60770K != f) {
            this.f60770K = f;
            setShapeAppearanceModel(m6409i().mo629a(f));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K */
    public final void m35905K(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f60781Q;
        if (drawable3 != 0) {
            boolean z = drawable3 instanceof Hv2;
            drawable2 = drawable3;
            if (z) {
                drawable2 = null;
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float m35926y = m35926y();
            this.f60781Q = drawable != null ? drawable.mutate() : null;
            float m35926y2 = m35926y();
            m35896d0(drawable2);
            if (m35922b0()) {
                m35924w(this.f60781Q);
            }
            invalidateSelf();
            if (m35926y != m35926y2) {
                m35898D();
            }
        }
    }

    /* renamed from: L */
    public final void m35906L(float f) {
        if (this.f60783S != f) {
            float m35926y = m35926y();
            this.f60783S = f;
            float m35926y2 = m35926y();
            invalidateSelf();
            if (m35926y != m35926y2) {
                m35898D();
            }
        }
    }

    /* renamed from: M */
    public final void m35907M(ColorStateList colorStateList) {
        this.f60784T = true;
        if (this.f60782R != colorStateList) {
            this.f60782R = colorStateList;
            if (m35922b0()) {
                this.f60781Q.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: N */
    public final void m35908N(boolean z) {
        if (this.f60780P != z) {
            boolean m35922b0 = m35922b0();
            this.f60780P = z;
            boolean m35922b02 = m35922b0();
            if (m35922b0 != m35922b02) {
                if (m35922b02) {
                    m35924w(this.f60781Q);
                } else {
                    m35896d0(this.f60781Q);
                }
                invalidateSelf();
                m35898D();
            }
        }
    }

    /* renamed from: O */
    public final void m35909O(ColorStateList colorStateList) {
        if (this.f60772L != colorStateList) {
            this.f60772L = colorStateList;
            if (this.f60779O0) {
                PW0 pw0 = this.f13172b;
                if (pw0.f11616d != colorStateList) {
                    pw0.f11616d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    /* renamed from: P */
    public final void m35910P(float f) {
        if (this.f60774M != f) {
            this.f60774M = f;
            this.f60806p0.setStrokeWidth(f);
            if (this.f60779O0) {
                this.f13172b.f11622j = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q */
    public final void m35911Q(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f60786V;
        if (drawable3 != 0) {
            boolean z = drawable3 instanceof Hv2;
            drawable2 = drawable3;
            if (z) {
                drawable2 = null;
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float m35927z = m35927z();
            this.f60786V = drawable != null ? drawable.mutate() : null;
            this.f60787W = new RippleDrawable(AbstractC12557pJ1.m33213b(this.f60776N), this.f60786V, f60756Q0);
            float m35927z2 = m35927z();
            m35896d0(drawable2);
            if (m35923c0()) {
                m35924w(this.f60786V);
            }
            invalidateSelf();
            if (m35927z != m35927z2) {
                m35898D();
            }
        }
    }

    /* renamed from: R */
    public final void m35912R(float f) {
        if (this.f60803m0 != f) {
            this.f60803m0 = f;
            invalidateSelf();
            if (m35923c0()) {
                m35898D();
            }
        }
    }

    /* renamed from: S */
    public final void m35913S(float f) {
        if (this.f60789Y != f) {
            this.f60789Y = f;
            invalidateSelf();
            if (m35923c0()) {
                m35898D();
            }
        }
    }

    /* renamed from: T */
    public final void m35914T(float f) {
        if (this.f60802l0 != f) {
            this.f60802l0 = f;
            invalidateSelf();
            if (m35923c0()) {
                m35898D();
            }
        }
    }

    /* renamed from: U */
    public final boolean m35915U(int[] iArr) {
        if (Arrays.equals(this.f60767I0, iArr)) {
            return false;
        }
        this.f60767I0 = iArr;
        if (m35923c0()) {
            return m35899E(getState(), iArr);
        }
        return false;
    }

    /* renamed from: V */
    public final void m35916V(ColorStateList colorStateList) {
        if (this.f60788X != colorStateList) {
            this.f60788X = colorStateList;
            if (m35923c0()) {
                this.f60786V.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: W */
    public final void m35917W(boolean z) {
        if (this.f60785U != z) {
            boolean m35923c0 = m35923c0();
            this.f60785U = z;
            boolean m35923c02 = m35923c0();
            if (m35923c0 != m35923c02) {
                if (m35923c02) {
                    m35924w(this.f60786V);
                } else {
                    m35896d0(this.f60786V);
                }
                invalidateSelf();
                m35898D();
            }
        }
    }

    /* renamed from: X */
    public final void m35918X(float f) {
        if (this.f60799i0 != f) {
            float m35926y = m35926y();
            this.f60799i0 = f;
            float m35926y2 = m35926y();
            invalidateSelf();
            if (m35926y != m35926y2) {
                m35898D();
            }
        }
    }

    /* renamed from: Y */
    public final void m35919Y(float f) {
        if (this.f60798h0 != f) {
            float m35926y = m35926y();
            this.f60798h0 = f;
            float m35926y2 = m35926y();
            invalidateSelf();
            if (m35926y != m35926y2) {
                m35898D();
            }
        }
    }

    /* renamed from: Z */
    public final void m35920Z(ColorStateList colorStateList) {
        if (this.f60776N != colorStateList) {
            this.f60776N = colorStateList;
            this.f60769J0 = null;
            onStateChange(getState());
        }
    }

    @Override // p000.C72
    /* renamed from: a */
    public final void mo1005a() {
        m35898D();
        invalidateSelf();
    }

    /* renamed from: a0 */
    public final boolean m35921a0() {
        return this.f60792b0 && this.f60793c0 != null && this.f60758B0;
    }

    /* renamed from: b0 */
    public final boolean m35922b0() {
        return this.f60780P && this.f60781Q != null;
    }

    /* renamed from: c0 */
    public final boolean m35923c0() {
        return this.f60785U && this.f60786V != null;
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Canvas canvas2;
        int i2;
        float f;
        float f2;
        int i3;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.f60760D0) == 0) {
            return;
        }
        if (i < 255) {
            canvas2 = canvas;
            i2 = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            i2 = 0;
        }
        boolean z = this.f60779O0;
        Paint paint = this.f60806p0;
        RectF rectF = this.f60808r0;
        if (!z) {
            paint.setColor(this.f60812v0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, m35897A(), m35897A(), paint);
        }
        if (!this.f60779O0) {
            paint.setColor(this.f60813w0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f60761E0;
            if (colorFilter == null) {
                colorFilter = this.f60762F0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, m35897A(), m35897A(), paint);
        }
        if (this.f60779O0) {
            super.draw(canvas);
        }
        if (this.f60774M > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !this.f60779O0) {
            paint.setColor(this.f60815y0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f60779O0) {
                ColorFilter colorFilter2 = this.f60761E0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f60762F0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f3 = bounds.left;
            float f4 = this.f60774M / 2.0f;
            rectF.set(f3 + f4, bounds.top + f4, bounds.right - f4, bounds.bottom - f4);
            float f5 = this.f60770K - (this.f60774M / 2.0f);
            canvas2.drawRoundRect(rectF, f5, f5, paint);
        }
        paint.setColor(this.f60816z0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.f60779O0) {
            RectF rectF2 = new RectF(bounds);
            DS1 mo631c = this.f13172b.f11613a.mo631c();
            float[] fArr = this.f13168C;
            float f6 = this.f13172b.f11621i;
            C0941O5 c0941o5 = this.f13188r;
            FS1 fs1 = this.f13189s;
            f = 2.0f;
            Path path = this.f60810t0;
            fs1.m2285a(mo631c, fArr, f6, rectF2, c0941o5, path);
            m6405e(canvas2, paint, path, this.f13172b.f11613a.mo631c(), this.f13168C, m6407g());
        } else {
            canvas2.drawRoundRect(rectF, m35897A(), m35897A(), paint);
            f = 2.0f;
        }
        if (m35922b0()) {
            m35925x(bounds, rectF);
            float f7 = rectF.left;
            float f8 = rectF.top;
            canvas2.translate(f7, f8);
            this.f60781Q.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f60781Q.draw(canvas2);
            canvas2.translate(-f7, -f8);
        }
        if (m35921a0()) {
            m35925x(bounds, rectF);
            float f9 = rectF.left;
            float f10 = rectF.top;
            canvas2.translate(f9, f10);
            this.f60793c0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f60793c0.draw(canvas2);
            canvas2.translate(-f9, -f10);
        }
        if (this.f60775M0 && this.f60778O != null) {
            PointF pointF = this.f60809s0;
            pointF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f60778O;
            D72 d72 = this.f60811u0;
            if (charSequence != null) {
                float m35926y = m35926y() + this.f60797g0 + this.f60800j0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + m35926y;
                } else {
                    pointF.x = bounds.right - m35926y;
                    align = Paint.Align.RIGHT;
                }
                float centerY = bounds.centerY();
                TextPaint textPaint = d72.f2447a;
                Paint.FontMetrics fontMetrics = this.f60807q0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = centerY - ((fontMetrics.descent + fontMetrics.ascent) / f);
            }
            rectF.setEmpty();
            if (this.f60778O != null) {
                float m35926y2 = m35926y() + this.f60797g0 + this.f60800j0;
                float m35927z = m35927z() + this.f60804n0 + this.f60801k0;
                if (getLayoutDirection() == 0) {
                    rectF.left = bounds.left + m35926y2;
                    rectF.right = bounds.right - m35927z;
                } else {
                    rectF.left = bounds.left + m35927z;
                    rectF.right = bounds.right - m35926y2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            S62 s62 = d72.f2453g;
            TextPaint textPaint2 = d72.f2447a;
            if (s62 != null) {
                textPaint2.drawableState = getState();
                d72.f2453g.m6642d(this.f60805o0, textPaint2, d72.f2448b);
            }
            textPaint2.setTextAlign(align);
            String charSequence2 = this.f60778O.toString();
            if (d72.f2451e) {
                d72.m1466a(charSequence2);
                f2 = d72.f2449c;
            } else {
                f2 = d72.f2449c;
            }
            boolean z2 = Math.round(f2) > Math.round(rectF.width());
            if (z2) {
                int save = canvas2.save();
                canvas2.clipRect(rectF);
                i3 = save;
            } else {
                i3 = 0;
            }
            CharSequence charSequence3 = this.f60778O;
            if (z2 && this.f60773L0 != null) {
                charSequence3 = TextUtils.ellipsize(charSequence3, textPaint2, rectF.width(), this.f60773L0);
            }
            canvas.drawText(charSequence3, 0, charSequence3.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z2) {
                canvas2.restoreToCount(i3);
            }
        }
        if (m35923c0()) {
            rectF.setEmpty();
            if (m35923c0()) {
                float f11 = this.f60804n0 + this.f60803m0;
                if (getLayoutDirection() == 0) {
                    float f12 = bounds.right - f11;
                    rectF.right = f12;
                    rectF.left = f12 - this.f60789Y;
                } else {
                    float f13 = bounds.left + f11;
                    rectF.left = f13;
                    rectF.right = f13 + this.f60789Y;
                }
                float exactCenterY = bounds.exactCenterY();
                float f14 = this.f60789Y;
                float f15 = exactCenterY - (f14 / f);
                rectF.top = f15;
                rectF.bottom = f15 + f14;
            }
            float f16 = rectF.left;
            float f17 = rectF.top;
            canvas2.translate(f16, f17);
            this.f60786V.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f60787W.setBounds(this.f60786V.getBounds());
            this.f60787W.jumpToCurrentState();
            this.f60787W.draw(canvas2);
            canvas2.translate(-f16, -f17);
        }
        if (this.f60760D0 < 255) {
            canvas2.restoreToCount(i2);
        }
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f60760D0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f60761E0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f60768J;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f;
        float m35926y = m35926y() + this.f60797g0 + this.f60800j0;
        String charSequence = this.f60778O.toString();
        D72 d72 = this.f60811u0;
        if (d72.f2451e) {
            d72.m1466a(charSequence);
            f = d72.f2449c;
        } else {
            f = d72.f2449c;
        }
        return Math.min(Math.round(m35927z() + f + m35926y + this.f60801k0 + this.f60804n0), this.f60777N0);
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.f60779O0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f60768J, this.f60770K);
        } else {
            outline.setRoundRect(bounds, this.f60770K);
            outline2 = outline;
        }
        outline2.setAlpha(this.f60760D0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (m35894B(this.f60764H) || m35894B(this.f60766I) || m35894B(this.f60772L)) {
            return true;
        }
        S62 s62 = this.f60811u0.f2453g;
        if (s62 == null || (colorStateList = s62.f13659k) == null || !colorStateList.isStateful()) {
            return (this.f60792b0 && this.f60793c0 != null && this.f60791a0) || m35895C(this.f60781Q) || m35895C(this.f60793c0) || m35894B(this.f60763G0);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m35922b0()) {
            onLayoutDirectionChanged |= this.f60781Q.setLayoutDirection(i);
        }
        if (m35921a0()) {
            onLayoutDirectionChanged |= this.f60793c0.setLayoutDirection(i);
        }
        if (m35923c0()) {
            onLayoutDirectionChanged |= this.f60786V.setLayoutDirection(i);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (m35922b0()) {
            onLevelChange |= this.f60781Q.setLevel(i);
        }
        if (m35921a0()) {
            onLevelChange |= this.f60793c0.setLevel(i);
        }
        if (m35923c0()) {
            onLevelChange |= this.f60786V.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.f60779O0) {
            super.onStateChange(iArr);
        }
        return m35899E(iArr, this.f60767I0);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.f60760D0 != i) {
            this.f60760D0 = i;
            invalidateSelf();
        }
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f60761E0 != colorFilter) {
            this.f60761E0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f60763G0 != colorStateList) {
            this.f60763G0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f60765H0 != mode) {
            this.f60765H0 = mode;
            ColorStateList colorStateList = this.f60763G0;
            this.f60762F0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m35922b0()) {
            visible |= this.f60781Q.setVisible(z, z2);
        }
        if (m35921a0()) {
            visible |= this.f60793c0.setVisible(z, z2);
        }
        if (m35923c0()) {
            visible |= this.f60786V.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: w */
    public final void m35924w(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f60786V) {
            drawable.setTintList(this.f60788X);
            if (drawable.isStateful()) {
                drawable.setState(this.f60767I0);
                return;
            }
            return;
        }
        Drawable drawable2 = this.f60781Q;
        if (drawable == drawable2 && this.f60784T) {
            drawable2.setTintList(this.f60782R);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* renamed from: x */
    public final void m35925x(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m35922b0() || m35921a0()) {
            float f = this.f60797g0 + this.f60798h0;
            Drawable drawable = this.f60758B0 ? this.f60793c0 : this.f60781Q;
            float f2 = this.f60783S;
            if (f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && drawable != null) {
                f2 = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + f2;
            } else {
                float f4 = rect.right - f;
                rectF.right = f4;
                rectF.left = f4 - f2;
            }
            Drawable drawable2 = this.f60758B0 ? this.f60793c0 : this.f60781Q;
            float f5 = this.f60783S;
            if (f5 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && drawable2 != null) {
                f5 = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f60805o0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= f5) {
                    f5 = drawable2.getIntrinsicHeight();
                }
            }
            float exactCenterY = rect.exactCenterY() - (f5 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + f5;
        }
    }

    /* renamed from: y */
    public final float m35926y() {
        if (!m35922b0() && !m35921a0()) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f = this.f60798h0;
        Drawable drawable = this.f60758B0 ? this.f60793c0 : this.f60781Q;
        float f2 = this.f60783S;
        if (f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && drawable != null) {
            f2 = drawable.getIntrinsicWidth();
        }
        return f2 + f + this.f60799i0;
    }

    /* renamed from: z */
    public final float m35927z() {
        return m35923c0() ? this.f60802l0 + this.f60789Y + this.f60803m0 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }
}
