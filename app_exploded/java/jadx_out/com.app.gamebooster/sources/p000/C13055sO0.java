package p000;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: sO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13055sO0 implements LineHeightSpan {

    /* renamed from: a */
    public final float f56956a;

    /* renamed from: b */
    public final int f56957b;

    /* renamed from: c */
    public final boolean f56958c;

    /* renamed from: d */
    public final boolean f56959d;

    /* renamed from: e */
    public final float f56960e;

    /* renamed from: f */
    public final int f56961f;

    /* renamed from: g */
    public int f56962g = Integer.MIN_VALUE;

    /* renamed from: h */
    public int f56963h = Integer.MIN_VALUE;

    /* renamed from: i */
    public int f56964i = Integer.MIN_VALUE;

    /* renamed from: j */
    public int f56965j = Integer.MIN_VALUE;

    /* renamed from: k */
    public int f56966k;

    /* renamed from: l */
    public int f56967l;

    public C13055sO0(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.f56956a = f;
        this.f56957b = i;
        this.f56958c = z;
        this.f56959d = z2;
        this.f56960e = f2;
        this.f56961f = i2;
        if ((UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT > f2 || f2 > 1.0f) && f2 != -1.0f) {
            AbstractC13308tw0.m34769c("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 <= 0) {
            return;
        }
        boolean z = i == 0;
        boolean z2 = i2 == this.f56957b;
        int i7 = this.f56961f;
        boolean z3 = this.f56959d;
        boolean z4 = this.f56958c;
        if (z && z2 && z4 && z3 && i7 != 2) {
            return;
        }
        if (this.f56962g == Integer.MIN_VALUE) {
            int i8 = i5 - i6;
            int ceil = (int) Math.ceil(this.f56956a);
            int i9 = ceil - i8;
            if (i7 != 1 || i9 > 0) {
                float f = this.f56960e;
                if (f == -1.0f) {
                    f = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                int ceil2 = (int) (i9 <= 0 ? Math.ceil(i9 * f) : Math.ceil((1.0f - f) * i9));
                int i10 = fontMetricsInt.descent;
                int i11 = ceil2 + i10;
                this.f56964i = i11;
                int i12 = i11 - ceil;
                this.f56963h = i12;
                if (i7 == 0 || i9 >= 0) {
                    if (z4) {
                        i12 = fontMetricsInt.ascent;
                    }
                    this.f56962g = i12;
                    if (z3) {
                        i11 = i10;
                    }
                    this.f56965j = i11;
                    this.f56966k = fontMetricsInt.ascent - i12;
                    this.f56967l = i11 - i10;
                } else if (i7 == 2) {
                    this.f56962g = z4 ? Math.max(fontMetricsInt.ascent, i12) : Math.min(fontMetricsInt.ascent, i12);
                    this.f56965j = z3 ? Math.min(fontMetricsInt.descent, this.f56964i) : Math.max(fontMetricsInt.descent, this.f56964i);
                    this.f56966k = 0;
                    this.f56967l = 0;
                }
            } else {
                int i13 = fontMetricsInt.ascent;
                this.f56963h = i13;
                int i14 = fontMetricsInt.descent;
                this.f56964i = i14;
                this.f56962g = i13;
                this.f56965j = i14;
                this.f56966k = 0;
                this.f56967l = 0;
            }
        }
        fontMetricsInt.ascent = z ? this.f56962g : this.f56963h;
        fontMetricsInt.descent = z2 ? this.f56965j : this.f56964i;
    }
}
