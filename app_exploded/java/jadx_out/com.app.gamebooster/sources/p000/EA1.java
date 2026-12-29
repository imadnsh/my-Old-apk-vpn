package p000;

import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.qmdeve.blurview.widget.BlurViewGroup;
import com.sbaiahmed1.reactnativeblur.ReactNativeBlurViewManager;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EA1 extends BlurViewGroup {

    /* renamed from: a */
    public float f3173a;

    /* renamed from: b */
    public int f3174b;

    /* renamed from: c */
    public int f3175c;

    /* renamed from: d */
    public float f3176d;

    /* renamed from: e */
    public float f3177e;

    /* renamed from: f */
    public float f3178f;

    /* renamed from: g */
    public float f3179g;

    /* renamed from: h */
    public float f3180h;

    /* renamed from: i */
    public int f3181i;

    /* renamed from: j */
    public float f3182j;

    /* renamed from: k */
    public String f3183k;

    /* renamed from: l */
    public boolean f3184l;

    /* renamed from: m */
    public RunnableC10740eA1 f3185m;

    public EA1(S92 s92) {
        super(s92, null);
        this.f3173a = 10.0f;
        this.f3175c = 5;
        this.f3177e = -1.0f;
        this.f3178f = -1.0f;
        this.f3179g = -1.0f;
        this.f3180h = -1.0f;
        this.f3182j = 1.0f;
        this.f3183k = "blur";
        setBackgroundColor(this.f3174b);
        setClipChildren(true);
        setClipToOutline(true);
        setBlurRounds(this.f3175c);
        super.setDownsampleFactor(8.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        r2 = null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m1799a(p000.EA1 r11) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.EA1.m1799a(EA1):void");
    }

    /* renamed from: b */
    public final float m1800b(float f) {
        return TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public final void m1801c() {
        try {
            float m1800b = m1800b(this.f3176d);
            float f = this.f3177e;
            float m1800b2 = f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m1800b(f) : m1800b;
            float f2 = this.f3178f;
            float m1800b3 = f2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m1800b(f2) : m1800b;
            float f3 = this.f3179g;
            float m1800b4 = f3 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m1800b(f3) : m1800b;
            float f4 = this.f3180h;
            float m1800b5 = f4 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m1800b(f4) : m1800b;
            super.setCornerRadius(m1800b);
            super.setTopLeftCornerRadius(m1800b2);
            super.setTopRightCornerRadius(m1800b3);
            super.setBottomLeftCornerRadius(m1800b4);
            super.setBottomRightCornerRadius(m1800b5);
            if (m1800b2 == m1800b3 && m1800b3 == m1800b4 && m1800b4 == m1800b5) {
                setOutlineProvider(new CA1(m1800b2, 0));
            } else {
                setOutlineProvider(new DA1(m1800b2, m1800b3, m1800b5, m1800b4, 0));
            }
            setClipToOutline(true);
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to update corner radius: ", e.getMessage(), ReactNativeBlurViewManager.NAME, e);
        }
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    /* renamed from: d */
    public final void m1802d() {
        if (AbstractC10379bz0.m10859k(this.f3183k, "liquidGlass")) {
            try {
                super.setOverlayColor(Color.argb((int) (this.f3182j * 255), Color.red(this.f3181i), Color.green(this.f3181i), Color.blue(this.f3181i)));
            } catch (Exception e) {
                AbstractC8432xM.m35734t("Failed to update glass effect: ", e.getMessage(), ReactNativeBlurViewManager.NAME, e);
            }
        }
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3184l) {
            return;
        }
        RunnableC10740eA1 runnableC10740eA1 = new RunnableC10740eA1(this, 3);
        this.f3185m = runnableC10740eA1;
        post(runnableC10740eA1);
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3184l = false;
        RunnableC10740eA1 runnableC10740eA1 = this.f3185m;
        if (runnableC10740eA1 != null) {
            removeCallbacks(runnableC10740eA1);
        }
        this.f3185m = null;
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    public final void setBlurAmount(float f) {
        float m29585q = (C10987fk0.m29585q(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f) / 100.0f) * 100.0f;
        this.f3173a = m29585q;
        try {
            super.setBlurRadius(m29585q);
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to set blur radius: ", e.getMessage(), ReactNativeBlurViewManager.NAME, e);
        }
    }

    public final void setBlurType(String str) {
        AbstractC10379bz0.m10865q(str, "type");
        EnumC7430ip.f49543b.getClass();
        EnumC7430ip m7574h = V81.m7574h(str);
        this.f3174b = m7574h.f49566a;
        m7574h.name();
        try {
            setBackgroundColor(this.f3174b);
            super.setOverlayColor(this.f3174b);
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to set overlay color: ", e.getMessage(), ReactNativeBlurViewManager.NAME, e);
        }
    }

    public final void setBorderBottomLeftRadius(float f) {
        this.f3179g = f;
        m1801c();
    }

    public final void setBorderBottomRightRadius(float f) {
        this.f3180h = f;
        m1801c();
    }

    public final void setBorderRadius(float f) {
        this.f3176d = f;
        m1801c();
    }

    public final void setBorderTopLeftRadius(float f) {
        this.f3177e = f;
        m1801c();
    }

    public final void setBorderTopRightRadius(float f) {
        this.f3178f = f;
        m1801c();
    }

    public final void setGlassOpacity(float f) {
        this.f3182j = C10987fk0.m29585q(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        m1802d();
    }

    public final void setGlassTintColor(Integer num) {
        this.f3181i = num != null ? num.intValue() : 0;
        m1802d();
    }

    public final void setGlassType(String str) {
        AbstractC10379bz0.m10865q(str, "type");
        m1802d();
    }

    public final void setIsInteractive(boolean z) {
    }

    public final void setRounds(int i) {
        int m29587r = C10987fk0.m29587r(i, 1, 15);
        this.f3175c = m29587r;
        try {
            super.setBlurRounds(m29587r);
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to set blur rounds: ", e.getMessage(), ReactNativeBlurViewManager.NAME, e);
        }
    }

    public final void setType(String str) {
        AbstractC10379bz0.m10865q(str, "type");
        this.f3183k = str;
        if (AbstractC10379bz0.m10859k(str, "liquidGlass")) {
            m1802d();
            return;
        }
        if (AbstractC10379bz0.m10859k(str, "blur")) {
            try {
                setBackgroundColor(this.f3174b);
                super.setOverlayColor(this.f3174b);
            } catch (Exception e) {
                AbstractC8432xM.m35734t("Failed to restore blur overlay: ", e.getMessage(), ReactNativeBlurViewManager.NAME, e);
            }
        }
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup, android.view.ViewGroup
    public final BlurViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new BlurViewGroup.LayoutParams(-1, -1);
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup, android.view.ViewGroup
    public final BlurViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new BlurViewGroup.LayoutParams(getContext(), attributeSet);
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }
}
