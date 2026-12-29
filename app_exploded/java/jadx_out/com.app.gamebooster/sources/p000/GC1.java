package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class GC1 extends C1634Yf implements InterfaceC10544cz1 {

    /* renamed from: t */
    public static final ViewGroup.LayoutParams f4837t = new ViewGroup.LayoutParams(0, 0);

    /* renamed from: h */
    public boolean f4838h;

    /* renamed from: i */
    public int f4839i;

    /* renamed from: j */
    public TextUtils.TruncateAt f4840j;

    /* renamed from: k */
    public boolean f4841k;

    /* renamed from: l */
    public float f4842l;

    /* renamed from: m */
    public float f4843m;

    /* renamed from: n */
    public float f4844n;

    /* renamed from: o */
    public int f4845o;

    /* renamed from: p */
    public boolean f4846p;

    /* renamed from: q */
    public boolean f4847q;

    /* renamed from: r */
    public EnumC9749Uh1 f4848r;

    /* renamed from: s */
    public Spannable f4849s;

    private ReactContext getReactContext() {
        Context context = getContext();
        return context instanceof AbstractC9899Xb2 ? (ReactContext) ((AbstractC9899Xb2) context).getBaseContext() : (ReactContext) context;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (AbstractC13935xn2.m35846f(this) != null) {
            C0134C2 m35845e = AbstractC13935xn2.m35845e(this);
            if (m35845e instanceof AbstractC13332u40) {
                return ((AbstractC13332u40) m35845e).m34841l(motionEvent) || super.dispatchHoverEvent(motionEvent);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C0134C2 m35845e = AbstractC13935xn2.m35845e(this);
        return (m35845e != null && getMovementMethod() == null && (m35845e instanceof JC1) && ((JC1) m35845e).m34842m(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: g */
    public final void m2512g() {
        if (!Float.isNaN(this.f4842l)) {
            setTextSize(0, this.f4842l);
        }
        if (Float.isNaN(this.f4844n)) {
            return;
        }
        super.setLetterSpacing(this.f4844n);
    }

    public int getGravityHorizontal() {
        return getGravity() & 8388615;
    }

    public Spannable getSpanned() {
        return this.f4849s;
    }

    /* renamed from: h */
    public final void m2513h() {
        this.f4839i = Integer.MAX_VALUE;
        this.f4841k = false;
        this.f4845o = 0;
        this.f4846p = false;
        this.f4847q = false;
        this.f4840j = TextUtils.TruncateAt.END;
        this.f4842l = Float.NaN;
        this.f4843m = Float.NaN;
        this.f4844n = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f4848r = EnumC9749Uh1.f15649b;
        this.f4849s = null;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    /* renamed from: i */
    public final void m2514i() {
        m2513h();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        AbstractC8978Ga2.m2689c0(this);
        setBreakStrategy(0);
        setMovementMethod(getDefaultMovementMethod());
        setJustificationMode(0);
        setLayoutParams(f4837t);
        TextUtils.TruncateAt truncateAt = null;
        setText((CharSequence) null);
        m2512g();
        setGravity(8388659);
        setNumberOfLines(this.f4839i);
        setAdjustFontSizeToFit(this.f4841k);
        setLinkifyMask(this.f4845o);
        setTextIsSelectable(this.f4846p);
        setIncludeFontPadding(true);
        setEnabled(true);
        setLinkifyMask(0);
        setEllipsizeLocation(this.f4840j);
        setEnabled(true);
        setFocusable(16);
        setHyphenationFrequency(0);
        if (this.f4839i != Integer.MAX_VALUE && !this.f4841k) {
            truncateAt = this.f4840j;
        }
        setEllipsize(truncateAt);
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (this.f4838h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (H82 h82 : (H82[]) spanned.getSpans(0, spanned.length(), H82.class)) {
                if (((C11947le0) h82).f51688l == drawable) {
                    invalidate();
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4846p) {
            setTextIsSelectable(false);
            setTextIsSelectable(true);
        } else {
            setTextIsSelectable(false);
        }
        if (this.f4838h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (H82 h82 : (H82[]) spanned.getSpans(0, spanned.length(), H82.class)) {
                C1631Ye c1631Ye = ((C11947le0) h82).f51687k;
                ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19323o);
                c1631Ye.f18709e = true;
                c1631Ye.m8650d();
            }
        }
    }

    @Override // p000.C1634Yf, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f4838h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (H82 h82 : (H82[]) spanned.getSpans(0, spanned.length(), H82.class)) {
                C1631Ye c1631Ye = ((C11947le0) h82).f51687k;
                ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19324p);
                c1631Ye.f18709e = false;
                c1631Ye.m8650d();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC13263th0.m34717h("ReactTextView.onDraw");
        try {
            Spannable spanned = getSpanned();
            if (this.f4841k && spanned != null && this.f4847q) {
                this.f4847q = false;
                AbstractC10575d92.m28772a(spanned, getWidth(), getHeight(), EnumC10372bw2.f22165b, this.f4843m, this.f4839i, getIncludeFontPadding(), getBreakStrategy(), getHyphenationFrequency(), Layout.Alignment.ALIGN_NORMAL, getJustificationMode(), getPaint());
                setText(spanned);
            }
            if (this.f4848r != EnumC9749Uh1.f15649b) {
                AbstractC8978Ga2.m2712p(this, canvas);
            }
            super.onDraw(canvas);
            Trace.endSection();
        } finally {
        }
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.f4838h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (H82 h82 : (H82[]) spanned.getSpans(0, spanned.length(), H82.class)) {
                C1631Ye c1631Ye = ((C11947le0) h82).f51687k;
                ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19323o);
                c1631Ye.f18709e = true;
                c1631Ye.m8650d();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        C0134C2 m35845e = AbstractC13935xn2.m35845e(this);
        if (m35845e != null && (m35845e instanceof JC1) && getMovementMethod() == null) {
            ((JC1) m35845e).m34845r(z, i, rect);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00df, code lost:
    
        if (r5 != false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    @Override // p000.C1634Yf, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.GC1.onLayout(boolean, int, int, int, int):void");
    }

    @Override // p000.C1634Yf, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        AbstractC13263th0.m34717h("ReactTextView.onMeasure");
        try {
            super.onMeasure(i, i2);
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.f4838h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (H82 h82 : (H82[]) spanned.getSpans(0, spanned.length(), H82.class)) {
                C1631Ye c1631Ye = ((C11947le0) h82).f51687k;
                ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19324p);
                c1631Ye.f18709e = false;
                c1631Ye.m8650d();
            }
        }
    }

    @Override // p000.InterfaceC10544cz1
    public final int reactTagForTouch(float f, float f2) {
        int i;
        CharSequence text = getText();
        int id = getId();
        int i2 = (int) f;
        int i3 = (int) f2;
        Layout layout = getLayout();
        if (layout != null) {
            int lineForVertical = layout.getLineForVertical(i3);
            int lineLeft = (int) layout.getLineLeft(lineForVertical);
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if ((text instanceof Spanned) && i2 >= lineLeft && i2 <= lineRight) {
                Spanned spanned = (Spanned) text;
                try {
                    int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i2);
                    C13031sC1[] c13031sC1Arr = (C13031sC1[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, C13031sC1.class);
                    if (c13031sC1Arr != null) {
                        int length = text.length();
                        for (int i4 = 0; i4 < c13031sC1Arr.length; i4++) {
                            int spanStart = spanned.getSpanStart(c13031sC1Arr[i4]);
                            int spanEnd = spanned.getSpanEnd(c13031sC1Arr[i4]);
                            if (spanEnd >= offsetForHorizontal && (i = spanEnd - spanStart) <= length) {
                                id = c13031sC1Arr[i4].f56796a;
                                length = i;
                            }
                        }
                        return id;
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    AbstractC13498v50.m35062h("ReactNative", "Crash in HorizontalMeasurementProvider: " + e.getMessage());
                }
            }
        }
        return id;
    }

    public void setAdjustFontSizeToFit(boolean z) {
        this.f4841k = z;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        AbstractC8978Ga2.m2699h0(this, Integer.valueOf(i));
    }

    public void setBorderRadius(float f) {
        EnumC0252Dp enumC0252Dp = EnumC0252Dp.f2938a;
        AbstractC8978Ga2.m2703k0(this, EnumC0252Dp.values()[0], Float.isNaN(f) ? null : new C11257hN0(AbstractC13263th0.m34702W(f), EnumC11420iN0.f47086a));
    }

    public void setBorderStyle(String str) {
        EnumC0452Gp m7857l;
        if (str == null) {
            m7857l = null;
        } else {
            EnumC0452Gp.f5279a.getClass();
            m7857l = W81.m7857l(str);
        }
        AbstractC8978Ga2.m2705l0(this, m7857l);
    }

    @Override // android.widget.TextView
    public void setBreakStrategy(int i) {
        super.setBreakStrategy(i);
        this.f4847q = true;
    }

    public void setEllipsizeLocation(TextUtils.TruncateAt truncateAt) {
        this.f4840j = truncateAt;
    }

    public void setFontSize(float f) {
        this.f4842l = (float) (this.f4841k ? Math.ceil(AbstractC13263th0.m34704Y(f, Float.NaN)) : Math.ceil(AbstractC13263th0.m34703X(f)));
        m2512g();
    }

    public void setGravityHorizontal(int i) {
        if (i == 0) {
            i = 8388611;
        }
        setGravity(i | (getGravity() & (-8388616)));
    }

    public void setGravityVertical(int i) {
        if (i == 0) {
            i = 48;
        }
        setGravity(i | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setHyphenationFrequency(int i) {
        super.setHyphenationFrequency(i);
        this.f4847q = true;
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z) {
        super.setIncludeFontPadding(z);
        this.f4847q = true;
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float f) {
        if (Float.isNaN(f)) {
            return;
        }
        this.f4844n = AbstractC13263th0.m34703X(f) / this.f4842l;
        m2512g();
    }

    public void setLinkifyMask(int i) {
        this.f4845o = i;
    }

    public void setMinimumFontSize(float f) {
        this.f4843m = f;
        this.f4847q = true;
    }

    public void setNumberOfLines(int i) {
        if (i == 0) {
            i = Integer.MAX_VALUE;
        }
        this.f4839i = i;
        setMaxLines(i);
        this.f4847q = true;
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f4848r = EnumC9749Uh1.f15649b;
        } else {
            EnumC9749Uh1.f15648a.getClass();
            EnumC9749Uh1 m7067d = C9695Th1.m7067d(str);
            if (m7067d == null) {
                m7067d = EnumC9749Uh1.f15649b;
            }
            this.f4848r = m7067d;
        }
        invalidate();
    }

    public void setSpanned(Spannable spannable) {
        this.f4849s = spannable;
        this.f4847q = true;
    }

    public void setText(FC1 fc1) {
        AbstractC13263th0.m34717h("ReactTextView.setText(ReactTextUpdate)");
        try {
            this.f4838h = fc1.f4091c;
            if (getLayoutParams() == null) {
                setLayoutParams(f4837t);
            }
            Spannable spannable = fc1.f4089a;
            int i = this.f4845o;
            if (i > 0) {
                Linkify.addLinks(spannable, i);
                setMovementMethod(LinkMovementMethod.getInstance());
            }
            setText(spannable);
            float f = fc1.f4092d;
            float f2 = fc1.f4093e;
            float f3 = fc1.f4094f;
            float f4 = fc1.f4095g;
            if (f != -1.0f && f2 != -1.0f && f3 != -1.0f && f4 != -1.0f) {
                setPadding((int) Math.floor(f), (int) Math.floor(f2), (int) Math.floor(f3), (int) Math.floor(f4));
            }
            int i2 = fc1.f4096h;
            if (i2 != getGravityHorizontal()) {
                setGravityHorizontal(i2);
            }
            int breakStrategy = getBreakStrategy();
            int i3 = fc1.f4097i;
            if (breakStrategy != i3) {
                setBreakStrategy(i3);
            }
            int justificationMode = getJustificationMode();
            int i4 = fc1.f4098j;
            if (justificationMode != i4) {
                setJustificationMode(i4);
            }
            requestLayout();
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.widget.TextView
    public void setTextIsSelectable(boolean z) {
        this.f4846p = z;
        super.setTextIsSelectable(z);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.f4838h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (H82 h82 : (H82[]) spanned.getSpans(0, spanned.length(), H82.class)) {
                if (((C11947le0) h82).f51688l == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }
}
