package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U62 {

    /* renamed from: a */
    public boolean f15201a = true;

    /* renamed from: b */
    public float f15202b = Float.NaN;

    /* renamed from: c */
    public float f15203c = Float.NaN;

    /* renamed from: d */
    public float f15204d = Float.NaN;

    /* renamed from: e */
    public float f15205e = Float.NaN;

    /* renamed from: f */
    public J92 f15206f = J92.f6867f;

    /* renamed from: g */
    public float f15207g = Float.NaN;

    /* renamed from: a */
    public final int m7268a() {
        float f = !Float.isNaN(this.f15202b) ? this.f15202b : 14.0f;
        return (int) (this.f15201a ? Math.ceil(AbstractC13263th0.m34704Y(f, m7271d())) : Math.ceil(AbstractC13263th0.m34703X(f)));
    }

    /* renamed from: b */
    public final float m7269b() {
        if (Float.isNaN(this.f15204d)) {
            return Float.NaN;
        }
        return (this.f15201a ? AbstractC13263th0.m34704Y(this.f15204d, m7271d()) : AbstractC13263th0.m34703X(this.f15204d)) / m7268a();
    }

    /* renamed from: c */
    public final float m7270c() {
        if (Float.isNaN(this.f15203c)) {
            return Float.NaN;
        }
        float m34704Y = this.f15201a ? AbstractC13263th0.m34704Y(this.f15203c, m7271d()) : AbstractC13263th0.m34703X(this.f15203c);
        if (!Float.isNaN(this.f15205e)) {
            float f = this.f15205e;
            if (f > m34704Y) {
                return f;
            }
        }
        return m34704Y;
    }

    /* renamed from: d */
    public final float m7271d() {
        return !Float.isNaN(this.f15207g) ? this.f15207g : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: e */
    public final void m7272e(float f) {
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f >= 1.0f || Float.isNaN(f)) {
            this.f15207g = f;
        } else {
            AbstractC13498v50.m35073s("ReactNative", "maxFontSizeMultiplier must be NaN, 0, or >= 1");
            this.f15207g = Float.NaN;
        }
    }

    public final String toString() {
        return AbstractC13977y12.m35973e0("\n    TextAttributes {\n      getAllowFontScaling(): " + this.f15201a + "\n      getFontSize(): " + this.f15202b + "\n      getEffectiveFontSize(): " + m7268a() + "\n      getHeightOfTallestInlineViewOrImage(): " + this.f15205e + "\n      getLetterSpacing(): " + this.f15204d + "\n      getEffectiveLetterSpacing(): " + m7269b() + "\n      getLineHeight(): " + this.f15203c + "\n      getEffectiveLineHeight(): " + m7270c() + "\n      getTextTransform(): " + this.f15206f + "\n      getMaxFontSizeMultiplier(): " + this.f15207g + "\n      getEffectiveMaxFontSizeMultiplier(): " + m7271d() + "\n    }\n  ");
    }
}
