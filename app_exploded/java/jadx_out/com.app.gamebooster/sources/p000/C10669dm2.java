package p000;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* renamed from: dm2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10669dm2 {

    /* renamed from: p */
    public static final Matrix f43605p = new Matrix();

    /* renamed from: a */
    public final Path f43606a;

    /* renamed from: b */
    public final Path f43607b;

    /* renamed from: c */
    public final Matrix f43608c;

    /* renamed from: d */
    public Paint f43609d;

    /* renamed from: e */
    public Paint f43610e;

    /* renamed from: f */
    public PathMeasure f43611f;

    /* renamed from: g */
    public final C10179am2 f43612g;

    /* renamed from: h */
    public float f43613h;

    /* renamed from: i */
    public float f43614i;

    /* renamed from: j */
    public float f43615j;

    /* renamed from: k */
    public float f43616k;

    /* renamed from: l */
    public int f43617l;

    /* renamed from: m */
    public String f43618m;

    /* renamed from: n */
    public Boolean f43619n;

    /* renamed from: o */
    public final C1969bi f43620o;

    public C10669dm2() {
        this.f43608c = new Matrix();
        this.f43613h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f43614i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f43615j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f43616k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f43617l = 255;
        this.f43618m = null;
        this.f43619n = null;
        this.f43620o = new C1969bi(0);
        this.f43612g = new C10179am2();
        this.f43606a = new Path();
        this.f43607b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m28909a(C10179am2 c10179am2, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        float f;
        int i4;
        float f2;
        Matrix matrix2 = c10179am2.f20319a;
        ArrayList arrayList = c10179am2.f20320b;
        matrix2.set(matrix);
        Matrix matrix3 = c10179am2.f20319a;
        matrix3.preConcat(c10179am2.f20328j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            AbstractC10342bm2 abstractC10342bm2 = (AbstractC10342bm2) arrayList.get(i5);
            if (abstractC10342bm2 instanceof C10179am2) {
                m28909a((C10179am2) abstractC10342bm2, matrix3, canvas, i, i2);
            } else if (abstractC10342bm2 instanceof AbstractC10505cm2) {
                AbstractC10505cm2 abstractC10505cm2 = (AbstractC10505cm2) abstractC10342bm2;
                float f3 = i / this.f43615j;
                float f4 = i2 / this.f43616k;
                float min = Math.min(f3, f4);
                Matrix matrix4 = this.f43608c;
                matrix4.set(matrix3);
                matrix4.postScale(f3, f4);
                float[] fArr = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
                matrix3.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[c], fArr[1]);
                boolean z = c;
                i3 = i5;
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f5 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Math.abs(f5) / max : 0.0f;
                if (abs != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    abstractC10505cm2.getClass();
                    Path path = this.f43606a;
                    path.reset();
                    C9273Lm1[] c9273Lm1Arr = abstractC10505cm2.f22767a;
                    if (c9273Lm1Arr != null) {
                        C9273Lm1.m4514b(c9273Lm1Arr, path);
                    }
                    Path path2 = this.f43607b;
                    path2.reset();
                    if (abstractC10505cm2 instanceof Yl2) {
                        path2.setFillType(abstractC10505cm2.f22769c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix4);
                        canvas.clipPath(path2);
                    } else {
                        Zl2 zl2 = (Zl2) abstractC10505cm2;
                        float f6 = zl2.f19569i;
                        if (f6 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || zl2.f19570j != 1.0f) {
                            float f7 = zl2.f19571k;
                            float f8 = (f6 + f7) % 1.0f;
                            float f9 = (zl2.f19570j + f7) % 1.0f;
                            if (this.f43611f == null) {
                                this.f43611f = new PathMeasure();
                            }
                            this.f43611f.setPath(path, z);
                            float length = this.f43611f.getLength();
                            float f10 = f8 * length;
                            float f11 = f9 * length;
                            path.reset();
                            if (f10 > f11) {
                                this.f43611f.getSegment(f10, length, path, true);
                                PathMeasure pathMeasure = this.f43611f;
                                f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                pathMeasure.getSegment(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11, path, true);
                            } else {
                                f = 0.0f;
                                this.f43611f.getSegment(f10, f11, path, true);
                            }
                            path.rLineTo(f, f);
                        }
                        path2.addPath(path, matrix4);
                        C0473H9 c0473h9 = zl2.f19566f;
                        if (((Shader) c0473h9.f5504c) == null && c0473h9.f5503b == 0) {
                            f2 = 255.0f;
                            i4 = 16777215;
                        } else {
                            if (this.f43610e == null) {
                                i4 = 16777215;
                                Paint paint = new Paint(1);
                                this.f43610e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            } else {
                                i4 = 16777215;
                            }
                            Paint paint2 = this.f43610e;
                            Shader shader = (Shader) c0473h9.f5504c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(zl2.f19568h * 255.0f));
                                f2 = 255.0f;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i6 = c0473h9.f5503b;
                                float f12 = zl2.f19568h;
                                PorterDuff.Mode mode = C11158gm2.f45819j;
                                f2 = 255.0f;
                                paint2.setColor((i6 & i4) | (((int) (Color.alpha(i6) * f12)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(zl2.f22769c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        }
                        C0473H9 c0473h92 = zl2.f19564d;
                        if (((Shader) c0473h92.f5504c) != null || c0473h92.f5503b != 0) {
                            if (this.f43609d == null) {
                                Paint paint3 = new Paint(1);
                                this.f43609d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.f43609d;
                            Paint.Join join = zl2.f19573m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = zl2.f19572l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(zl2.f19574n);
                            Shader shader2 = (Shader) c0473h92.f5504c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(zl2.f19567g * f2));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i7 = c0473h92.f5503b;
                                float f13 = zl2.f19567g;
                                PorterDuff.Mode mode2 = C11158gm2.f45819j;
                                paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f13)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(zl2.f19565e * min * abs);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                i5 = i3 + 1;
                c = 0;
            }
            i3 = i5;
            i5 = i3 + 1;
            c = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f43617l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.f43617l = i;
    }

    public C10669dm2(C10669dm2 c10669dm2) {
        this.f43608c = new Matrix();
        this.f43613h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f43614i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f43615j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f43616k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f43617l = 255;
        this.f43618m = null;
        this.f43619n = null;
        C1969bi c1969bi = new C1969bi(0);
        this.f43620o = c1969bi;
        this.f43612g = new C10179am2(c10669dm2.f43612g, c1969bi);
        this.f43606a = new Path(c10669dm2.f43606a);
        this.f43607b = new Path(c10669dm2.f43607b);
        this.f43613h = c10669dm2.f43613h;
        this.f43614i = c10669dm2.f43614i;
        this.f43615j = c10669dm2.f43615j;
        this.f43616k = c10669dm2.f43616k;
        this.f43617l = c10669dm2.f43617l;
        this.f43618m = c10669dm2.f43618m;
        String str = c10669dm2.f43618m;
        if (str != null) {
            c1969bi.put(str, this);
        }
        this.f43619n = c10669dm2.f43619n;
    }
}
