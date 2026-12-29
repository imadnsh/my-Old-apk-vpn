package p000;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.material.textfield.TextInputLayout;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class B02 {

    /* renamed from: a */
    public CharSequence f752a;

    /* renamed from: b */
    public final TextPaint f753b;

    /* renamed from: c */
    public final int f754c;

    /* renamed from: d */
    public int f755d;

    /* renamed from: k */
    public boolean f762k;

    /* renamed from: m */
    public WX0 f764m;

    /* renamed from: e */
    public Layout.Alignment f756e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f */
    public int f757f = Integer.MAX_VALUE;

    /* renamed from: g */
    public float f758g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: h */
    public float f759h = 1.0f;

    /* renamed from: i */
    public int f760i = 1;

    /* renamed from: j */
    public boolean f761j = true;

    /* renamed from: l */
    public TextUtils.TruncateAt f763l = null;

    public B02(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f752a = charSequence;
        this.f753b = textPaint;
        this.f754c = i;
        this.f755d = charSequence.length();
    }

    /* renamed from: a */
    public final StaticLayout m425a() {
        if (this.f752a == null) {
            this.f752a = "";
        }
        int max = Math.max(0, this.f754c);
        CharSequence charSequence = this.f752a;
        int i = this.f757f;
        TextPaint textPaint = this.f753b;
        if (i == 1) {
            charSequence = TextUtils.ellipsize(charSequence, textPaint, max, this.f763l);
        }
        int min = Math.min(charSequence.length(), this.f755d);
        this.f755d = min;
        if (this.f762k && this.f757f == 1) {
            this.f756e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, min, textPaint, max);
        obtain.setAlignment(this.f756e);
        obtain.setIncludePad(this.f761j);
        obtain.setTextDirection(this.f762k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f763l;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f757f);
        float f = this.f758g;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || this.f759h != 1.0f) {
            obtain.setLineSpacing(f, this.f759h);
        }
        if (this.f757f > 1) {
            obtain.setHyphenationFrequency(this.f760i);
        }
        WX0 wx0 = this.f764m;
        if (wx0 != null) {
            obtain.setBreakStrategy(((TextInputLayout) wx0.f17003b).f27239u.getBreakStrategy());
        }
        return obtain.build();
    }
}
