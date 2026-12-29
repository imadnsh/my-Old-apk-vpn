package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: xp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8461xp extends Drawable {

    /* renamed from: z */
    public static final /* synthetic */ InterfaceC12711qF0[] f60618z = {IF1.f6249a.mo3772f(new L31(C8461xp.class, "borderStyle", "getBorderStyle()Lcom/facebook/react/uimanager/style/BorderStyle;", 0))};

    /* renamed from: a */
    public final Context f60619a;

    /* renamed from: b */
    public final OX1 f60620b;

    /* renamed from: c */
    public C0316Ep f60621c;

    /* renamed from: d */
    public C13132sr2 f60622d;

    /* renamed from: e */
    public final C8392wp f60623e;

    /* renamed from: f */
    public Integer[] f60624f;

    /* renamed from: g */
    public C0129Bz f60625g;

    /* renamed from: h */
    public C1538XC f60626h;

    /* renamed from: i */
    public int f60627i;

    /* renamed from: j */
    public final float f60628j;

    /* renamed from: k */
    public Path f60629k;

    /* renamed from: l */
    public final Paint f60630l;

    /* renamed from: m */
    public boolean f60631m;

    /* renamed from: n */
    public Path f60632n;

    /* renamed from: o */
    public Path f60633o;

    /* renamed from: p */
    public Path f60634p;

    /* renamed from: q */
    public Path f60635q;

    /* renamed from: r */
    public Path f60636r;

    /* renamed from: s */
    public PointF f60637s;

    /* renamed from: t */
    public PointF f60638t;

    /* renamed from: u */
    public PointF f60639u;

    /* renamed from: v */
    public PointF f60640v;

    /* renamed from: w */
    public RectF f60641w;

    /* renamed from: x */
    public RectF f60642x;

    /* renamed from: y */
    public RectF f60643y;

    public C8461xp(Context context, OX1 ox1, C0316Ep c0316Ep, C13132sr2 c13132sr2) {
        W81 w81 = EnumC0452Gp.f5279a;
        this.f60619a = context;
        this.f60620b = ox1;
        this.f60621c = c0316Ep;
        this.f60622d = c13132sr2;
        this.f60623e = new C8392wp(this);
        this.f60625g = new C0129Bz(-16777216, -16777216, -16777216, -16777216);
        this.f60627i = 255;
        this.f60628j = 0.8f;
        this.f60630l = new Paint(1);
        this.f60631m = true;
    }

    /* renamed from: d */
    public static void m35862d(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, PointF pointF) {
        double d9 = 2;
        double d10 = (d + d3) / d9;
        double d11 = (d2 + d4) / d9;
        double d12 = d5 - d10;
        double d13 = d6 - d11;
        double abs = Math.abs(d3 - d) / d9;
        double abs2 = Math.abs(d4 - d2) / d9;
        double d14 = ((d8 - d11) - d13) / ((d7 - d10) - d12);
        double d15 = d13 - (d12 * d14);
        double d16 = abs2 * abs2;
        double d17 = abs * abs;
        double m4797d = AbstractC9327Mm1.m4797d(d17, d14, d14, d16);
        double d18 = d9 * abs * abs * d15 * d14;
        double d19 = d9 * m4797d;
        double sqrt = ((-d18) / d19) - Math.sqrt(Math.pow(d18 / d19, 2.0d) + ((-(d17 * ((d15 * d15) - d16))) / m4797d));
        double d20 = (d14 * sqrt) + d15;
        double d21 = sqrt + d10;
        double d22 = d20 + d11;
        if (Double.isNaN(d21) || Double.isNaN(d22)) {
            return;
        }
        pointF.x = (float) d21;
        pointF.y = (float) d22;
    }

    /* renamed from: e */
    public static float m35863e(float f, float f2) {
        float f3 = f - f2;
        return f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : f3;
    }

    /* renamed from: f */
    public static DashPathEffect m35864f(EnumC0452Gp enumC0452Gp, float f) {
        int ordinal = enumC0452Gp.ordinal();
        if (ordinal == 0) {
            return null;
        }
        if (ordinal == 1) {
            float f2 = f * 3;
            return new DashPathEffect(new float[]{f2, f2, f2, f2}, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if (ordinal == 2) {
            return new DashPathEffect(new float[]{f, f, f, f}, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: g */
    public static int m35865g(int i, int i2) {
        if (i2 == 255) {
            return i;
        }
        if (i2 == 0) {
            return i & 16777215;
        }
        return (i & 16777215) | ((((i >>> 24) * ((i2 + (i2 >> 7)) >> 7)) >> 8) << 24);
    }

    /* renamed from: a */
    public final RectF m35866a() {
        C13132sr2 c13132sr2 = this.f60622d;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (c13132sr2 == null) {
            return new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        RectF m34445V = c13132sr2.m34445V(getLayoutDirection(), this.f60619a);
        float m34703X = Float.isNaN(m34445V.left) ? 0.0f : AbstractC13263th0.m34703X(m34445V.left);
        float m34703X2 = Float.isNaN(m34445V.top) ? 0.0f : AbstractC13263th0.m34703X(m34445V.top);
        float m34703X3 = Float.isNaN(m34445V.right) ? 0.0f : AbstractC13263th0.m34703X(m34445V.right);
        if (!Float.isNaN(m34445V.bottom)) {
            f = AbstractC13263th0.m34703X(m34445V.bottom);
        }
        return new RectF(m34703X, m34703X2, m34703X3, f);
    }

    /* renamed from: b */
    public final void m35867b(Canvas canvas, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (i == 0) {
            return;
        }
        if (this.f60629k == null) {
            this.f60629k = new Path();
        }
        int m35865g = m35865g(i, this.f60627i);
        Paint paint = this.f60630l;
        paint.setColor(m35865g);
        Path path = this.f60629k;
        if (path != null) {
            path.reset();
        }
        Path path2 = this.f60629k;
        if (path2 != null) {
            path2.moveTo(f, f2);
        }
        Path path3 = this.f60629k;
        if (path3 != null) {
            path3.lineTo(f3, f4);
        }
        Path path4 = this.f60629k;
        if (path4 != null) {
            path4.lineTo(f5, f6);
        }
        Path path5 = this.f60629k;
        if (path5 != null) {
            path5.lineTo(f7, f8);
        }
        Path path6 = this.f60629k;
        if (path6 != null) {
            path6.lineTo(f, f2);
        }
        Path path7 = this.f60629k;
        if (path7 != null) {
            canvas.drawPath(path7, paint);
        }
    }

    /* renamed from: c */
    public final EnumC0452Gp m35868c() {
        return (EnumC0452Gp) this.f60623e.getValue(this, f60618z[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:317:0x0855, code lost:
    
        if (r6 == (r7 | r16)) goto L497;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r56) {
        /*
            Method dump skipped, instructions count: 2544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8461xp.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (AbstractC0492HP.m3103G(Color.alpha(m35865g(this.f60625g.f1459a, this.f60627i)), Color.alpha(m35865g(this.f60625g.f1460b, this.f60627i)), Color.alpha(m35865g(this.f60625g.f1461c, this.f60627i)), Color.alpha(m35865g(this.f60625g.f1462d, this.f60627i))) == 0) {
            return -2;
        }
        int alpha = Color.alpha(m35865g(this.f60625g.f1459a, this.f60627i));
        int[] iArr = {Color.alpha(m35865g(this.f60625g.f1460b, this.f60627i)), Color.alpha(m35865g(this.f60625g.f1461c, this.f60627i)), Color.alpha(m35865g(this.f60625g.f1462d, this.f60627i))};
        for (int i = 0; i < 3; i++) {
            alpha = Math.min(alpha, iArr[i]);
        }
        return alpha == 255 ? -1 : -3;
    }

    /* renamed from: h */
    public final void m35869h(int i) {
        EnumC0452Gp m35868c = m35868c();
        if (m35868c != null) {
            this.f60630l.setPathEffect(m35868c() != null ? m35864f(m35868c, i) : null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f60631m = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        AbstractC10379bz0.m10865q(rect, "bounds");
        super.onBoundsChange(rect);
        this.f60631m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f60627i = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
