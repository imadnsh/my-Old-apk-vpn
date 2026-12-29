package p000;

import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Build;
import android.widget.TextView;
import com.facebook.react.bridge.ReadableMap;

/* renamed from: le0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11947le0 extends H82 {

    /* renamed from: b */
    public final int f51678b;

    /* renamed from: c */
    public final ReadableMap f51679c;

    /* renamed from: d */
    public final AbstractC8541z0 f51680d;

    /* renamed from: e */
    public final Object f51681e;

    /* renamed from: f */
    public final String f51682f;

    /* renamed from: g */
    public TextView f51683g;

    /* renamed from: h */
    public final Uri f51684h;

    /* renamed from: i */
    public final int f51685i;

    /* renamed from: j */
    public final int f51686j;

    /* renamed from: k */
    public final C1631Ye f51687k;

    /* renamed from: l */
    public C14023yJ1 f51688l;

    public C11947le0(Resources resources, int i, int i2, int i3, Uri uri, ReadableMap readableMap, AbstractC8541z0 abstractC8541z0, Object obj, String str) {
        AbstractC10379bz0.m10865q(abstractC8541z0, "draweeControllerBuilder");
        this.f51678b = i3;
        this.f51679c = readableMap;
        this.f51680d = abstractC8541z0;
        this.f51681e = obj;
        this.f51682f = str;
        if (uri == null) {
            uri = Uri.EMPTY;
            AbstractC10379bz0.m10864p(uri, "EMPTY");
        }
        this.f51684h = uri;
        this.f51685i = (int) AbstractC13263th0.m34703X(i2);
        this.f51686j = (int) AbstractC13263th0.m34703X(i);
        this.f51687k = new C1631Ye(new C10014Zf0(new C10159ag0(resources)));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        AbstractC10379bz0.m10865q(charSequence, "text");
        AbstractC10379bz0.m10865q(paint, "paint");
        if (this.f51688l == null) {
            C11395iB1 c11395iB1 = new C11395iB1(C9174Jr0.m3916d(this.f51684h), this.f51679c, EnumC10036Zq0.f19621a);
            C1631Ye c1631Ye = this.f51687k;
            InterfaceC1958bX interfaceC1958bX = (InterfaceC1958bX) c1631Ye.f18711g;
            interfaceC1958bX.getClass();
            Uv2 m34348Z = AbstractC13100sh0.m34348Z(this.f51682f);
            TL1 m9030f = ((C10014Zf0) interfaceC1958bX).m9030f(2);
            m9030f.getClass();
            if (!C90.m1112y(m9030f.f14661d, m34348Z)) {
                m9030f.f14661d = m34348Z;
                m9030f.m6995v();
                m9030f.invalidateSelf();
            }
            AbstractC8541z0 abstractC8541z0 = this.f51680d;
            abstractC8541z0.m36256b();
            abstractC8541z0.f61588f = (InterfaceC1623YW) c1631Ye.f18706b;
            Object obj = this.f51681e;
            if (obj != null) {
                abstractC8541z0.f61583a = obj;
            }
            abstractC8541z0.f61584b = c11395iB1;
            c1631Ye.m8655i(abstractC8541z0.m36255a());
            abstractC8541z0.m36256b();
            InterfaceC1958bX interfaceC1958bX2 = (InterfaceC1958bX) c1631Ye.f18711g;
            C14023yJ1 c14023yJ1 = interfaceC1958bX2 == null ? null : ((C10014Zf0) interfaceC1958bX2).f19474d;
            if (c14023yJ1 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            c14023yJ1.setBounds(0, 0, this.f51685i, this.f51686j);
            int i6 = this.f51678b;
            if (i6 != 0) {
                if (Build.VERSION.SDK_INT >= 29) {
                    c14023yJ1.setColorFilter(new BlendModeColorFilter(i6, BlendMode.SRC_IN));
                } else {
                    c14023yJ1.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                }
            }
            c14023yJ1.setCallback(this.f51683g);
            this.f51688l = c14023yJ1;
        }
        canvas.save();
        C14023yJ1 c14023yJ12 = this.f51688l;
        if (c14023yJ12 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        canvas.translate(f, ((i4 + ((int) paint.descent())) - (((int) (paint.descent() - paint.ascent())) / 2)) - (c14023yJ12.getBounds().height() / 2));
        c14023yJ12.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        AbstractC10379bz0.m10865q(paint, "paint");
        AbstractC10379bz0.m10865q(charSequence, "text");
        if (fontMetricsInt != null) {
            int i3 = -this.f51686j;
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
        }
        return this.f51685i;
    }
}
