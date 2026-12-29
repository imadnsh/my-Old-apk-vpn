package p000;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: xI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8428xI extends MetricAffectingSpan implements InterfaceC11072gC1 {

    /* renamed from: a */
    public final int f60267a;

    /* renamed from: b */
    public final int f60268b;

    /* renamed from: c */
    public final String f60269c;

    /* renamed from: d */
    public final String f60270d;

    /* renamed from: e */
    public final AssetManager f60271e;

    public C8428xI(int i, int i2, String str, String str2, AssetManager assetManager) {
        AbstractC10379bz0.m10865q(assetManager, "assetManager");
        this.f60267a = i;
        this.f60268b = i2;
        this.f60269c = str;
        this.f60270d = str2;
        this.f60271e = assetManager;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC10379bz0.m10865q(textPaint, "ds");
        Typeface m2142M = FB1.m2142M(textPaint.getTypeface(), this.f60267a, this.f60268b, this.f60270d, this.f60271e);
        textPaint.setFontFeatureSettings(this.f60269c);
        textPaint.setTypeface(m2142M);
        textPaint.setSubpixelText(true);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        AbstractC10379bz0.m10865q(textPaint, "paint");
        Typeface m2142M = FB1.m2142M(textPaint.getTypeface(), this.f60267a, this.f60268b, this.f60270d, this.f60271e);
        textPaint.setFontFeatureSettings(this.f60269c);
        textPaint.setTypeface(m2142M);
        textPaint.setSubpixelText(true);
    }
}
