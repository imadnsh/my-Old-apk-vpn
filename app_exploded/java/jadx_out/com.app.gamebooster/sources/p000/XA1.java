package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.os.Build;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class XA1 extends FrameLayout {

    /* renamed from: A */
    public static final boolean f17493A;

    /* renamed from: a */
    public String f17494a;

    /* renamed from: b */
    public int f17495b;

    /* renamed from: c */
    public float f17496c;

    /* renamed from: d */
    public boolean f17497d;

    /* renamed from: e */
    public float f17498e;

    /* renamed from: f */
    public float f17499f;

    /* renamed from: g */
    public float f17500g;

    /* renamed from: h */
    public float f17501h;

    /* renamed from: i */
    public float f17502i;

    /* renamed from: j */
    public RenderNode f17503j;

    /* renamed from: k */
    public RuntimeShader f17504k;

    /* renamed from: l */
    public boolean f17505l;

    /* renamed from: m */
    public float f17506m;

    /* renamed from: n */
    public ViewGroup f17507n;

    /* renamed from: o */
    public boolean f17508o;

    /* renamed from: p */
    public long f17509p;

    /* renamed from: q */
    public int f17510q;

    /* renamed from: r */
    public int f17511r;

    /* renamed from: s */
    public RunnableC10740eA1 f17512s;

    /* renamed from: t */
    public ViewTreeObserver f17513t;

    /* renamed from: u */
    public final ViewTreeObserverOnPreDrawListenerC6715hm f17514u;

    /* renamed from: v */
    public final boolean f17515v;

    /* renamed from: w */
    public final Paint f17516w;

    /* renamed from: x */
    public final int[] f17517x;

    /* renamed from: y */
    public final int[] f17518y;

    /* renamed from: z */
    public final RunnableC1464W3 f17519z;

    static {
        f17493A = Build.VERSION.SDK_INT >= 33;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XA1(S92 s92) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "context");
        this.f17494a = "clear";
        this.f17496c = 1.0f;
        this.f17497d = true;
        this.f17499f = -1.0f;
        this.f17500g = -1.0f;
        this.f17501h = -1.0f;
        this.f17502i = -1.0f;
        this.f17508o = true;
        this.f17509p = -1L;
        this.f17510q = Integer.MIN_VALUE;
        this.f17511r = Integer.MIN_VALUE;
        this.f17514u = new ViewTreeObserverOnPreDrawListenerC6715hm(this, 1);
        this.f17516w = new Paint(2);
        this.f17517x = new int[2];
        this.f17518y = new int[2];
        this.f17519z = new RunnableC1464W3(this, 25);
        setClipChildren(true);
        setClipToOutline(true);
        this.f17515v = true;
    }

    /* renamed from: a */
    public static void m8153a(XA1 xa1) {
        if (xa1.getCanRefreshBackdrop()) {
            xa1.m8161i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getCanRefreshBackdrop() {
        return f17493A && isAttachedToWindow() && isShown() && getWindowVisibility() == 0;
    }

    /* renamed from: c */
    public final void m8155c() {
        RenderNode renderNode;
        RunnableC10740eA1 runnableC10740eA1 = this.f17512s;
        if (runnableC10740eA1 != null) {
            removeCallbacks(runnableC10740eA1);
        }
        this.f17512s = null;
        removeCallbacks(this.f17519z);
        ViewGroup viewGroup = this.f17507n;
        if (viewGroup != null) {
            HashMap hashMap = AbstractC11759kT1.f50862a;
            C11596jT1 c11596jT1 = (C11596jT1) hashMap.get(viewGroup);
            if (c11596jT1 != null) {
                int i = c11596jT1.f50017d - 1;
                c11596jT1.f50017d = i;
                if (i <= 0) {
                    Bitmap bitmap = c11596jT1.f50014a;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    hashMap.remove(viewGroup);
                }
            }
        }
        this.f17507n = null;
        ViewTreeObserver viewTreeObserver = this.f17513t;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f17514u);
        }
        this.f17513t = null;
        this.f17509p = -1L;
        if (!f17493A || (renderNode = this.f17503j) == null) {
            return;
        }
        renderNode.discardDisplayList();
    }

    /* renamed from: d */
    public final float m8156d(float f) {
        return TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RenderNode renderNode;
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (AbstractC11759kT1.f50863b) {
            return;
        }
        if (f17493A && canvas.isHardwareAccelerated() && m8161i() && (renderNode = this.f17503j) != null) {
            canvas.drawRenderNode(renderNode);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        HashMap hashMap = AbstractC11759kT1.f50862a;
        if (AbstractC11759kT1.f50863b) {
            return;
        }
        super.draw(canvas);
    }

    /* renamed from: e */
    public final String m8157e() {
        InputStream openRawResource = getResources().openRawResource(2131886091);
        AbstractC10379bz0.m10864p(openRawResource, "openRawResource(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openRawResource, AbstractC6595fw.f45310a), 8192);
        try {
            String m7497c0 = Uv2.m7497c0(bufferedReader);
            bufferedReader.close();
            return m7497c0;
        } finally {
        }
    }

    /* renamed from: f */
    public final void m8158f() {
        ViewGroup viewGroup;
        if (!getCanRefreshBackdrop() || getWidth() <= 0 || getHeight() <= 0 || (viewGroup = this.f17507n) == null || viewGroup.getWidth() <= 0 || viewGroup.getHeight() <= 0) {
            return;
        }
        if (this.f17503j == null) {
            this.f17503j = AbstractC9429Oj1.m5328d();
            try {
                AbstractC1675ZH.m8888n();
                this.f17504k = AbstractC1675ZH.m8876b(m8157e());
            } catch (Exception e) {
                AbstractC6925S.m30742A("RNLiquidGlassView", "Failed to create liquid glass shader", e);
                this.f17504k = null;
                this.f17505l = true;
            }
        }
        if (this.f17505l || AbstractC11759kT1.m31966a(viewGroup, 100L) == null) {
            return;
        }
        C11596jT1 c11596jT1 = (C11596jT1) AbstractC11759kT1.f50862a.get(viewGroup);
        if ((c11596jT1 != null ? c11596jT1.f50018e : 0L) != this.f17509p || this.f17508o) {
            invalidate();
        }
    }

    /* renamed from: g */
    public final void m8159g() {
        if (this.f17515v) {
            RunnableC1464W3 runnableC1464W3 = this.f17519z;
            removeCallbacks(runnableC1464W3);
            if (getCanRefreshBackdrop()) {
                postDelayed(runnableC1464W3, 33L);
            }
        }
    }

    /* renamed from: h */
    public final void m8160h() {
        float m8156d = m8156d(this.f17498e);
        float f = this.f17499f;
        float m8156d2 = f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m8156d(f) : m8156d;
        float f2 = this.f17500g;
        float m8156d3 = f2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m8156d(f2) : m8156d;
        float f3 = this.f17501h;
        float m8156d4 = f3 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m8156d(f3) : m8156d;
        float f4 = this.f17502i;
        float m8156d5 = f4 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m8156d(f4) : m8156d;
        boolean z = m8156d2 == m8156d3 && m8156d3 == m8156d4 && m8156d4 == m8156d5;
        if (z) {
            m8156d = m8156d2;
        }
        this.f17506m = m8156d;
        if (z) {
            setOutlineProvider(new CA1(m8156d2, 1));
        } else {
            setOutlineProvider(new DA1(m8156d2, m8156d3, m8156d5, m8156d4, 1));
        }
        setClipToOutline(true);
        invalidateOutline();
        this.f17508o = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        if (r8 != false) goto L58;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m8161i() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.XA1.m8161i():boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f17493A) {
            RunnableC10740eA1 runnableC10740eA1 = new RunnableC10740eA1(this, 4);
            this.f17512s = runnableC10740eA1;
            post(runnableC10740eA1);
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(this.f17514u);
            this.f17513t = viewTreeObserver;
            m8159g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m8155c();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.f17508o = true;
        m8158f();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        if (!this.f17497d) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            animate().scaleX(1.02f).scaleY(1.02f).setDuration(120L).start();
            return true;
        }
        if (actionMasked == 1 || actionMasked == 3) {
            animate().scaleX(1.0f).scaleY(1.0f).setDuration(160L).start();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        AbstractC10379bz0.m10865q(view, "changedView");
        super.onVisibilityChanged(view, i);
        m8159g();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        m8159g();
    }

    public final void setBorderBottomLeftRadius(float f) {
        this.f17501h = f;
        m8160h();
    }

    public final void setBorderBottomRightRadius(float f) {
        this.f17502i = f;
        m8160h();
    }

    public final void setBorderRadius(float f) {
        this.f17498e = f;
        m8160h();
    }

    public final void setBorderTopLeftRadius(float f) {
        this.f17499f = f;
        m8160h();
    }

    public final void setBorderTopRightRadius(float f) {
        this.f17500g = f;
        m8160h();
    }

    public final void setGlassOpacity(float f) {
        this.f17496c = C10987fk0.m29585q(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        this.f17508o = true;
    }

    public final void setGlassTintColor(Integer num) {
        this.f17495b = num != null ? num.intValue() : 0;
        this.f17508o = true;
    }

    public final void setGlassType(String str) {
        AbstractC10379bz0.m10865q(str, "type");
        this.f17494a = str;
        this.f17508o = true;
    }

    public final void setIsInteractive(boolean z) {
        this.f17497d = z;
        if (z) {
            return;
        }
        animate().cancel();
        setScaleX(1.0f);
        setScaleY(1.0f);
    }
}
