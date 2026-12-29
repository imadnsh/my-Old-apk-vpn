package androidx.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import com.google.android.gms.common.ConnectionResult;
import com.ironsource.InterfaceC5463ze;
import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;
import p000.AbstractC13935xn2;
import p000.AbstractC14013yE1;
import p000.C0923Np;
import p000.DE1;
import p000.R50;
import p000.RunnableC1464W3;

/* renamed from: androidx.recyclerview.widget.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1892d extends AbstractC14013yE1 implements DE1 {

    /* renamed from: C */
    public static final int[] f21379C = {R.attr.state_pressed};

    /* renamed from: D */
    public static final int[] f21380D = new int[0];

    /* renamed from: A */
    public int f21381A;

    /* renamed from: B */
    public final RunnableC1464W3 f21382B;

    /* renamed from: a */
    public final int f21383a;

    /* renamed from: b */
    public final int f21384b;

    /* renamed from: c */
    public final StateListDrawable f21385c;

    /* renamed from: d */
    public final Drawable f21386d;

    /* renamed from: e */
    public final int f21387e;

    /* renamed from: f */
    public final int f21388f;

    /* renamed from: g */
    public final StateListDrawable f21389g;

    /* renamed from: h */
    public final Drawable f21390h;

    /* renamed from: i */
    public final int f21391i;

    /* renamed from: j */
    public final int f21392j;

    /* renamed from: k */
    public int f21393k;

    /* renamed from: l */
    public int f21394l;

    /* renamed from: m */
    public float f21395m;

    /* renamed from: n */
    public int f21396n;

    /* renamed from: o */
    public int f21397o;

    /* renamed from: p */
    public float f21398p;

    /* renamed from: s */
    public final RecyclerView f21401s;

    /* renamed from: z */
    public final ValueAnimator f21408z;

    /* renamed from: q */
    public int f21399q = 0;

    /* renamed from: r */
    public int f21400r = 0;

    /* renamed from: t */
    public boolean f21402t = false;

    /* renamed from: u */
    public boolean f21403u = false;

    /* renamed from: v */
    public int f21404v = 0;

    /* renamed from: w */
    public int f21405w = 0;

    /* renamed from: x */
    public final int[] f21406x = new int[2];

    /* renamed from: y */
    public final int[] f21407y = new int[2];

    public C1892d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        this.f21408z = ofFloat;
        this.f21381A = 0;
        RunnableC1464W3 runnableC1464W3 = new RunnableC1464W3(this, 16);
        this.f21382B = runnableC1464W3;
        C1891c c1891c = new C1891c(this);
        this.f21385c = stateListDrawable;
        this.f21386d = drawable;
        this.f21389g = stateListDrawable2;
        this.f21390h = drawable2;
        this.f21387e = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f21388f = Math.max(i, drawable.getIntrinsicWidth());
        this.f21391i = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f21392j = Math.max(i, drawable2.getIntrinsicWidth());
        this.f21383a = i2;
        this.f21384b = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new R50(this));
        ofFloat.addUpdateListener(new C0923Np(this, 1));
        RecyclerView recyclerView2 = this.f21401s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.removeItemDecoration(this);
            this.f21401s.removeOnItemTouchListener(this);
            this.f21401s.removeOnScrollListener(c1891c);
            this.f21401s.removeCallbacks(runnableC1464W3);
        }
        this.f21401s = recyclerView;
        recyclerView.addItemDecoration(this);
        this.f21401s.addOnItemTouchListener(this);
        this.f21401s.addOnScrollListener(c1891c);
    }

    /* renamed from: e */
    public static int m10383e(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 != 0) {
            int i5 = i - i3;
            int i6 = (int) (((f2 - f) / i4) * i5);
            int i7 = i2 + i6;
            if (i7 < i5 && i7 >= 0) {
                return i6;
            }
        }
        return 0;
    }

    @Override // p000.AbstractC14013yE1
    /* renamed from: b */
    public final void mo4204b(Canvas canvas, RecyclerView recyclerView) {
        int i = this.f21399q;
        RecyclerView recyclerView2 = this.f21401s;
        if (i != recyclerView2.getWidth() || this.f21400r != recyclerView2.getHeight()) {
            this.f21399q = recyclerView2.getWidth();
            this.f21400r = recyclerView2.getHeight();
            m10386f(0);
            return;
        }
        if (this.f21381A != 0) {
            if (this.f21402t) {
                int i2 = this.f21399q;
                int i3 = this.f21387e;
                int i4 = i2 - i3;
                int i5 = this.f21394l;
                int i6 = this.f21393k;
                int i7 = i5 - (i6 / 2);
                StateListDrawable stateListDrawable = this.f21385c;
                stateListDrawable.setBounds(0, 0, i3, i6);
                int i8 = this.f21388f;
                int i9 = this.f21400r;
                Drawable drawable = this.f21386d;
                drawable.setBounds(0, 0, i8, i9);
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i3, i7);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i3, -i7);
                } else {
                    canvas.translate(i4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    drawable.draw(canvas);
                    canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i7);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i4, -i7);
                }
            }
            if (this.f21403u) {
                int i10 = this.f21400r;
                int i11 = this.f21391i;
                int i12 = i10 - i11;
                int i13 = this.f21397o;
                int i14 = this.f21396n;
                int i15 = i13 - (i14 / 2);
                StateListDrawable stateListDrawable2 = this.f21389g;
                stateListDrawable2.setBounds(0, 0, i14, i11);
                int i16 = this.f21399q;
                int i17 = this.f21392j;
                Drawable drawable2 = this.f21390h;
                drawable2.setBounds(0, 0, i16, i17);
                canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i12);
                drawable2.draw(canvas);
                canvas.translate(i15, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i15, -i12);
            }
        }
    }

    /* renamed from: c */
    public final boolean m10384c(float f, float f2) {
        if (f2 < this.f21400r - this.f21391i) {
            return false;
        }
        int i = this.f21397o;
        int i2 = this.f21396n;
        return f >= ((float) (i - (i2 / 2))) && f <= ((float) ((i2 / 2) + i));
    }

    /* renamed from: d */
    public final boolean m10385d(float f, float f2) {
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        int layoutDirection = this.f21401s.getLayoutDirection();
        int i = this.f21387e;
        if (layoutDirection == 1) {
            if (f > i) {
                return false;
            }
        } else if (f < this.f21399q - i) {
            return false;
        }
        int i2 = this.f21394l;
        int i3 = this.f21393k / 2;
        return f2 >= ((float) (i2 - i3)) && f2 <= ((float) (i3 + i2));
    }

    /* renamed from: f */
    public final void m10386f(int i) {
        RunnableC1464W3 runnableC1464W3 = this.f21382B;
        StateListDrawable stateListDrawable = this.f21385c;
        if (i == 2 && this.f21404v != 2) {
            stateListDrawable.setState(f21379C);
            this.f21401s.removeCallbacks(runnableC1464W3);
        }
        if (i == 0) {
            this.f21401s.invalidate();
        } else {
            m10387g();
        }
        if (this.f21404v == 2 && i != 2) {
            stateListDrawable.setState(f21380D);
            this.f21401s.removeCallbacks(runnableC1464W3);
            this.f21401s.postDelayed(runnableC1464W3, InterfaceC5463ze.c.f38402d);
        } else if (i == 1) {
            this.f21401s.removeCallbacks(runnableC1464W3);
            this.f21401s.postDelayed(runnableC1464W3, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        }
        this.f21404v = i;
    }

    /* renamed from: g */
    public final void m10387g() {
        int i = this.f21381A;
        ValueAnimator valueAnimator = this.f21408z;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f21381A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
