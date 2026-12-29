package p000;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: rd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12926rd1 {

    /* renamed from: B */
    public static final Matrix f56256B = new Matrix();

    /* renamed from: A */
    public C0500HX f56257A;

    /* renamed from: a */
    public Canvas f56258a;

    /* renamed from: b */
    public C6454dm f56259b;

    /* renamed from: c */
    public int f56260c;

    /* renamed from: d */
    public RectF f56261d;

    /* renamed from: e */
    public RectF f56262e;

    /* renamed from: f */
    public Rect f56263f;

    /* renamed from: g */
    public RectF f56264g;

    /* renamed from: h */
    public RectF f56265h;

    /* renamed from: i */
    public Rect f56266i;

    /* renamed from: j */
    public RectF f56267j;

    /* renamed from: k */
    public CI0 f56268k;

    /* renamed from: l */
    public Bitmap f56269l;

    /* renamed from: m */
    public Canvas f56270m;

    /* renamed from: n */
    public Rect f56271n;

    /* renamed from: o */
    public CI0 f56272o;

    /* renamed from: p */
    public Matrix f56273p;

    /* renamed from: q */
    public float[] f56274q;

    /* renamed from: r */
    public Bitmap f56275r;

    /* renamed from: s */
    public Bitmap f56276s;

    /* renamed from: t */
    public Canvas f56277t;

    /* renamed from: u */
    public Canvas f56278u;

    /* renamed from: v */
    public CI0 f56279v;

    /* renamed from: w */
    public BlurMaskFilter f56280w;

    /* renamed from: x */
    public float f56281x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: y */
    public RenderNode f56282y;

    /* renamed from: z */
    public RenderNode f56283z;

    /* renamed from: a */
    public static Bitmap m33848a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(rectF.width() * 1.05d), 1), Math.max((int) Math.ceil(rectF.height() * 1.05d), 1), config);
    }

    /* renamed from: d */
    public static boolean m33849d(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    /* renamed from: b */
    public final RectF m33850b(RectF rectF, C0500HX c0500hx) {
        if (this.f56262e == null) {
            this.f56262e = new RectF();
        }
        if (this.f56264g == null) {
            this.f56264g = new RectF();
        }
        this.f56262e.set(rectF);
        this.f56262e.offsetTo(rectF.left + c0500hx.f5832b, rectF.top + c0500hx.f5833c);
        RectF rectF2 = this.f56262e;
        float f = c0500hx.f5831a;
        rectF2.inset(-f, -f);
        this.f56264g.set(rectF);
        this.f56262e.union(this.f56264g);
        return this.f56262e;
    }

    /* renamed from: c */
    public final void m33851c() {
        float f;
        CI0 ci0;
        RenderEffect createColorFilterEffect;
        RecordingCanvas beginRecording;
        if (this.f56258a == null || this.f56259b == null || this.f56274q == null || this.f56261d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int m4582A = AbstractC0804Lz.m4582A(this.f56260c);
        if (m4582A == 0) {
            this.f56258a.restore();
        } else if (m4582A != 1) {
            if (m4582A != 2) {
                if (m4582A == 3) {
                    if (this.f56282y == null) {
                        throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i < 29) {
                        throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                    }
                    this.f56258a.save();
                    Canvas canvas = this.f56258a;
                    float[] fArr = this.f56274q;
                    canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                    this.f56282y.endRecording();
                    if (this.f56259b.m28905w()) {
                        Canvas canvas2 = this.f56258a;
                        C0500HX c0500hx = (C0500HX) this.f56259b.f43602c;
                        if (this.f56282y == null || this.f56283z == null) {
                            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
                        }
                        if (i < 31) {
                            throw new RuntimeException("RenderEffect is not supported on API level <31");
                        }
                        float[] fArr2 = this.f56274q;
                        float f2 = fArr2 != null ? fArr2[0] : 1.0f;
                        f = fArr2 != null ? fArr2[4] : 1.0f;
                        C0500HX c0500hx2 = this.f56257A;
                        if (c0500hx2 == null || c0500hx.f5831a != c0500hx2.f5831a || c0500hx.f5832b != c0500hx2.f5832b || c0500hx.f5833c != c0500hx2.f5833c || c0500hx.f5834d != c0500hx2.f5834d) {
                            createColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(c0500hx.f5834d, PorterDuff.Mode.SRC_IN));
                            float f3 = c0500hx.f5831a;
                            if (f3 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                float f4 = ((f2 + f) * f3) / 2.0f;
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                createColorFilterEffect = RenderEffect.createBlurEffect(f4, f4, createColorFilterEffect, Shader.TileMode.CLAMP);
                            }
                            this.f56283z.setRenderEffect(createColorFilterEffect);
                            this.f56257A = c0500hx;
                        }
                        RectF m33850b = m33850b(this.f56261d, c0500hx);
                        RectF rectF = new RectF(m33850b.left * f2, m33850b.top * f, m33850b.right * f2, m33850b.bottom * f);
                        this.f56283z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
                        beginRecording = this.f56283z.beginRecording((int) rectF.width(), (int) rectF.height());
                        beginRecording.translate((c0500hx.f5832b * f2) + (-rectF.left), (c0500hx.f5833c * f) + (-rectF.top));
                        beginRecording.drawRenderNode(this.f56282y);
                        this.f56283z.endRecording();
                        canvas2.save();
                        canvas2.translate(rectF.left, rectF.top);
                        canvas2.drawRenderNode(this.f56283z);
                        canvas2.restore();
                    }
                    this.f56258a.drawRenderNode(this.f56282y);
                    this.f56258a.restore();
                }
            } else {
                if (this.f56269l == null) {
                    throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
                }
                if (this.f56259b.m28905w()) {
                    Canvas canvas3 = this.f56258a;
                    C0500HX c0500hx3 = (C0500HX) this.f56259b.f43602c;
                    RectF rectF2 = this.f56261d;
                    if (rectF2 == null || this.f56269l == null) {
                        throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
                    }
                    RectF m33850b2 = m33850b(rectF2, c0500hx3);
                    if (this.f56263f == null) {
                        this.f56263f = new Rect();
                    }
                    this.f56263f.set((int) Math.floor(m33850b2.left), (int) Math.floor(m33850b2.top), (int) Math.ceil(m33850b2.right), (int) Math.ceil(m33850b2.bottom));
                    float[] fArr3 = this.f56274q;
                    float f5 = fArr3 != null ? fArr3[0] : 1.0f;
                    f = fArr3 != null ? fArr3[4] : 1.0f;
                    if (this.f56265h == null) {
                        this.f56265h = new RectF();
                    }
                    this.f56265h.set(m33850b2.left * f5, m33850b2.top * f, m33850b2.right * f5, m33850b2.bottom * f);
                    if (this.f56266i == null) {
                        this.f56266i = new Rect();
                    }
                    this.f56266i.set(0, 0, Math.round(this.f56265h.width()), Math.round(this.f56265h.height()));
                    if (m33849d(this.f56275r, this.f56265h)) {
                        Bitmap bitmap = this.f56275r;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        Bitmap bitmap2 = this.f56276s;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        this.f56275r = m33848a(this.f56265h, Bitmap.Config.ARGB_8888);
                        this.f56276s = m33848a(this.f56265h, Bitmap.Config.ALPHA_8);
                        this.f56277t = new Canvas(this.f56275r);
                        this.f56278u = new Canvas(this.f56276s);
                    } else {
                        Canvas canvas4 = this.f56277t;
                        if (canvas4 == null || this.f56278u == null || (ci0 = this.f56272o) == null) {
                            throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
                        }
                        canvas4.drawRect(this.f56266i, ci0);
                        this.f56278u.drawRect(this.f56266i, this.f56272o);
                    }
                    if (this.f56276s == null) {
                        throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
                    }
                    if (this.f56279v == null) {
                        this.f56279v = new CI0(1, 0);
                    }
                    RectF rectF3 = this.f56261d;
                    this.f56278u.drawBitmap(this.f56269l, Math.round((rectF3.left - m33850b2.left) * f5), Math.round((rectF3.top - m33850b2.top) * f), (Paint) null);
                    if (this.f56280w == null || this.f56281x != c0500hx3.f5831a) {
                        float f6 = ((f5 + f) * c0500hx3.f5831a) / 2.0f;
                        if (f6 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            this.f56280w = new BlurMaskFilter(f6, BlurMaskFilter.Blur.NORMAL);
                        } else {
                            this.f56280w = null;
                        }
                        this.f56281x = c0500hx3.f5831a;
                    }
                    this.f56279v.setColor(c0500hx3.f5834d);
                    if (c0500hx3.f5831a > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        this.f56279v.setMaskFilter(this.f56280w);
                    } else {
                        this.f56279v.setMaskFilter(null);
                    }
                    this.f56279v.setFilterBitmap(true);
                    this.f56277t.drawBitmap(this.f56276s, Math.round(c0500hx3.f5832b * f5), Math.round(c0500hx3.f5833c * f), this.f56279v);
                    canvas3.drawBitmap(this.f56275r, this.f56266i, this.f56263f, this.f56268k);
                }
                if (this.f56271n == null) {
                    this.f56271n = new Rect();
                }
                this.f56271n.set(0, 0, (int) (this.f56261d.width() * this.f56274q[0]), (int) (this.f56261d.height() * this.f56274q[4]));
                this.f56258a.drawBitmap(this.f56269l, this.f56271n, this.f56261d, this.f56268k);
            }
        } else {
            this.f56258a.restore();
        }
        this.f56258a = null;
    }

    /* renamed from: e */
    public final Canvas m33852e(Canvas canvas, RectF rectF, C6454dm c6454dm) {
        RecordingCanvas beginRecording;
        if (this.f56258a != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f56274q == null) {
            this.f56274q = new float[9];
        }
        if (this.f56273p == null) {
            this.f56273p = new Matrix();
        }
        canvas.getMatrix(this.f56273p);
        this.f56273p.getValues(this.f56274q);
        float[] fArr = this.f56274q;
        float f = fArr[0];
        int i = 4;
        float f2 = fArr[4];
        if (this.f56267j == null) {
            this.f56267j = new RectF();
        }
        this.f56267j.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
        this.f56258a = canvas;
        this.f56259b = c6454dm;
        if (c6454dm.f43601b >= 255 && !c6454dm.m28905w()) {
            i = 1;
        } else if (c6454dm.m28905w()) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 29 || !canvas.isHardwareAccelerated() || i2 <= 31) {
                i = 3;
            }
        } else {
            i = 2;
        }
        this.f56260c = i;
        if (this.f56261d == null) {
            this.f56261d = new RectF();
        }
        this.f56261d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f56268k == null) {
            this.f56268k = new CI0();
        }
        this.f56268k.reset();
        int m4582A = AbstractC0804Lz.m4582A(this.f56260c);
        if (m4582A == 0) {
            canvas.save();
            return canvas;
        }
        if (m4582A == 1) {
            this.f56268k.setAlpha(c6454dm.f43601b);
            this.f56268k.setColorFilter(null);
            CI0 ci0 = this.f56268k;
            Matrix matrix = AbstractC11644jl2.f50351a;
            canvas.saveLayer(rectF, ci0);
            return canvas;
        }
        Matrix matrix2 = f56256B;
        if (m4582A == 2) {
            if (this.f56272o == null) {
                CI0 ci02 = new CI0();
                this.f56272o = ci02;
                ci02.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (m33849d(this.f56269l, this.f56267j)) {
                Bitmap bitmap = this.f56269l;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.f56269l = m33848a(this.f56267j, Bitmap.Config.ARGB_8888);
                this.f56270m = new Canvas(this.f56269l);
            } else {
                Canvas canvas2 = this.f56270m;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(matrix2);
                this.f56270m.drawRect(-1.0f, -1.0f, this.f56267j.width() + 1.0f, this.f56267j.height() + 1.0f, this.f56272o);
            }
            AbstractC11154gl1.m29829a(0, this.f56268k);
            this.f56268k.setColorFilter(null);
            this.f56268k.setAlpha(c6454dm.f43601b);
            Canvas canvas3 = this.f56270m;
            canvas3.scale(f, f2);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (m4582A != 3) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
        }
        if (this.f56282y == null) {
            this.f56282y = OX0.m5241i();
        }
        if (c6454dm.m28905w() && this.f56283z == null) {
            this.f56283z = OX0.m5253u();
            this.f56257A = null;
        }
        this.f56282y.setAlpha(c6454dm.f43601b / 255.0f);
        if (c6454dm.m28905w()) {
            RenderNode renderNode = this.f56283z;
            if (renderNode == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode.setAlpha(c6454dm.f43601b / 255.0f);
        }
        this.f56282y.setHasOverlappingRendering(true);
        RenderNode renderNode2 = this.f56282y;
        RectF rectF2 = this.f56267j;
        renderNode2.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        beginRecording = this.f56282y.beginRecording((int) this.f56267j.width(), (int) this.f56267j.height());
        beginRecording.setMatrix(matrix2);
        beginRecording.scale(f, f2);
        beginRecording.translate(-rectF.left, -rectF.top);
        return beginRecording;
    }
}
