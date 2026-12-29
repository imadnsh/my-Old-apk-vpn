package p000;

import android.os.Build;
import android.text.BoringLayout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;

/* renamed from: kJ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11738kJ0 {

    /* renamed from: a */
    public final CharSequence f50749a;

    /* renamed from: b */
    public final TextPaint f50750b;

    /* renamed from: c */
    public final int f50751c;

    /* renamed from: d */
    public float f50752d = Float.NaN;

    /* renamed from: e */
    public float f50753e = Float.NaN;

    /* renamed from: f */
    public BoringLayout.Metrics f50754f;

    /* renamed from: g */
    public boolean f50755g;

    /* renamed from: h */
    public CharSequence f50756h;

    public C11738kJ0(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f50749a = charSequence;
        this.f50750b = textPaint;
        this.f50751c = i;
    }

    /* renamed from: a */
    public final BoringLayout.Metrics m31908a() {
        if (!this.f50755g) {
            TextDirectionHeuristic m29739b = AbstractC11064g92.m29739b(this.f50751c);
            int i = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f50749a;
            TextPaint textPaint = this.f50750b;
            this.f50754f = i >= 33 ? BoringLayout.isBoring(charSequence, textPaint, m29739b, true, null) : !m29739b.isRtl(charSequence, 0, charSequence.length()) ? BoringLayout.isBoring(charSequence, textPaint, null) : null;
            this.f50755g = true;
        }
        return this.f50754f;
    }

    /* renamed from: b */
    public final CharSequence m31909b() {
        CharSequence charSequence = this.f50756h;
        if (charSequence != null) {
            AbstractC10379bz0.m10862n(charSequence);
            return charSequence;
        }
        CharSequence charSequence2 = this.f50749a;
        if (charSequence2 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence2;
            if (C10987fk0.m29541O(spanned, CharacterStyle.class)) {
                CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, charSequence2.length(), CharacterStyle.class);
                if (characterStyleArr != null && characterStyleArr.length != 0) {
                    SpannableString spannableString = null;
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            if (spannableString == null) {
                                spannableString = new SpannableString(charSequence2);
                            }
                            spannableString.removeSpan(characterStyle);
                        }
                    }
                    if (spannableString != null) {
                        charSequence2 = spannableString;
                    }
                }
            }
        }
        this.f50756h = charSequence2;
        return charSequence2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (p000.C10987fk0.m29541O(r2, p000.C11583jN0.class) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (r3.getLetterSpacing() == com.unity3d.services.UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) goto L26;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float m31910c() {
        /*
            r6 = this;
            float r0 = r6.f50752d
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb
            float r0 = r6.f50752d
            return r0
        Lb:
            android.text.BoringLayout$Metrics r0 = r6.m31908a()
            if (r0 == 0) goto L14
            int r0 = r0.width
            goto L15
        L14:
            r0 = -1
        L15:
            float r0 = (float) r0
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            android.text.TextPaint r3 = r6.f50750b
            if (r2 >= 0) goto L34
            java.lang.CharSequence r0 = r6.m31909b()
            int r0 = r0.length()
            java.lang.CharSequence r2 = r6.m31909b()
            r4 = 0
            float r0 = android.text.Layout.getDesiredWidth(r2, r4, r0, r3)
            double r4 = (double) r0
            double r4 = java.lang.Math.ceil(r4)
            float r0 = (float) r4
        L34:
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 != 0) goto L39
            goto L5d
        L39:
            java.lang.CharSequence r2 = r6.f50749a
            boolean r4 = r2 instanceof android.text.Spanned
            if (r4 == 0) goto L51
            android.text.Spanned r2 = (android.text.Spanned) r2
            java.lang.Class<kN0> r4 = p000.C11746kN0.class
            boolean r4 = p000.C10987fk0.m29541O(r2, r4)
            if (r4 != 0) goto L5a
            java.lang.Class<jN0> r4 = p000.C11583jN0.class
            boolean r2 = p000.C10987fk0.m29541O(r2, r4)
            if (r2 != 0) goto L5a
        L51:
            float r2 = r3.getLetterSpacing()
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L5a
            goto L5d
        L5a:
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
        L5d:
            r6.f50752d = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11738kJ0.m31910c():float");
    }
}
