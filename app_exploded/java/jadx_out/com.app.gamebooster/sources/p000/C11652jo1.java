package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.unity3d.services.UnityAdsConstants;
import kotlin.KotlinNothingValueException;

/* renamed from: jo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11652jo1 extends ReplacementSpan {

    /* renamed from: a */
    public final float f50369a;

    /* renamed from: b */
    public final int f50370b;

    /* renamed from: c */
    public final float f50371c;

    /* renamed from: d */
    public final int f50372d;

    /* renamed from: e */
    public final float f50373e;

    /* renamed from: f */
    public final float f50374f;

    /* renamed from: g */
    public final int f50375g;

    /* renamed from: h */
    public Paint.FontMetricsInt f50376h;

    /* renamed from: i */
    public int f50377i;

    /* renamed from: j */
    public int f50378j;

    /* renamed from: k */
    public boolean f50379k;

    public C11652jo1(float f, int i, float f2, int i2, InterfaceC2015cR interfaceC2015cR, int i3) {
        float f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float mo1650I = i == 0 ? interfaceC2015cR.mo1650I(AbstractC14007yB2.m36013Q(f, 4294967296L)) : 0.0f;
        f3 = i2 == 0 ? interfaceC2015cR.mo1650I(AbstractC14007yB2.m36013Q(f2, 4294967296L)) : f3;
        this.f50369a = f;
        this.f50370b = i;
        this.f50371c = f2;
        this.f50372d = i2;
        this.f50373e = mo1650I;
        this.f50374f = f3;
        this.f50375g = i3;
    }

    /* renamed from: a */
    public final Paint.FontMetricsInt m31778a() {
        Paint.FontMetricsInt fontMetricsInt = this.f50376h;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        AbstractC10379bz0.m10851d0("fontMetrics");
        throw null;
    }

    /* renamed from: b */
    public final int m31779b() {
        if (!this.f50379k) {
            AbstractC13308tw0.m34769c("PlaceholderSpan is not laid out yet.");
        }
        return this.f50378j;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float f;
        float f2;
        this.f50379k = true;
        float textSize = paint.getTextSize();
        this.f50376h = paint.getFontMetricsInt();
        if (m31778a().descent <= m31778a().ascent) {
            AbstractC13308tw0.m34767a("Invalid fontMetrics: line height can not be negative.");
        }
        int i3 = this.f50370b;
        if (i3 == 0) {
            f = this.f50373e;
        } else {
            if (i3 != 1) {
                AbstractC13308tw0.m34768b("Unsupported unit.");
                throw new KotlinNothingValueException();
            }
            f = this.f50369a * textSize;
        }
        this.f50377i = (int) Math.ceil(f);
        int i4 = this.f50372d;
        if (i4 == 0) {
            f2 = this.f50374f;
        } else {
            if (i4 != 1) {
                AbstractC13308tw0.m34768b("Unsupported unit.");
                throw new KotlinNothingValueException();
            }
            f2 = this.f50371c * textSize;
        }
        this.f50378j = (int) Math.ceil(f2);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = m31778a().ascent;
            fontMetricsInt.descent = m31778a().descent;
            fontMetricsInt.leading = m31778a().leading;
            switch (this.f50375g) {
                case 0:
                    if (fontMetricsInt.ascent > (-m31779b())) {
                        fontMetricsInt.ascent = -m31779b();
                        break;
                    }
                    break;
                case 1:
                case 4:
                    if (m31779b() + fontMetricsInt.ascent > fontMetricsInt.descent) {
                        fontMetricsInt.descent = m31779b() + fontMetricsInt.ascent;
                        break;
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - m31779b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - m31779b();
                        break;
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < m31779b()) {
                        int m31779b = fontMetricsInt.ascent - ((m31779b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = m31779b;
                        fontMetricsInt.descent = m31779b() + m31779b;
                        break;
                    }
                    break;
                default:
                    AbstractC13308tw0.m34767a("Unknown verticalAlign.");
                    break;
            }
            fontMetricsInt.top = Math.min(m31778a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(m31778a().bottom, fontMetricsInt.descent);
        }
        if (!this.f50379k) {
            AbstractC13308tw0.m34769c("PlaceholderSpan is not laid out yet.");
        }
        return this.f50377i;
    }
}
