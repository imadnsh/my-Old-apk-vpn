package p000;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import com.google.android.material.internal.StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException;
import com.google.android.material.textfield.TextInputLayout;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: oz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7860oz {

    /* renamed from: B */
    public CharSequence f54450B;

    /* renamed from: C */
    public CharSequence f54451C;

    /* renamed from: D */
    public boolean f54452D;

    /* renamed from: F */
    public float f54454F;

    /* renamed from: G */
    public float f54455G;

    /* renamed from: H */
    public float f54456H;

    /* renamed from: I */
    public float f54457I;

    /* renamed from: J */
    public float f54458J;

    /* renamed from: K */
    public int f54459K;

    /* renamed from: L */
    public int f54460L;

    /* renamed from: M */
    public int[] f54461M;

    /* renamed from: N */
    public boolean f54462N;

    /* renamed from: O */
    public final TextPaint f54463O;

    /* renamed from: P */
    public final TextPaint f54464P;

    /* renamed from: Q */
    public TimeInterpolator f54465Q;

    /* renamed from: R */
    public TimeInterpolator f54466R;

    /* renamed from: S */
    public float f54467S;

    /* renamed from: T */
    public float f54468T;

    /* renamed from: U */
    public float f54469U;

    /* renamed from: V */
    public ColorStateList f54470V;

    /* renamed from: W */
    public float f54471W;

    /* renamed from: X */
    public float f54472X;

    /* renamed from: Y */
    public float f54473Y;

    /* renamed from: Z */
    public StaticLayout f54474Z;

    /* renamed from: a */
    public final TextInputLayout f54475a;

    /* renamed from: a0 */
    public float f54476a0;

    /* renamed from: b */
    public float f54477b;

    /* renamed from: b0 */
    public float f54478b0;

    /* renamed from: c */
    public final Rect f54479c;

    /* renamed from: c0 */
    public float f54480c0;

    /* renamed from: d */
    public final Rect f54481d;

    /* renamed from: d0 */
    public CharSequence f54482d0;

    /* renamed from: e */
    public final RectF f54483e;

    /* renamed from: j */
    public ColorStateList f54493j;

    /* renamed from: k */
    public ColorStateList f54495k;

    /* renamed from: k0 */
    public boolean f54496k0;

    /* renamed from: l */
    public int f54497l;

    /* renamed from: m */
    public float f54498m;

    /* renamed from: n */
    public float f54499n;

    /* renamed from: o */
    public float f54500o;

    /* renamed from: p */
    public float f54501p;

    /* renamed from: q */
    public float f54502q;

    /* renamed from: r */
    public float f54503r;

    /* renamed from: s */
    public Typeface f54504s;

    /* renamed from: t */
    public Typeface f54505t;

    /* renamed from: u */
    public Typeface f54506u;

    /* renamed from: v */
    public Typeface f54507v;

    /* renamed from: w */
    public Typeface f54508w;

    /* renamed from: x */
    public Typeface f54509x;

    /* renamed from: y */
    public Typeface f54510y;

    /* renamed from: z */
    public C7499ju f54511z;

    /* renamed from: f */
    public int f54485f = 16;

    /* renamed from: g */
    public int f54487g = 16;

    /* renamed from: h */
    public float f54489h = 15.0f;

    /* renamed from: i */
    public float f54491i = 15.0f;

    /* renamed from: A */
    public final TextUtils.TruncateAt f54449A = TextUtils.TruncateAt.END;

    /* renamed from: E */
    public final boolean f54453E = true;

    /* renamed from: e0 */
    public int f54484e0 = 1;

    /* renamed from: f0 */
    public int f54486f0 = 1;

    /* renamed from: g0 */
    public final float f54488g0 = 1.0f;

    /* renamed from: h0 */
    public final int f54490h0 = 1;

    /* renamed from: i0 */
    public int f54492i0 = -1;

    /* renamed from: j0 */
    public int f54494j0 = -1;

    public C7860oz(TextInputLayout textInputLayout) {
        this.f54475a = textInputLayout;
        TextPaint textPaint = new TextPaint(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
        this.f54463O = textPaint;
        this.f54464P = new TextPaint(textPaint);
        this.f54481d = new Rect();
        this.f54479c = new Rect();
        this.f54483e = new RectF();
        m33116i(textInputLayout.getContext().getResources().getConfiguration());
    }

    /* renamed from: a */
    public static int m33108a(float f, int i, int i2) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), Math.round((Color.red(i2) * f) + (Color.red(i) * f2)), Math.round((Color.green(i2) * f) + (Color.green(i) * f2)), Math.round((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    /* renamed from: h */
    public static float m33109h(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return AbstractC7547kd.m32015a(f, f2, f3);
    }

    /* renamed from: b */
    public final void m33110b() {
        float f = this.f54477b;
        float f2 = this.f54479c.left;
        Rect rect = this.f54481d;
        float m33109h = m33109h(f2, rect.left, f, this.f54465Q);
        RectF rectF = this.f54483e;
        rectF.left = m33109h;
        rectF.top = m33109h(this.f54498m, this.f54499n, f, this.f54465Q);
        rectF.right = m33109h(r1.right, rect.right, f, this.f54465Q);
        rectF.bottom = m33109h(r1.bottom, rect.bottom, f, this.f54465Q);
        this.f54502q = m33109h(this.f54500o, this.f54501p, f, this.f54465Q);
        this.f54503r = m33109h(this.f54498m, this.f54499n, f, this.f54465Q);
        m33112d(f, false);
        TextInputLayout textInputLayout = this.f54475a;
        textInputLayout.postInvalidateOnAnimation();
        float f3 = this.f54471W;
        float f4 = this.f54472X;
        TextPaint textPaint = this.f54463O;
        if (f3 != f4) {
            textPaint.setLetterSpacing(m33109h(f4, f3, f, AbstractC7547kd.f51028b));
        } else {
            textPaint.setLetterSpacing(f3);
        }
        P50 p50 = AbstractC7547kd.f51028b;
        this.f54478b0 = 1.0f - m33109h(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f - f, p50);
        textInputLayout.postInvalidateOnAnimation();
        this.f54480c0 = m33109h(1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, p50);
        textInputLayout.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f54495k;
        ColorStateList colorStateList2 = this.f54493j;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(m33108a(f, m33115g(colorStateList2), m33115g(this.f54495k)));
        } else {
            textPaint.setColor(m33115g(colorStateList));
        }
        this.f54456H = AbstractC7547kd.m32015a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f54467S, f);
        this.f54457I = AbstractC7547kd.m32015a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f54468T, f);
        this.f54458J = AbstractC7547kd.m32015a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f54469U, f);
        int m33108a = m33108a(f, 0, m33115g(this.f54470V));
        this.f54459K = m33108a;
        textPaint.setShadowLayer(this.f54456H, this.f54457I, this.f54458J, m33108a);
        textInputLayout.postInvalidateOnAnimation();
    }

    /* renamed from: c */
    public final boolean m33111c(CharSequence charSequence) {
        boolean z = this.f54475a.getLayoutDirection() == 1;
        if (this.f54453E) {
            return (z ? A72.f77d : A72.f76c).m5395j(charSequence.length(), charSequence);
        }
        return z;
    }

    /* renamed from: d */
    public final void m33112d(float f, boolean z) {
        float f2;
        Typeface typeface;
        float f3;
        if (this.f54450B == null) {
            return;
        }
        float width = this.f54481d.width();
        float width2 = this.f54479c.width();
        if (Math.abs(f - 1.0f) < 1.0E-5f) {
            f2 = m33122o() ? this.f54491i : this.f54489h;
            f3 = m33122o() ? this.f54471W : this.f54472X;
            this.f54454F = m33122o() ? 1.0f : m33109h(this.f54489h, this.f54491i, f, this.f54466R) / this.f54489h;
            if (!m33122o()) {
                width = width2;
            }
            typeface = this.f54504s;
            width2 = width;
        } else {
            f2 = this.f54489h;
            float f4 = this.f54472X;
            typeface = this.f54507v;
            if (Math.abs(f - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) < 1.0E-5f) {
                this.f54454F = 1.0f;
            } else {
                this.f54454F = m33109h(this.f54489h, this.f54491i, f, this.f54466R) / this.f54489h;
            }
            float f5 = this.f54491i / this.f54489h;
            float f6 = width2 * f5;
            if (!z && f6 > width && m33122o()) {
                width2 = Math.min(width / f5, width2);
            }
            f3 = f4;
        }
        int i = f < 0.5f ? this.f54484e0 : this.f54486f0;
        TextPaint textPaint = this.f54463O;
        if (width2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            boolean z2 = this.f54455G != f2;
            boolean z3 = this.f54473Y != f3;
            boolean z4 = this.f54510y != typeface;
            StaticLayout staticLayout = this.f54474Z;
            boolean z5 = z2 || z3 || (staticLayout != null && (width2 > ((float) staticLayout.getWidth()) ? 1 : (width2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z4 || (this.f54460L != i) || this.f54462N;
            this.f54455G = f2;
            this.f54473Y = f3;
            this.f54510y = typeface;
            this.f54462N = false;
            this.f54460L = i;
            textPaint.setLinearText(this.f54454F != 1.0f);
            r7 = z5;
        }
        if (this.f54451C == null || r7) {
            textPaint.setTextSize(this.f54455G);
            textPaint.setTypeface(this.f54510y);
            textPaint.setLetterSpacing(this.f54473Y);
            boolean m33111c = m33111c(this.f54450B);
            this.f54452D = m33111c;
            StaticLayout m33113e = m33113e(((this.f54484e0 > 1 || this.f54486f0 > 1) && !m33111c) ? i : 1, textPaint, this.f54450B, width2 * (m33122o() ? 1.0f : this.f54454F), this.f54452D);
            this.f54474Z = m33113e;
            this.f54451C = m33113e.getText();
        }
    }

    /* renamed from: e */
    public final StaticLayout m33113e(int i, TextPaint textPaint, CharSequence charSequence, float f, boolean z) {
        Layout.Alignment alignment;
        StaticLayout staticLayout = null;
        try {
            if (i == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f54485f, this.f54452D ? 1 : 0) & 7;
                alignment = absoluteGravity != 1 ? absoluteGravity != 5 ? this.f54452D ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f54452D ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
            }
            B02 b02 = new B02(charSequence, textPaint, (int) f);
            b02.f763l = this.f54449A;
            b02.f762k = z;
            b02.f756e = alignment;
            b02.f761j = false;
            b02.f757f = i;
            float f2 = this.f54488g0;
            b02.f758g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            b02.f759h = f2;
            b02.f760i = this.f54490h0;
            b02.f764m = null;
            staticLayout = b02.m425a();
        } catch (StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException e) {
            AbstractC6925S.m30752i("CollapsingTextHelper", e.getCause().getMessage(), e);
        }
        staticLayout.getClass();
        return staticLayout;
    }

    /* renamed from: f */
    public final float m33114f() {
        int i = this.f54492i0;
        if (i != -1) {
            return i;
        }
        float f = this.f54491i;
        TextPaint textPaint = this.f54464P;
        textPaint.setTextSize(f);
        textPaint.setTypeface(this.f54504s);
        textPaint.setLetterSpacing(this.f54471W);
        return -textPaint.ascent();
    }

    /* renamed from: g */
    public final int m33115g(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f54461M;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* renamed from: i */
    public final void m33116i(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f54506u;
            if (typeface != null) {
                this.f54505t = AbstractC0677K8.m4021S(configuration, typeface);
            }
            Typeface typeface2 = this.f54509x;
            if (typeface2 != null) {
                this.f54508w = AbstractC0677K8.m4021S(configuration, typeface2);
            }
            Typeface typeface3 = this.f54505t;
            if (typeface3 == null) {
                typeface3 = this.f54506u;
            }
            this.f54504s = typeface3;
            Typeface typeface4 = this.f54508w;
            if (typeface4 == null) {
                typeface4 = this.f54509x;
            }
            this.f54507v = typeface4;
            m33117j(true);
        }
    }

    /* renamed from: j */
    public final void m33117j(boolean z) {
        float measureText;
        TextInputLayout textInputLayout = this.f54475a;
        if ((textInputLayout.getHeight() <= 0 || textInputLayout.getWidth() <= 0) && !z) {
            return;
        }
        m33112d(1.0f, z);
        CharSequence charSequence = this.f54451C;
        TextPaint textPaint = this.f54463O;
        if (charSequence != null && this.f54474Z != null) {
            this.f54482d0 = m33122o() ? TextUtils.ellipsize(this.f54451C, textPaint, this.f54474Z.getWidth(), this.f54449A) : this.f54451C;
        }
        CharSequence charSequence2 = this.f54482d0;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (charSequence2 != null) {
            this.f54476a0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f54476a0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f54487g, this.f54452D ? 1 : 0);
        int i = absoluteGravity & 112;
        Rect rect = this.f54481d;
        if (i == 48) {
            this.f54499n = rect.top;
        } else if (i != 80) {
            this.f54499n = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f54499n = textPaint.ascent() + rect.bottom;
        }
        int i2 = absoluteGravity & 8388615;
        if (i2 == 1) {
            this.f54501p = rect.centerX() - (this.f54476a0 / 2.0f);
        } else if (i2 != 5) {
            this.f54501p = rect.left;
        } else {
            this.f54501p = rect.right - this.f54476a0;
        }
        if (this.f54476a0 <= rect.width()) {
            float f2 = this.f54501p;
            float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rect.left - f2) + f2;
            this.f54501p = max;
            this.f54501p = Math.min(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rect.right - (this.f54476a0 + max)) + max;
        }
        float f3 = this.f54491i;
        TextPaint textPaint2 = this.f54464P;
        textPaint2.setTextSize(f3);
        textPaint2.setTypeface(this.f54504s);
        textPaint2.setLetterSpacing(this.f54471W);
        if (textPaint2.descent() + (-textPaint2.ascent()) <= rect.height()) {
            float f4 = this.f54499n;
            float max2 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rect.top - f4) + f4;
            this.f54499n = max2;
            this.f54499n = Math.min(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, rect.bottom - (m33114f() + max2)) + max2;
        }
        m33112d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z);
        float height = this.f54474Z != null ? r15.getHeight() : 0.0f;
        StaticLayout staticLayout = this.f54474Z;
        if (staticLayout == null || this.f54484e0 <= 1) {
            CharSequence charSequence3 = this.f54451C;
            measureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            measureText = staticLayout.getWidth();
        }
        StaticLayout staticLayout2 = this.f54474Z;
        this.f54497l = staticLayout2 != null ? staticLayout2.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f54485f, this.f54452D ? 1 : 0);
        int i3 = absoluteGravity2 & 112;
        Rect rect2 = this.f54479c;
        if (i3 == 48) {
            this.f54498m = rect2.top;
        } else if (i3 != 80) {
            this.f54498m = rect2.centerY() - (height / 2.0f);
        } else {
            float f5 = rect2.bottom - height;
            if (this.f54496k0) {
                f = textPaint.descent();
            }
            this.f54498m = f5 + f;
        }
        int i4 = absoluteGravity2 & 8388615;
        if (i4 == 1) {
            this.f54500o = rect2.centerX() - (measureText / 2.0f);
        } else if (i4 != 5) {
            this.f54500o = rect2.left;
        } else {
            this.f54500o = rect2.right - measureText;
        }
        m33112d(this.f54477b, false);
        textInputLayout.postInvalidateOnAnimation();
        m33110b();
    }

    /* renamed from: k */
    public final void m33118k(ColorStateList colorStateList) {
        if (this.f54495k == colorStateList && this.f54493j == colorStateList) {
            return;
        }
        this.f54495k = colorStateList;
        this.f54493j = colorStateList;
        m33117j(false);
    }

    /* renamed from: l */
    public final boolean m33119l(Typeface typeface) {
        C7499ju c7499ju = this.f54511z;
        if (c7499ju != null) {
            c7499ju.f50459m = true;
        }
        if (this.f54506u == typeface) {
            return false;
        }
        this.f54506u = typeface;
        Typeface m4021S = AbstractC0677K8.m4021S(this.f54475a.getContext().getResources().getConfiguration(), typeface);
        this.f54505t = m4021S;
        if (m4021S == null) {
            m4021S = this.f54506u;
        }
        this.f54504s = m4021S;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x000b, code lost:
    
        if (r3 > 1.0f) goto L4;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m33120m(float r3) {
        /*
            r2 = this;
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L7
        L5:
            r3 = r0
            goto Le
        L7:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto Le
            goto L5
        Le:
            float r0 = r2.f54477b
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L19
            r2.f54477b = r3
            r2.m33110b()
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7860oz.m33120m(float):void");
    }

    /* renamed from: n */
    public final void m33121n(Typeface typeface) {
        boolean z;
        boolean m33119l = m33119l(typeface);
        if (this.f54509x != typeface) {
            this.f54509x = typeface;
            Typeface m4021S = AbstractC0677K8.m4021S(this.f54475a.getContext().getResources().getConfiguration(), typeface);
            this.f54508w = m4021S;
            if (m4021S == null) {
                m4021S = this.f54509x;
            }
            this.f54507v = m4021S;
            z = true;
        } else {
            z = false;
        }
        if (m33119l || z) {
            m33117j(false);
        }
    }

    /* renamed from: o */
    public final boolean m33122o() {
        return this.f54486f0 == 1;
    }
}
