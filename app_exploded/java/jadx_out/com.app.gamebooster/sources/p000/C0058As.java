package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.DashPathEffect;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: As */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0058As extends Drawable {

    /* renamed from: A */
    public final Context f570A;

    /* renamed from: a */
    public OX1 f572a;

    /* renamed from: b */
    public OX1 f573b;

    /* renamed from: c */
    public OX1 f574c;

    /* renamed from: d */
    public EnumC0452Gp f575d;

    /* renamed from: e */
    public Path f576e;

    /* renamed from: f */
    public Path f577f;

    /* renamed from: g */
    public Path f578g;

    /* renamed from: h */
    public Path f579h;

    /* renamed from: i */
    public Path f580i;

    /* renamed from: k */
    public Path f582k;

    /* renamed from: l */
    public RectF f583l;

    /* renamed from: m */
    public RectF f584m;

    /* renamed from: n */
    public RectF f585n;

    /* renamed from: o */
    public RectF f586o;

    /* renamed from: p */
    public PointF f587p;

    /* renamed from: q */
    public PointF f588q;

    /* renamed from: r */
    public PointF f589r;

    /* renamed from: s */
    public PointF f590s;

    /* renamed from: j */
    public final Path f581j = new Path();

    /* renamed from: t */
    public boolean f591t = false;

    /* renamed from: u */
    public final Paint f592u = new Paint(1);

    /* renamed from: v */
    public int f593v = 0;

    /* renamed from: w */
    public List f594w = null;

    /* renamed from: x */
    public int f595x = 255;

    /* renamed from: y */
    public final C0316Ep f596y = new C0316Ep();

    /* renamed from: z */
    public C1538XC f597z = new C1538XC(new C0018AG(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), new C0018AG(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), new C0018AG(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), new C0018AG(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));

    /* renamed from: B */
    public final int f571B = -1;

    public C0058As(Context context) {
        this.f570A = context;
    }

    /* renamed from: f */
    public static void m335f(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, PointF pointF) {
        double d9 = (d + d3) / 2.0d;
        double d10 = (d2 + d4) / 2.0d;
        double d11 = d5 - d9;
        double d12 = d6 - d10;
        double abs = Math.abs(d3 - d) / 2.0d;
        double abs2 = Math.abs(d4 - d2) / 2.0d;
        double d13 = ((d8 - d10) - d12) / ((d7 - d9) - d11);
        double d14 = d12 - (d11 * d13);
        double d15 = abs2 * abs2;
        double d16 = abs * abs;
        double m4797d = AbstractC9327Mm1.m4797d(d16, d13, d13, d15);
        double d17 = abs * 2.0d * abs * d14 * d13;
        double d18 = (-(d16 * ((d14 * d14) - d15))) / m4797d;
        double d19 = m4797d * 2.0d;
        double sqrt = ((-d17) / d19) - Math.sqrt(Math.pow(d17 / d19, 2.0d) + d18);
        double d20 = (d13 * sqrt) + d14;
        double d21 = sqrt + d9;
        double d22 = d20 + d10;
        if (Double.isNaN(d21) || Double.isNaN(d22)) {
            return;
        }
        pointF.x = (float) d21;
        pointF.y = (float) d22;
    }

    /* renamed from: g */
    public static float m336g(float f, float f2) {
        return Math.max(f - f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: h */
    public static DashPathEffect m337h(EnumC0452Gp enumC0452Gp, float f) {
        int ordinal = enumC0452Gp.ordinal();
        if (ordinal == 1) {
            float f2 = f * 3.0f;
            return new DashPathEffect(new float[]{f2, f2, f2, f2}, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if (ordinal != 2) {
            return null;
        }
        return new DashPathEffect(new float[]{f, f, f, f}, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: j */
    public static int m338j(int i, int i2) {
        if (i2 == 255) {
            return i;
        }
        if (i2 == 0) {
            return i & 16777215;
        }
        return (i & 16777215) | ((((i >>> 24) * (i2 + (i2 >> 7))) >> 8) << 24);
    }

    /* renamed from: a */
    public final void m339a(Canvas canvas, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (i == 0) {
            return;
        }
        if (this.f580i == null) {
            this.f580i = new Path();
        }
        Paint paint = this.f592u;
        paint.setColor(i);
        this.f580i.reset();
        this.f580i.moveTo(f, f2);
        this.f580i.lineTo(f3, f4);
        this.f580i.lineTo(f5, f6);
        this.f580i.lineTo(f7, f8);
        this.f580i.lineTo(f, f2);
        canvas.drawPath(this.f580i, paint);
    }

    /* renamed from: b */
    public final Shader m340b() {
        List<C8457xl> list = this.f594w;
        Shader shader = null;
        if (list == null) {
            return null;
        }
        for (C8457xl c8457xl : list) {
            Rect bounds = getBounds();
            c8457xl.getClass();
            AbstractC10379bz0.m10865q(bounds, "bounds");
            Shader mo6148s = c8457xl.f60570a.mo6148s(bounds.width(), bounds.height());
            shader = shader == null ? mo6148s : new ComposeShader(mo6148s, shader, PorterDuff.Mode.SRC_OVER);
        }
        return shader;
    }

    /* renamed from: c */
    public final int m341c(int i) {
        OX1 ox1 = this.f573b;
        float m5259a = ox1 != null ? ox1.m5259a(i) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        OX1 ox12 = this.f574c;
        return ((((int) (ox12 != null ? ox12.m5259a(i) : 255.0f)) << 24) & (-16777216)) | (((int) m5259a) & 16777215);
    }

    /* renamed from: d */
    public final float m342d(float f, int i) {
        OX1 ox1 = this.f572a;
        Float f2 = null;
        if (ox1 != null) {
            float f3 = ox1.f10932b[i];
            if (!Float.isNaN(f3)) {
                f2 = Float.valueOf(f3);
            }
        }
        return f2 == null ? f : f2.floatValue();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        DashPathEffect dashPathEffect;
        float f;
        int i;
        float f2;
        float f3;
        int i2;
        PointF pointF;
        PointF pointF2;
        PointF pointF3;
        PointF pointF4;
        float f4;
        float f5;
        int i3;
        EnumC0452Gp enumC0452Gp = this.f575d;
        if (enumC0452Gp != null) {
            OX1 ox1 = this.f572a;
            dashPathEffect = m337h(enumC0452Gp, (ox1 == null || Float.isNaN(ox1.f10932b[8])) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : this.f572a.f10932b[8]);
        } else {
            dashPathEffect = null;
        }
        Paint paint = this.f592u;
        paint.setPathEffect(dashPathEffect);
        boolean m2010c = this.f596y.m2010c();
        Context context = this.f570A;
        if (m2010c) {
            m345k();
            canvas.save();
            int i4 = this.f593v;
            int m7804e = AbstractC1459Vz.m7804e(i4, (Color.alpha(i4) * this.f595x) >> 8);
            if (Color.alpha(m7804e) != 0) {
                paint.setColor(m7804e);
                paint.setStyle(Paint.Style.FILL);
                Path path = this.f577f;
                path.getClass();
                canvas.drawPath(path, paint);
            }
            List list = this.f594w;
            if (list != null && !list.isEmpty()) {
                paint.setShader(m340b());
                paint.setStyle(Paint.Style.FILL);
                Path path2 = this.f577f;
                path2.getClass();
                canvas.drawPath(path2, paint);
                paint.setShader(null);
            }
            RectF m343e = m343e();
            int m341c = m341c(0);
            int m341c2 = m341c(1);
            int m341c3 = m341c(2);
            int m341c4 = m341c(3);
            int m341c5 = m341c(9);
            int m341c6 = m341c(11);
            int m341c7 = m341c(10);
            if (m344i(9)) {
                m341c2 = m341c5;
                m341c4 = m341c2;
            }
            int i5 = m344i(10) ? m341c7 : m341c4;
            int i6 = m344i(11) ? m341c6 : m341c2;
            if (m343e.top > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || m343e.bottom > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || m343e.left > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || m343e.right > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                Path path3 = this.f578g;
                path3.getClass();
                canvas.clipPath(path3, Region.Op.INTERSECT);
                OX1 ox12 = this.f572a;
                float f6 = (ox12 == null || Float.isNaN(ox12.f10932b[8])) ? 0.0f : this.f572a.f10932b[8];
                int m341c8 = m341c(8);
                if (m343e.top != f6 || m343e.bottom != f6 || m343e.left != f6 || m343e.right != f6 || m341c != m341c8 || i6 != m341c8 || m341c3 != m341c8 || i5 != m341c8) {
                    paint.setStyle(Paint.Style.FILL);
                    Path path4 = this.f576e;
                    path4.getClass();
                    canvas.clipPath(path4, Region.Op.DIFFERENCE);
                    boolean z = getLayoutDirection() == 1;
                    int m341c9 = m341c(4);
                    int m341c10 = m341c(5);
                    AbstractC10379bz0.m10865q(context, "context");
                    if (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
                        if (m344i(4)) {
                            m341c = m341c9;
                        }
                        if (m344i(5)) {
                            m341c3 = m341c10;
                        }
                        int i7 = z ? m341c3 : m341c;
                        if (z) {
                            m341c3 = m341c;
                        }
                        m341c = i7;
                    } else {
                        int i8 = z ? m341c10 : m341c9;
                        if (!z) {
                            m341c9 = m341c10;
                        }
                        boolean m344i = m344i(4);
                        boolean m344i2 = m344i(5);
                        boolean z2 = z ? m344i2 : m344i;
                        if (!z) {
                            m344i = m344i2;
                        }
                        if (z2) {
                            m341c = i8;
                        }
                        if (m344i) {
                            m341c3 = m341c9;
                        }
                    }
                    RectF rectF = this.f584m;
                    rectF.getClass();
                    int i9 = i5;
                    float f7 = rectF.left;
                    float f8 = rectF.right;
                    float f9 = rectF.top;
                    float f10 = rectF.bottom;
                    PointF pointF5 = this.f587p;
                    pointF5.getClass();
                    PointF pointF6 = this.f588q;
                    pointF6.getClass();
                    PointF pointF7 = this.f590s;
                    pointF7.getClass();
                    PointF pointF8 = this.f589r;
                    pointF8.getClass();
                    if (m343e.left > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        f = f10;
                        pointF2 = pointF6;
                        i = i6;
                        pointF = pointF5;
                        f3 = f9;
                        pointF3 = pointF7;
                        f2 = f8;
                        i2 = m341c3;
                        pointF4 = pointF8;
                        m339a(canvas, m341c, f7, f9 - 0.8f, pointF5.x, pointF5.y - 0.8f, pointF7.x, pointF7.y + 0.8f, f7, f10 + 0.8f);
                    } else {
                        f = f10;
                        i = i6;
                        f2 = f8;
                        f3 = f9;
                        i2 = m341c3;
                        pointF = pointF5;
                        pointF2 = pointF6;
                        pointF3 = pointF7;
                        pointF4 = pointF8;
                    }
                    if (m343e.top > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        f4 = f3;
                        m339a(canvas, i, f7 - 0.8f, f4, pointF.x - 0.8f, pointF.y, pointF2.x + 0.8f, pointF2.y, f2 + 0.8f, f3);
                    } else {
                        f4 = f3;
                    }
                    if (m343e.right > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        f5 = f2;
                        m339a(canvas, i2, f5, f4 - 0.8f, pointF2.x, pointF2.y - 0.8f, pointF4.x, pointF4.y + 0.8f, f2, f + 0.8f);
                    } else {
                        f5 = f2;
                    }
                    if (m343e.bottom > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        m339a(canvas, i9, f7 - 0.8f, f, pointF3.x - 0.8f, pointF3.y, pointF4.x + 0.8f, pointF4.y, f5 + 0.8f, f);
                    }
                } else if (f6 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    paint.setColor(m338j(m341c8, this.f595x));
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(f6);
                    Path path5 = this.f582k;
                    path5.getClass();
                    canvas.drawPath(path5, paint);
                }
            }
            canvas.restore();
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        int m338j = m338j(this.f593v, this.f595x);
        if (Color.alpha(m338j) != 0) {
            paint.setColor(m338j);
            canvas.drawRect(getBounds(), paint);
        }
        List list2 = this.f594w;
        if (list2 != null && !list2.isEmpty()) {
            paint.setShader(m340b());
            canvas.drawRect(getBounds(), paint);
            paint.setShader(null);
        }
        RectF m343e2 = m343e();
        int round = Math.round(m343e2.left);
        int round2 = Math.round(m343e2.top);
        int round3 = Math.round(m343e2.right);
        int round4 = Math.round(m343e2.bottom);
        if (round > 0 || round3 > 0 || round2 > 0 || round4 > 0) {
            Rect bounds = getBounds();
            int m341c11 = m341c(0);
            int m341c12 = m341c(1);
            int m341c13 = m341c(2);
            int m341c14 = m341c(3);
            int m341c15 = m341c(9);
            int m341c16 = m341c(11);
            int m341c17 = m341c(10);
            if (m344i(9)) {
                m341c14 = m341c15;
                m341c12 = m341c14;
            }
            if (!m344i(10)) {
                m341c17 = m341c14;
            }
            if (!m344i(11)) {
                m341c16 = m341c12;
            }
            boolean z3 = getLayoutDirection() == 1;
            int m341c18 = m341c(4);
            int m341c19 = m341c(5);
            AbstractC10379bz0.m10865q(context, "context");
            if (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
                if (m344i(4)) {
                    m341c11 = m341c18;
                }
                if (m344i(5)) {
                    m341c13 = m341c19;
                }
                i3 = z3 ? m341c13 : m341c11;
                if (z3) {
                    m341c13 = m341c11;
                }
            } else {
                int i10 = z3 ? m341c19 : m341c18;
                if (!z3) {
                    m341c18 = m341c19;
                }
                boolean m344i3 = m344i(4);
                boolean m344i4 = m344i(5);
                boolean z4 = z3 ? m344i4 : m344i3;
                if (!z3) {
                    m344i3 = m344i4;
                }
                if (z4) {
                    m341c11 = i10;
                }
                if (m344i3) {
                    m341c13 = m341c18;
                }
                i3 = m341c11;
            }
            int i11 = bounds.left;
            int i12 = bounds.top;
            int i13 = (round4 > 0 ? m341c17 : -1) & (round > 0 ? i3 : -1) & (round2 > 0 ? m341c16 : -1) & (round3 > 0 ? m341c13 : -1);
            if (i13 != ((round > 0 ? i3 : 0) | (round2 > 0 ? m341c16 : 0) | (round3 > 0 ? m341c13 : 0) | (round4 > 0 ? m341c17 : 0))) {
                i13 = 0;
            }
            if (i13 == 0) {
                paint.setAntiAlias(false);
                int width = bounds.width();
                int height = bounds.height();
                if (round > 0) {
                    float f11 = i11;
                    float f12 = i11 + round;
                    m339a(canvas, i3, f11, i12, f12, i12 + round2, f12, r7 - round4, f11, i12 + height);
                }
                if (round2 > 0) {
                    float f13 = i12;
                    float f14 = i12 + round2;
                    m339a(canvas, m341c16, i11, f13, i11 + round, f14, r0 - round3, f14, i11 + width, f13);
                }
                if (round3 > 0) {
                    int i14 = i11 + width;
                    float f15 = i14;
                    float f16 = i14 - round3;
                    m339a(canvas, m341c13, f15, i12, f15, i12 + height, f16, r1 - round4, f16, i12 + round2);
                }
                if (round4 > 0) {
                    int i15 = i12 + height;
                    float f17 = i15;
                    float f18 = i15 - round4;
                    m339a(canvas, m341c17, i11, f17, i11 + width, f17, r0 - round3, f18, i11 + round, f18);
                }
                paint.setAntiAlias(true);
                return;
            }
            if (Color.alpha(i13) != 0) {
                int i16 = bounds.right;
                int i17 = bounds.bottom;
                paint.setColor(i13);
                paint.setStyle(Paint.Style.STROKE);
                Path path6 = this.f581j;
                if (round > 0) {
                    path6.reset();
                    int round5 = Math.round(m343e2.left);
                    m346l(round5);
                    paint.setStrokeWidth(round5);
                    float f19 = (round5 / 2) + i11;
                    path6.moveTo(f19, i12);
                    path6.lineTo(f19, i17);
                    canvas.drawPath(path6, paint);
                }
                if (round2 > 0) {
                    path6.reset();
                    int round6 = Math.round(m343e2.top);
                    m346l(round6);
                    paint.setStrokeWidth(round6);
                    float f20 = (round6 / 2) + i12;
                    path6.moveTo(i11, f20);
                    path6.lineTo(i16, f20);
                    canvas.drawPath(path6, paint);
                }
                if (round3 > 0) {
                    path6.reset();
                    int round7 = Math.round(m343e2.right);
                    m346l(round7);
                    paint.setStrokeWidth(round7);
                    float f21 = i16 - (round7 / 2);
                    path6.moveTo(f21, i12);
                    path6.lineTo(f21, i17);
                    canvas.drawPath(path6, paint);
                }
                if (round4 > 0) {
                    path6.reset();
                    int round8 = Math.round(m343e2.bottom);
                    m346l(round8);
                    paint.setStrokeWidth(round8);
                    float f22 = i17 - (round8 / 2);
                    path6.moveTo(i11, f22);
                    path6.lineTo(i16, f22);
                    canvas.drawPath(path6, paint);
                }
            }
        }
    }

    /* renamed from: e */
    public final RectF m343e() {
        float m342d = m342d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8);
        float m342d2 = m342d(m342d, 1);
        float m342d3 = m342d(m342d, 3);
        float m342d4 = m342d(m342d, 0);
        float m342d5 = m342d(m342d, 2);
        if (this.f572a != null) {
            boolean z = getLayoutDirection() == 1;
            float[] fArr = this.f572a.f10932b;
            float f = fArr[4];
            float f2 = fArr[5];
            Context context = this.f570A;
            AbstractC10379bz0.m10865q(context, "context");
            if (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
                if (!Float.isNaN(f)) {
                    m342d4 = f;
                }
                if (!Float.isNaN(f2)) {
                    m342d5 = f2;
                }
                float f3 = z ? m342d5 : m342d4;
                if (z) {
                    m342d5 = m342d4;
                }
                m342d4 = f3;
            } else {
                float f4 = z ? f2 : f;
                if (!z) {
                    f = f2;
                }
                if (!Float.isNaN(f4)) {
                    m342d4 = f4;
                }
                if (!Float.isNaN(f)) {
                    m342d5 = f;
                }
            }
        }
        return new RectF(m342d4, m342d2, m342d5, m342d3);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f595x;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getLayoutDirection() {
        int i = this.f571B;
        return i == -1 ? super.getLayoutDirection() : i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = (Color.alpha(this.f593v) * this.f595x) >> 8;
        if (alpha != 0) {
            return alpha != 255 ? -3 : -1;
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        if (!this.f596y.m2010c()) {
            outline.setRect(getBounds());
            return;
        }
        m345k();
        Path path = this.f579h;
        path.getClass();
        outline.setConvexPath(path);
    }

    /* renamed from: i */
    public final boolean m344i(int i) {
        OX1 ox1 = this.f573b;
        float m5259a = ox1 != null ? ox1.m5259a(i) : Float.NaN;
        OX1 ox12 = this.f574c;
        return (Float.isNaN(m5259a) || Float.isNaN(ox12 != null ? ox12.m5259a(i) : Float.NaN)) ? false : true;
    }

    /* renamed from: k */
    public final void m345k() {
        if (this.f591t) {
            this.f591t = false;
            if (this.f576e == null) {
                this.f576e = new Path();
            }
            if (this.f577f == null) {
                this.f577f = new Path();
            }
            if (this.f578g == null) {
                this.f578g = new Path();
            }
            if (this.f579h == null) {
                this.f579h = new Path();
            }
            if (this.f582k == null) {
                this.f582k = new Path();
            }
            if (this.f583l == null) {
                this.f583l = new RectF();
            }
            if (this.f584m == null) {
                this.f584m = new RectF();
            }
            if (this.f585n == null) {
                this.f585n = new RectF();
            }
            if (this.f586o == null) {
                this.f586o = new RectF();
            }
            this.f576e.reset();
            this.f577f.reset();
            this.f578g.reset();
            this.f579h.reset();
            this.f582k.reset();
            this.f583l.set(getBounds());
            this.f584m.set(getBounds());
            this.f585n.set(getBounds());
            this.f586o.set(getBounds());
            RectF m343e = m343e();
            int m341c = m341c(0);
            int m341c2 = m341c(1);
            int m341c3 = m341c(2);
            int m341c4 = m341c(3);
            int m341c5 = m341c(8);
            int m341c6 = m341c(9);
            int m341c7 = m341c(11);
            int m341c8 = m341c(10);
            if (m344i(9)) {
                m341c2 = m341c6;
                m341c4 = m341c2;
            }
            if (!m344i(10)) {
                m341c8 = m341c4;
            }
            if (!m344i(11)) {
                m341c7 = m341c2;
            }
            if (Color.alpha(m341c) != 0 || Color.alpha(m341c7) != 0 || Color.alpha(m341c3) != 0 || Color.alpha(m341c8) != 0 || Color.alpha(m341c5) != 0) {
                RectF rectF = this.f583l;
                rectF.top += m343e.top;
                rectF.bottom -= m343e.bottom;
                rectF.left += m343e.left;
                rectF.right -= m343e.right;
            }
            RectF rectF2 = this.f586o;
            rectF2.top = (m343e.top * 0.5f) + rectF2.top;
            rectF2.bottom -= m343e.bottom * 0.5f;
            rectF2.left = (m343e.left * 0.5f) + rectF2.left;
            rectF2.right -= m343e.right * 0.5f;
            C1538XC m2011d = this.f596y.m2011d(getLayoutDirection(), this.f570A, AbstractC13263th0.m34702W(this.f584m.width()), AbstractC13263th0.m34702W(this.f584m.height()));
            this.f597z = m2011d;
            C0018AG m134a = m2011d.f17524a.m134a();
            float f = m134a.f129b;
            float f2 = m134a.f128a;
            C0018AG m134a2 = this.f597z.f17525b.m134a();
            float f3 = m134a2.f129b;
            float f4 = m134a2.f128a;
            C0018AG m134a3 = this.f597z.f17526c.m134a();
            float f5 = m134a3.f129b;
            float f6 = m134a3.f128a;
            C0018AG m134a4 = this.f597z.f17527d.m134a();
            float f7 = m134a4.f129b;
            float f8 = m134a4.f128a;
            float m336g = m336g(f2, m343e.left);
            float m336g2 = m336g(f, m343e.top);
            float m336g3 = m336g(f4, m343e.right);
            float m336g4 = m336g(f3, m343e.top);
            float m336g5 = m336g(f8, m343e.right);
            float m336g6 = m336g(f7, m343e.bottom);
            float m336g7 = m336g(f6, m343e.left);
            float m336g8 = m336g(f5, m343e.bottom);
            Path.Direction direction = Path.Direction.CW;
            this.f576e.addRoundRect(this.f583l, new float[]{m336g, m336g2, m336g3, m336g4, m336g5, m336g6, m336g7, m336g8}, direction);
            this.f577f.addRoundRect(m343e.left > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? this.f583l.left - 0.8f : this.f583l.left, m343e.top > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? this.f583l.top - 0.8f : this.f583l.top, m343e.right > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? this.f583l.right + 0.8f : this.f583l.right, m343e.bottom > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? this.f583l.bottom + 0.8f : this.f583l.bottom, new float[]{m336g, m336g2, m336g3, m336g4, m336g5, m336g6, m336g7, m336g8}, direction);
            this.f578g.addRoundRect(this.f584m, new float[]{m134a.f128a, m134a.f129b, m134a2.f128a, m134a2.f129b, m134a4.f128a, m134a4.f129b, m134a3.f128a, m134a3.f129b}, direction);
            OX1 ox1 = this.f572a;
            float m5259a = ox1 != null ? ox1.m5259a(8) / 2.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f579h.addRoundRect(this.f585n, new float[]{f2 + m5259a, f + m5259a, f4 + m5259a, f3 + m5259a, f8 + m5259a, f7 + m5259a, f6 + m5259a, m5259a + f5}, direction);
            Path path = this.f582k;
            RectF rectF3 = this.f586o;
            float f9 = m343e.left * 0.5f;
            float f10 = m343e.top * 0.5f;
            float f11 = m343e.right * 0.5f;
            float f12 = m343e.bottom * 0.5f;
            path.addRoundRect(rectF3, new float[]{f2 - f9, f - f10, f4 - f11, f3 - f10, f8 - f11, f7 - f12, f6 - f9, f5 - f12}, direction);
            if (this.f587p == null) {
                this.f587p = new PointF();
            }
            PointF pointF = this.f587p;
            RectF rectF4 = this.f583l;
            float f13 = rectF4.left;
            pointF.x = f13;
            float f14 = rectF4.top;
            pointF.y = f14;
            double d = f13;
            double d2 = f14;
            double d3 = (m336g2 * 2.0f) + f14;
            RectF rectF5 = this.f584m;
            m335f(d, d2, (m336g * 2.0f) + f13, d3, rectF5.left, rectF5.top, d, d2, pointF);
            if (this.f590s == null) {
                this.f590s = new PointF();
            }
            PointF pointF2 = this.f590s;
            RectF rectF6 = this.f583l;
            float f15 = rectF6.left;
            pointF2.x = f15;
            float f16 = rectF6.bottom;
            pointF2.y = f16;
            double d4 = f15;
            double d5 = f16;
            RectF rectF7 = this.f584m;
            m335f(d4, f16 - (m336g8 * 2.0f), (m336g7 * 2.0f) + f15, d5, rectF7.left, rectF7.bottom, d4, d5, pointF2);
            if (this.f588q == null) {
                this.f588q = new PointF();
            }
            PointF pointF3 = this.f588q;
            RectF rectF8 = this.f583l;
            float f17 = rectF8.right;
            pointF3.x = f17;
            float f18 = rectF8.top;
            pointF3.y = f18;
            double d6 = f18;
            double d7 = f17;
            RectF rectF9 = this.f584m;
            m335f(f17 - (m336g3 * 2.0f), d6, d7, (m336g4 * 2.0f) + f18, rectF9.right, rectF9.top, d7, d6, pointF3);
            if (this.f589r == null) {
                this.f589r = new PointF();
            }
            PointF pointF4 = this.f589r;
            RectF rectF10 = this.f583l;
            float f19 = rectF10.right;
            pointF4.x = f19;
            float f20 = rectF10.bottom;
            pointF4.y = f20;
            double d8 = f20 - (m336g6 * 2.0f);
            double d9 = f19;
            double d10 = f20;
            RectF rectF11 = this.f584m;
            m335f(f19 - (m336g5 * 2.0f), d8, d9, d10, rectF11.right, rectF11.bottom, d9, d10, pointF4);
        }
    }

    /* renamed from: l */
    public final void m346l(int i) {
        EnumC0452Gp enumC0452Gp = this.f575d;
        this.f592u.setPathEffect(enumC0452Gp != null ? m337h(enumC0452Gp, i) : null);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f591t = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i != this.f595x) {
            this.f595x = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
