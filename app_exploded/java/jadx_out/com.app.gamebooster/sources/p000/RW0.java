package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.BitSet;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class RW0 extends Drawable implements InterfaceC10781eT1 {

    /* renamed from: F */
    public static final Paint f13164F;

    /* renamed from: G */
    public static final QW0[] f13165G;

    /* renamed from: A */
    public KY1 f13166A;

    /* renamed from: B */
    public final JY1[] f13167B;

    /* renamed from: C */
    public float[] f13168C;

    /* renamed from: D */
    public float[] f13169D;

    /* renamed from: E */
    public C7647m f13170E;

    /* renamed from: a */
    public final C13316ty2 f13171a;

    /* renamed from: b */
    public PW0 f13172b;

    /* renamed from: c */
    public final WS1[] f13173c;

    /* renamed from: d */
    public final WS1[] f13174d;

    /* renamed from: e */
    public final BitSet f13175e;

    /* renamed from: f */
    public boolean f13176f;

    /* renamed from: g */
    public boolean f13177g;

    /* renamed from: h */
    public final Matrix f13178h;

    /* renamed from: i */
    public final Path f13179i;

    /* renamed from: j */
    public final Path f13180j;

    /* renamed from: k */
    public final RectF f13181k;

    /* renamed from: l */
    public final RectF f13182l;

    /* renamed from: m */
    public final Region f13183m;

    /* renamed from: n */
    public final Region f13184n;

    /* renamed from: o */
    public final Paint f13185o;

    /* renamed from: p */
    public final Paint f13186p;

    /* renamed from: q */
    public final C13553vS1 f13187q;

    /* renamed from: r */
    public final C0941O5 f13188r;

    /* renamed from: s */
    public final FS1 f13189s;

    /* renamed from: t */
    public PorterDuffColorFilter f13190t;

    /* renamed from: u */
    public PorterDuffColorFilter f13191u;

    /* renamed from: v */
    public int f13192v;

    /* renamed from: w */
    public final RectF f13193w;

    /* renamed from: x */
    public final boolean f13194x;

    /* renamed from: y */
    public boolean f13195y;

    /* renamed from: z */
    public DS1 f13196z;

    static {
        int i = 0;
        Uv2 m8937p = AbstractC1676ZI.m8937p(0);
        CS1.m1189b(m8937p);
        CS1.m1189b(m8937p);
        CS1.m1189b(m8937p);
        CS1.m1189b(m8937p);
        Paint paint = new Paint(1);
        f13164F = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        f13165G = new QW0[4];
        while (true) {
            QW0[] qw0Arr = f13165G;
            if (i >= qw0Arr.length) {
                return;
            }
            qw0Arr[i] = new QW0(i);
            i++;
        }
    }

    public RW0() {
        this(new DS1());
    }

    /* renamed from: b */
    public final void m6402b(Path path, RectF rectF) {
        this.f13189s.m2285a(this.f13172b.f11613a.mo631c(), this.f13168C, this.f13172b.f11621i, rectF, this.f13188r, path);
        if (this.f13172b.f11620h != 1.0f) {
            Matrix matrix = this.f13178h;
            matrix.reset();
            float f = this.f13172b.f11620h;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f13193w, true);
    }

    /* renamed from: c */
    public final int m6403c(int i) {
        int i2;
        PW0 pw0 = this.f13172b;
        float f = pw0.f11625m + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT + pw0.f11624l;
        C7898pZ c7898pZ = pw0.f11614b;
        if (c7898pZ == null || !c7898pZ.f54880a || AbstractC1459Vz.m7804e(i, 255) != c7898pZ.f54883d) {
            return i;
        }
        float min = (c7898pZ.f54884e <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? 0.0f : Math.min(((((float) Math.log1p(f / r4)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int alpha = Color.alpha(i);
        int m4357M = LV1.m4357M(min, AbstractC1459Vz.m7804e(i, 255), c7898pZ.f54881b);
        if (min > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && (i2 = c7898pZ.f54882c) != 0) {
            m4357M = AbstractC1459Vz.m7802c(AbstractC1459Vz.m7804e(i2, C7898pZ.f54879f), m4357M);
        }
        return AbstractC1459Vz.m7804e(m4357M, alpha);
    }

    /* renamed from: d */
    public final void m6404d(Canvas canvas) {
        if (this.f13175e.cardinality() > 0) {
            AbstractC6925S.m30769z("RW0", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.f13172b.f11627o;
        Path path = this.f13179i;
        C13553vS1 c13553vS1 = this.f13187q;
        if (i != 0) {
            canvas.drawPath(path, c13553vS1.f59069a);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            WS1 ws1 = this.f13173c[i2];
            int i3 = this.f13172b.f11626n;
            Matrix matrix = WS1.f16948b;
            ws1.mo6037a(matrix, c13553vS1, i3, canvas);
            this.f13174d[i2].mo6037a(matrix, c13553vS1, this.f13172b.f11626n, canvas);
        }
        if (this.f13194x) {
            double d = 0;
            int sin = (int) (Math.sin(Math.toRadians(d)) * this.f13172b.f11627o);
            int cos = (int) (Math.cos(Math.toRadians(d)) * this.f13172b.f11627o);
            canvas.translate(-sin, -cos);
            canvas.drawPath(path, f13164F);
            canvas.translate(sin, cos);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        PorterDuffColorFilter porterDuffColorFilter = this.f13190t;
        Paint paint2 = this.f13185o;
        paint2.setColorFilter(porterDuffColorFilter);
        int alpha = paint2.getAlpha();
        int i = this.f13172b.f11623k;
        paint2.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.f13191u;
        Paint paint3 = this.f13186p;
        paint3.setColorFilter(porterDuffColorFilter2);
        paint3.setStrokeWidth(this.f13172b.f11622j);
        int alpha2 = paint3.getAlpha();
        int i2 = this.f13172b.f11623k;
        paint3.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = m6411k() || !m6414n();
        Paint.Style style = this.f13172b.f11628p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z2 = this.f13176f;
            paint = paint2;
            Path path = this.f13179i;
            if (z2) {
                if (z) {
                    m6402b(path, m6407g());
                }
                this.f13176f = false;
            }
            if (m6411k()) {
                canvas.save();
                double d = 0;
                canvas.translate((int) (this.f13172b.f11627o * Math.sin(Math.toRadians(d))), (int) (Math.cos(Math.toRadians(d)) * this.f13172b.f11627o));
                if (this.f13194x) {
                    Rect bounds = getBounds();
                    RectF rectF = this.f13193w;
                    int width = (int) (rectF.width() - bounds.width());
                    int height = (int) (rectF.height() - bounds.height());
                    if (width < 0 || height < 0) {
                        StringBuilder m2533o = GD0.m2533o(width, "Invalid shadow bounds. Check that the treatments result in a valid path. extra width: ", height, " extra height: ", " path bounds: ");
                        m2533o.append(rectF);
                        throw new IllegalStateException(m2533o.toString());
                    }
                    Bitmap createBitmap = Bitmap.createBitmap((this.f13172b.f11626n * 2) + ((int) rectF.width()) + width, (this.f13172b.f11626n * 2) + ((int) rectF.height()) + height, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(createBitmap);
                    int i3 = bounds.left;
                    int i4 = this.f13172b.f11626n;
                    float f = (i3 - i4) - width;
                    float f2 = (bounds.top - i4) - height;
                    canvas2.translate(-f, -f2);
                    m6404d(canvas2);
                    canvas.drawBitmap(createBitmap, f, f2, (Paint) null);
                    createBitmap.recycle();
                    canvas.restore();
                } else {
                    m6404d(canvas);
                    canvas.restore();
                }
            }
            m6405e(canvas, paint, path, this.f13172b.f11613a.mo631c(), this.f13168C, m6407g());
        } else {
            paint = paint2;
        }
        if (m6412l()) {
            if (this.f13177g) {
                DS1 m6409i = m6409i();
                CS1 m1519k = m6409i.m1519k();
                InterfaceC0149CG interfaceC0149CG = m6409i.f2682e;
                C13316ty2 c13316ty2 = this.f13171a;
                m1519k.f1904e = c13316ty2.m34777c(interfaceC0149CG);
                m1519k.f1905f = c13316ty2.m34777c(m6409i.f2683f);
                m1519k.f1907h = c13316ty2.m34777c(m6409i.f2685h);
                m1519k.f1906g = c13316ty2.m34777c(m6409i.f2684g);
                this.f13196z = m1519k.m1190a();
                float[] fArr = this.f13168C;
                if (fArr != null) {
                    if (this.f13169D == null) {
                        this.f13169D = new float[fArr.length];
                    }
                    float m6410j = m6410j();
                    int i5 = 0;
                    while (true) {
                        float[] fArr2 = this.f13168C;
                        if (i5 >= fArr2.length) {
                            break;
                        }
                        this.f13169D[i5] = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fArr2[i5] - m6410j);
                        i5++;
                    }
                } else {
                    this.f13169D = null;
                }
                if (z) {
                    DS1 ds1 = this.f13196z;
                    float[] fArr3 = this.f13169D;
                    float f3 = this.f13172b.f11621i;
                    RectF m6407g = m6407g();
                    RectF rectF2 = this.f13182l;
                    rectF2.set(m6407g);
                    float m6410j2 = m6410j();
                    rectF2.inset(m6410j2, m6410j2);
                    this.f13189s.m2285a(ds1, fArr3, f3, rectF2, null, this.f13180j);
                }
                this.f13177g = false;
            }
            mo6406f(canvas);
        }
        paint.setAlpha(alpha);
        paint3.setAlpha(alpha2);
    }

    /* renamed from: e */
    public final void m6405e(Canvas canvas, Paint paint, Path path, DS1 ds1, float[] fArr, RectF rectF) {
        float f;
        if (fArr == null) {
            if (ds1.m1518i(rectF)) {
                f = ds1.f2682e.mo1136a(rectF);
            }
            f = -1.0f;
        } else {
            if (this.f13195y) {
                f = fArr[0];
            }
            f = -1.0f;
        }
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            canvas.drawPath(path, paint);
        } else {
            float f2 = f * this.f13172b.f11621i;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
    }

    /* renamed from: f */
    public void mo6406f(Canvas canvas) {
        DS1 ds1 = this.f13196z;
        float[] fArr = this.f13169D;
        RectF m6407g = m6407g();
        RectF rectF = this.f13182l;
        rectF.set(m6407g);
        float m6410j = m6410j();
        rectF.inset(m6410j, m6410j);
        m6405e(canvas, this.f13186p, this.f13180j, ds1, fArr, rectF);
    }

    /* renamed from: g */
    public final RectF m6407g() {
        Rect bounds = getBounds();
        RectF rectF = this.f13181k;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f13172b.f11623k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f13172b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        float f;
        this.f13172b.getClass();
        RectF m6407g = m6407g();
        if (m6407g.isEmpty()) {
            return;
        }
        DS1 mo631c = this.f13172b.f11613a.mo631c();
        float[] fArr = this.f13168C;
        if (fArr == null) {
            if (mo631c.m1518i(m6407g)) {
                f = mo631c.f2682e.mo1136a(m6407g);
            }
            f = -1.0f;
        } else {
            if (this.f13195y) {
                f = fArr[0];
            }
            f = -1.0f;
        }
        if (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            outline.setRoundRect(getBounds(), f * this.f13172b.f11621i);
            return;
        }
        boolean z = this.f13176f;
        Path path = this.f13179i;
        if (z) {
            m6402b(path, m6407g);
            this.f13176f = false;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            AbstractC1424VW.m7634a(outline, path);
            return;
        }
        if (i >= 29) {
            try {
                AbstractC1361UW.m7320a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            AbstractC1361UW.m7320a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f13172b.f11619g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f13183m;
        region.set(bounds);
        RectF m6407g = m6407g();
        Path path = this.f13179i;
        m6402b(path, m6407g);
        Region region2 = this.f13184n;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    /* renamed from: h */
    public final float m6408h() {
        float[] fArr = this.f13168C;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF m6407g = m6407g();
        DS1 m6409i = m6409i();
        FS1 fs1 = this.f13189s;
        fs1.getClass();
        float mo1136a = m6409i.f2682e.mo1136a(m6407g);
        DS1 m6409i2 = m6409i();
        fs1.getClass();
        float mo1136a2 = m6409i2.f2685h.mo1136a(m6407g) + mo1136a;
        DS1 m6409i3 = m6409i();
        fs1.getClass();
        float mo1136a3 = mo1136a2 - m6409i3.f2684g.mo1136a(m6407g);
        DS1 m6409i4 = m6409i();
        fs1.getClass();
        return (mo1136a3 - m6409i4.f2683f.mo1136a(m6407g)) / 2.0f;
    }

    /* renamed from: i */
    public final DS1 m6409i() {
        return this.f13172b.f11613a.mo631c();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f13176f = true;
        this.f13177g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f13172b.f11617e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f13172b.getClass();
        ColorStateList colorStateList2 = this.f13172b.f11616d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f13172b.f11615c;
        return (colorStateList3 != null && colorStateList3.isStateful()) || this.f13172b.f11613a.mo633j();
    }

    /* renamed from: j */
    public final float m6410j() {
        return m6412l() ? this.f13186p.getStrokeWidth() / 2.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: k */
    public final boolean m6411k() {
        PW0 pw0 = this.f13172b;
        pw0.getClass();
        return pw0.f11626n > 0 && !m6414n() && !this.f13179i.isConvex() && Build.VERSION.SDK_INT < 29;
    }

    /* renamed from: l */
    public final boolean m6412l() {
        Paint.Style style = this.f13172b.f11628p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f13186p.getStrokeWidth() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: m */
    public final void m6413m(Context context) {
        this.f13172b.f11614b = new C7898pZ(context);
        m6422v();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f13172b = new PW0(this.f13172b);
        return this;
    }

    /* renamed from: n */
    public final boolean m6414n() {
        if (this.f13172b.f11613a.mo630b(getState()).m1518i(m6407g())) {
            return this.f13168C == null || this.f13195y;
        }
        return false;
    }

    /* renamed from: o */
    public final void m6415o(KY1 ky1) {
        if (this.f13166A == ky1) {
            return;
        }
        this.f13166A = ky1;
        int i = 0;
        while (true) {
            JY1[] jy1Arr = this.f13167B;
            if (i >= jy1Arr.length) {
                m6420t(getState(), true);
                invalidateSelf();
                return;
            }
            if (jy1Arr[i] == null) {
                jy1Arr[i] = new JY1(this, f13165G[i]);
            }
            JY1 jy1 = jy1Arr[i];
            KY1 ky12 = new KY1();
            ky12.m4149a((float) ky1.f8033b);
            double d = ky1.f8032a;
            ky12.m4150b((float) (d * d));
            jy1.f7232m = ky12;
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f13176f = true;
        this.f13177g = true;
        super.onBoundsChange(rect);
        if (!this.f13172b.f11613a.mo633j() || rect.isEmpty()) {
            return;
        }
        m6420t(getState(), true);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.f13172b.f11613a.mo633j()) {
            m6420t(iArr, false);
        }
        boolean z = m6419s(iArr) || m6421u();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    /* renamed from: p */
    public final void m6416p(float f) {
        PW0 pw0 = this.f13172b;
        if (pw0.f11625m != f) {
            pw0.f11625m = f;
            m6422v();
        }
    }

    /* renamed from: q */
    public final void m6417q(ColorStateList colorStateList) {
        PW0 pw0 = this.f13172b;
        if (pw0.f11615c != colorStateList) {
            pw0.f11615c = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: r */
    public final void m6418r(BS1 bs1) {
        if (bs1 instanceof DS1) {
            setShapeAppearanceModel((DS1) bs1);
            return;
        }
        C12015m02 c12015m02 = (C12015m02) bs1;
        PW0 pw0 = this.f13172b;
        if (pw0.f11613a != c12015m02) {
            pw0.f11613a = c12015m02;
            m6420t(getState(), true);
            invalidateSelf();
        }
    }

    /* renamed from: s */
    public final boolean m6419s(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f13172b.f11615c == null || color2 == (colorForState2 = this.f13172b.f11615c.getColorForState(iArr, (color2 = (paint2 = this.f13185o).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.f13172b.f11616d == null || color == (colorForState = this.f13172b.f11616d.getColorForState(iArr, (color = (paint = this.f13186p).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        PW0 pw0 = this.f13172b;
        if (pw0.f11623k != i) {
            pw0.f11623k = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f13172b.getClass();
        super.invalidateSelf();
    }

    @Override // p000.InterfaceC10781eT1
    public final void setShapeAppearanceModel(DS1 ds1) {
        this.f13172b.f11613a = ds1;
        this.f13168C = null;
        this.f13169D = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f13172b.f11617e = colorStateList;
        m6421u();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        PW0 pw0 = this.f13172b;
        if (pw0.f11618f != mode) {
            pw0.f11618f = mode;
            m6421u();
            super.invalidateSelf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m6420t(int[] r9, boolean r10) {
        /*
            r8 = this;
            android.graphics.RectF r0 = r8.m6407g()
            PW0 r1 = r8.f13172b
            BS1 r1 = r1.f11613a
            boolean r1 = r1.mo633j()
            if (r1 == 0) goto L98
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L16
            goto L98
        L16:
            KY1 r1 = r8.f13166A
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L1e
            r1 = r3
            goto L1f
        L1e:
            r1 = r2
        L1f:
            r10 = r10 | r1
            float[] r1 = r8.f13168C
            r4 = 4
            if (r1 != 0) goto L29
            float[] r1 = new float[r4]
            r8.f13168C = r1
        L29:
            PW0 r1 = r8.f13172b
            BS1 r1 = r1.f11613a
            DS1 r9 = r1.mo630b(r9)
            float[] r1 = r8.f13168C
            int r5 = r1.length
            if (r5 > r3) goto L37
            goto L47
        L37:
            r5 = r1[r2]
            r6 = r3
        L3a:
            int r7 = r1.length
            if (r6 >= r7) goto L47
            r7 = r1[r6]
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L44
            goto L53
        L44:
            int r6 = r6 + 1
            goto L3a
        L47:
            android.graphics.RectF r1 = r8.m6407g()
            boolean r1 = r9.m1518i(r1)
            if (r1 == 0) goto L53
            r1 = r3
            goto L54
        L53:
            r1 = r2
        L54:
            r8.f13195y = r1
            if (r1 != 0) goto L5c
            r8.f13176f = r3
            r8.f13177g = r3
        L5c:
            if (r2 >= r4) goto L93
            FS1 r1 = r8.f13189s
            r1.getClass()
            if (r2 == r3) goto L74
            r1 = 2
            if (r2 == r1) goto L71
            r1 = 3
            if (r2 == r1) goto L6e
            CG r1 = r9.f2683f
            goto L76
        L6e:
            CG r1 = r9.f2682e
            goto L76
        L71:
            CG r1 = r9.f2685h
            goto L76
        L74:
            CG r1 = r9.f2684g
        L76:
            float r1 = r1.mo1136a(r0)
            if (r10 == 0) goto L80
            float[] r5 = r8.f13168C
            r5[r2] = r1
        L80:
            JY1[] r5 = r8.f13167B
            r6 = r5[r2]
            if (r6 == 0) goto L90
            r6.m3826a(r1)
            if (r10 == 0) goto L90
            r1 = r5[r2]
            r1.m3830f()
        L90:
            int r2 = r2 + 1
            goto L5c
        L93:
            if (r10 == 0) goto L98
            r8.invalidateSelf()
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RW0.m6420t(int[], boolean):void");
    }

    /* renamed from: u */
    public final boolean m6421u() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f13190t;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f13191u;
        PW0 pw0 = this.f13172b;
        ColorStateList colorStateList = pw0.f11617e;
        PorterDuff.Mode mode = pw0.f11618f;
        if (colorStateList == null || mode == null) {
            int color = this.f13185o.getColor();
            int m6403c = m6403c(color);
            this.f13192v = m6403c;
            porterDuffColorFilter = m6403c != color ? new PorterDuffColorFilter(m6403c, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int m6403c2 = m6403c(colorStateList.getColorForState(getState(), 0));
            this.f13192v = m6403c2;
            porterDuffColorFilter = new PorterDuffColorFilter(m6403c2, mode);
        }
        this.f13190t = porterDuffColorFilter;
        this.f13172b.getClass();
        this.f13191u = null;
        this.f13172b.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f13190t) && Objects.equals(porterDuffColorFilter3, this.f13191u)) ? false : true;
    }

    /* renamed from: v */
    public final void m6422v() {
        PW0 pw0 = this.f13172b;
        float f = pw0.f11625m + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        pw0.f11626n = (int) Math.ceil(0.75f * f);
        this.f13172b.f11627o = (int) Math.ceil(f * 0.25f);
        m6421u();
        if (m6411k() || !m6414n()) {
            invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    public RW0(Context context, AttributeSet attributeSet, int i, int i2) {
        this(DS1.m1516g(context, attributeSet, i, i2).m1190a());
    }

    public RW0(DS1 ds1) {
        this(new PW0(ds1));
    }

    public RW0(BS1 bs1) {
        this(new PW0(bs1));
    }

    public RW0(PW0 pw0) {
        FS1 fs1;
        this.f13171a = new C13316ty2(this);
        this.f13173c = new WS1[4];
        this.f13174d = new WS1[4];
        this.f13175e = new BitSet(8);
        this.f13178h = new Matrix();
        this.f13179i = new Path();
        this.f13180j = new Path();
        this.f13181k = new RectF();
        this.f13182l = new RectF();
        this.f13183m = new Region();
        this.f13184n = new Region();
        Paint paint = new Paint(1);
        this.f13185o = paint;
        Paint paint2 = new Paint(1);
        this.f13186p = paint2;
        this.f13187q = new C13553vS1();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            fs1 = ES1.f3406a;
        } else {
            fs1 = new FS1();
        }
        this.f13189s = fs1;
        this.f13193w = new RectF();
        this.f13194x = true;
        this.f13195y = true;
        this.f13167B = new JY1[4];
        this.f13172b = pw0;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m6421u();
        m6419s(getState());
        this.f13188r = new C0941O5(this, 20);
    }
}
