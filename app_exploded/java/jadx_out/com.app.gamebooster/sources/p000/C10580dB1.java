package p000;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.qmdeve.blurview.widget.BlurView;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;

/* renamed from: dB1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10580dB1 extends FrameLayout {

    /* renamed from: q */
    public static final float[] f43210q = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.15f, 0.3f, 0.45f, 0.6f, 0.75f, 1.0f};

    /* renamed from: r */
    public static final int[] f43211r;

    /* renamed from: a */
    public BlurView f43212a;

    /* renamed from: b */
    public float f43213b;

    /* renamed from: c */
    public float f43214c;

    /* renamed from: d */
    public float f43215d;

    /* renamed from: e */
    public float f43216e;

    /* renamed from: f */
    public float f43217f;

    /* renamed from: g */
    public final Paint f43218g;

    /* renamed from: h */
    public float f43219h;

    /* renamed from: i */
    public float f43220i;

    /* renamed from: j */
    public int f43221j;

    /* renamed from: k */
    public int f43222k;

    /* renamed from: l */
    public String f43223l;

    /* renamed from: m */
    public float f43224m;

    /* renamed from: n */
    public boolean f43225n;

    /* renamed from: o */
    public RunnableC10416cB1 f43226o;

    /* renamed from: p */
    public RunnableC10416cB1 f43227p;

    static {
        float[] fArr = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.08f, 0.3f, 0.52f, 0.75f, 0.9f, 1.0f};
        ArrayList arrayList = new ArrayList(7);
        for (int i = 0; i < 7; i++) {
            arrayList.add(Integer.valueOf(Color.argb(C10987fk0.m29576l0(fArr[i] * 255.0f), 255, 255, 255)));
        }
        f43211r = AbstractC8207tz.m34824t1(arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10580dB1(S92 s92) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "context");
        this.f43214c = -1.0f;
        this.f43215d = -1.0f;
        this.f43216e = -1.0f;
        this.f43217f = -1.0f;
        Paint paint = new Paint(1);
        this.f43218g = paint;
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.f43219h = 10.0f;
        this.f43220i = 10.0f;
        this.f43221j = 5;
        this.f43223l = "topToBottom";
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(porterDuffXfermode);
        setWillNotDraw(false);
        setBackgroundColor(this.f43222k);
        m28795d();
    }

    /* renamed from: a */
    public final void m28792a() {
        float f;
        float f2 = this.f43219h;
        if (Float.isNaN(f2) || Float.isInfinite(f2)) {
            AbstractC6925S.m30769z("ReactNativeProgressiveBlur", "Invalid blur amount: " + f2 + ", using default");
            f = 10.0f;
        } else {
            f = (C10987fk0.m29585q(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f) / 100.0f) * 100.0f;
        }
        if (AbstractC10379bz0.m10859k(this.f43223l, "center")) {
            f *= 0.35f;
        }
        this.f43220i = f;
        try {
            BlurView blurView = this.f43212a;
            if (blurView != null) {
                blurView.setBlurRadius(f);
            }
            invalidate();
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to set blur radius: ", e.getMessage(), "ReactNativeProgressiveBlur", e);
        }
    }

    /* renamed from: b */
    public final void m28793b() {
        BlurView blurView;
        this.f43225n = false;
        RunnableC10416cB1 runnableC10416cB1 = this.f43226o;
        if (runnableC10416cB1 != null) {
            removeCallbacks(runnableC10416cB1);
        }
        this.f43226o = null;
        RunnableC10416cB1 runnableC10416cB12 = this.f43227p;
        if (runnableC10416cB12 != null && (blurView = this.f43212a) != null) {
            blurView.removeCallbacks(runnableC10416cB12);
        }
        this.f43227p = null;
        BlurView blurView2 = this.f43212a;
        if (blurView2 != null) {
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = blurView2.preDrawListener;
            View view = blurView2.mDecorView;
            if (onPreDrawListener != null && view != null) {
                try {
                    view.getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
                } catch (Exception e) {
                    e.getMessage();
                }
            }
            blurView2.mDecorView = null;
            blurView2.mDifferentRoot = false;
        }
    }

    /* renamed from: c */
    public final float m28794c(float f) {
        return TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: d */
    public final void m28795d() {
        if (this.f43225n) {
            return;
        }
        try {
            if (this.f43212a == null) {
                BlurView blurView = new BlurView(getContext(), null);
                blurView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                blurView.setDownsampleFactor(8.0f);
                blurView.setBlurRounds(this.f43221j);
                this.f43212a = blurView;
                addView(blurView);
            }
            BlurView blurView2 = this.f43212a;
            if (blurView2 != null) {
                blurView2.setBlurRadius(this.f43220i);
                blurView2.setOverlayColor(this.f43222k);
                blurView2.setBackgroundColor(this.f43222k);
            }
            RunnableC10416cB1 runnableC10416cB1 = new RunnableC10416cB1(this, 1);
            this.f43227p = runnableC10416cB1;
            BlurView blurView3 = this.f43212a;
            if (blurView3 != null) {
                blurView3.post(runnableC10416cB1);
            }
            this.f43225n = true;
            m28797f();
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to initialize progressive blur view: ", e.getMessage(), "ReactNativeProgressiveBlur", e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (canvas.isHardwareAccelerated()) {
            BlurView blurView = this.f43212a;
            if (getWidth() <= 0 || getHeight() <= 0 || blurView == null) {
                super.dispatchDraw(canvas);
                return;
            }
            int saveLayer = canvas.saveLayer(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getWidth(), getHeight(), null);
            drawChild(canvas, blurView, getDrawingTime());
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getWidth(), getHeight(), this.f43218g);
            canvas.restoreToCount(saveLayer);
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != blurView && childAt.getVisibility() == 0) {
                    drawChild(canvas, childAt, getDrawingTime());
                }
            }
        }
    }

    /* renamed from: e */
    public final void m28796e() {
        float m28794c = m28794c(this.f43213b);
        float f = this.f43214c;
        float m28794c2 = f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m28794c(f) : m28794c;
        float f2 = this.f43215d;
        float m28794c3 = f2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m28794c(f2) : m28794c;
        float f3 = this.f43216e;
        float m28794c4 = f3 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m28794c(f3) : m28794c;
        float f4 = this.f43217f;
        if (f4 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m28794c = m28794c(f4);
        }
        float f5 = m28794c;
        setOutlineProvider((m28794c2 == m28794c3 && m28794c3 == m28794c4 && m28794c4 == f5) ? new CA1(m28794c2, 2) : new DA1(m28794c2, m28794c3, f5, m28794c4, 2));
        setClipToOutline(true);
        invalidateOutline();
    }

    /* renamed from: f */
    public final void m28797f() {
        float[] fArr;
        LinearGradient linearGradient;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        try {
            if (AbstractC10379bz0.m10859k(this.f43223l, "center")) {
                float m29585q = C10987fk0.m29585q(this.f43224m, 0.01f, 0.3f);
                linearGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getHeight(), new int[]{0, 0, -1, -1, 0, 0}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, m29585q, 0.2f + m29585q, 0.8f - m29585q, 1.0f - m29585q, 1.0f}, Shader.TileMode.CLAMP);
            } else if (this.f43224m >= 1.0f) {
                linearGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getHeight(), new int[]{-1, -1}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f}, Shader.TileMode.CLAMP);
            } else {
                String str = this.f43223l;
                switch (str.hashCode()) {
                    case -1106080517:
                        if (str.equals("topToBottom")) {
                            fArr = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getHeight(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getHeight() * this.f43224m};
                            break;
                        }
                        fArr = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getHeight()};
                        break;
                    case -619283089:
                        if (!str.equals("bottomToTop")) {
                            fArr = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getHeight()};
                            break;
                        } else {
                            fArr = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getHeight() - (getHeight() * this.f43224m)};
                            break;
                        }
                    case -387705250:
                        if (!str.equals("rightToLeft")) {
                            fArr = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getHeight()};
                            break;
                        } else {
                            fArr = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getWidth() - (getWidth() * this.f43224m), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
                            break;
                        }
                    case 1953221210:
                        if (!str.equals("leftToRight")) {
                            fArr = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getHeight()};
                            break;
                        } else {
                            fArr = new float[]{getWidth(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getWidth() * this.f43224m, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
                            break;
                        }
                    default:
                        fArr = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getHeight()};
                        break;
                }
                linearGradient = new LinearGradient(fArr[0], fArr[1], fArr[2], fArr[3], f43211r, f43210q, Shader.TileMode.CLAMP);
            }
            this.f43218g.setShader(linearGradient);
            invalidate();
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to update gradient: ", e.getMessage(), "ReactNativeProgressiveBlur", e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f43225n) {
            return;
        }
        RunnableC10416cB1 runnableC10416cB1 = new RunnableC10416cB1(this, 0);
        this.f43226o = runnableC10416cB1;
        post(runnableC10416cB1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m28793b();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        BlurView blurView = this.f43212a;
        if (blurView != null) {
            blurView.layout(0, 0, i5, i6);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        BlurView blurView = this.f43212a;
        if (blurView != null) {
            blurView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        m28797f();
    }

    public final void setBlurAmount(float f) {
        this.f43219h = f;
        m28792a();
    }

    public final void setBlurType(String str) {
        AbstractC10379bz0.m10865q(str, "type");
        EnumC7430ip.f49543b.getClass();
        EnumC7430ip m7574h = V81.m7574h(str);
        this.f43222k = m7574h.f49566a;
        m7574h.name();
        Integer.toHexString(this.f43222k);
        try {
            BlurView blurView = this.f43212a;
            if (blurView != null) {
                blurView.setOverlayColor(this.f43222k);
            }
            invalidate();
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to set overlay color: ", e.getMessage(), "ReactNativeProgressiveBlur", e);
        }
    }

    public final void setBorderBottomLeftRadius(float f) {
        this.f43216e = f;
        m28796e();
    }

    public final void setBorderBottomRightRadius(float f) {
        this.f43217f = f;
        m28796e();
    }

    public final void setBorderRadius(float f) {
        this.f43213b = f;
        m28796e();
    }

    public final void setBorderTopLeftRadius(float f) {
        this.f43214c = f;
        m28796e();
    }

    public final void setBorderTopRightRadius(float f) {
        this.f43215d = f;
        m28796e();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r0.equals("blurredlefttoclearright") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006e, code lost:
    
        r3 = "leftToRight";
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (r0.equals("blurredcentercleartopandbottom") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        if (r0.equals("blurredbottomcleartop") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00bd, code lost:
    
        r3 = "bottomToTop";
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r0.equals("righttoleft") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        if (r0.equals("lefttoright") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if (r0.equals("right") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (r0.equals("left") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        if (r0.equals("top") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        if (r0.equals("blurredtopclearbottom") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0089, code lost:
    
        if (r0.equals("toptobottom") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        if (r0.equals("bottomtotop") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
    
        if (r0.equals("center") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a4, code lost:
    
        if (r0.equals("bottom") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0025, code lost:
    
        if (r0.equals("blurredrighttoclearleft") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0062, code lost:
    
        r3 = "rightToLeft";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setDirection(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "direction"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r6.toLowerCase(r0)
            java.lang.String r1 = "toLowerCase(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            int r1 = r0.hashCode()
            java.lang.String r2 = "ReactNativeProgressiveBlur"
            java.lang.String r3 = "center"
            java.lang.String r4 = "topToBottom"
            switch(r1) {
                case -1383228885: goto L9e;
                case -1364013995: goto L97;
                case -589699665: goto L8e;
                case -254591813: goto L83;
                case -227878003: goto L7a;
                case 115029: goto L71;
                case 3317767: goto L65;
                case 108511772: goto L59;
                case 318120602: goto L50;
                case 529380894: goto L47;
                case 679361629: goto L3d;
                case 775133723: goto L33;
                case 1157806331: goto L29;
                case 1557532391: goto L1f;
                default: goto L1d;
            }
        L1d:
            goto La6
        L1f:
            java.lang.String r1 = "blurredrighttoclearleft"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L62
            goto La6
        L29:
            java.lang.String r1 = "blurredlefttoclearright"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6e
            goto La6
        L33:
            java.lang.String r1 = "blurredcentercleartopandbottom"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lbf
            goto La6
        L3d:
            java.lang.String r1 = "blurredbottomcleartop"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lbd
            goto La6
        L47:
            java.lang.String r1 = "righttoleft"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L62
            goto La6
        L50:
            java.lang.String r1 = "lefttoright"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6e
            goto La6
        L59:
            java.lang.String r1 = "right"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L62
            goto La6
        L62:
            java.lang.String r3 = "rightToLeft"
            goto Lbf
        L65:
            java.lang.String r1 = "left"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6e
            goto La6
        L6e:
            java.lang.String r3 = "leftToRight"
            goto Lbf
        L71:
            java.lang.String r1 = "top"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L8c
            goto La6
        L7a:
            java.lang.String r1 = "blurredtopclearbottom"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L8c
            goto La6
        L83:
            java.lang.String r1 = "toptobottom"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L8c
            goto La6
        L8c:
            r3 = r4
            goto Lbf
        L8e:
            java.lang.String r1 = "bottomtotop"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lbd
            goto La6
        L97:
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto Lbf
            goto La6
        L9e:
            java.lang.String r1 = "bottom"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lbd
        La6:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown direction: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = ", defaulting to topToBottom"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            io.sentry.android.core.AbstractC6925S.m30769z(r2, r6)
            goto L8c
        Lbd:
            java.lang.String r3 = "bottomToTop"
        Lbf:
            r5.f43223l = r3
            r5.m28792a()     // Catch: java.lang.Exception -> Lc8
            r5.m28797f()     // Catch: java.lang.Exception -> Lc8
            return
        Lc8:
            r6 = move-exception
            java.lang.String r0 = r6.getMessage()
            java.lang.String r1 = "Failed to set gradient direction: "
            p000.AbstractC8432xM.m35734t(r1, r0, r2, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10580dB1.setDirection(java.lang.String):void");
    }

    public final void setRounds(int i) {
        int m29587r = C10987fk0.m29587r(i, 1, 15);
        this.f43221j = m29587r;
        try {
            BlurView blurView = this.f43212a;
            if (blurView != null) {
                blurView.setBlurRounds(m29587r);
            }
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to set blur rounds: ", e.getMessage(), "ReactNativeProgressiveBlur", e);
        }
    }

    public final void setStartOffset(float f) {
        this.f43224m = C10987fk0.m29585q(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        try {
            m28797f();
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to update startOffset: ", e.getMessage(), "ReactNativeProgressiveBlur", e);
        }
    }
}
