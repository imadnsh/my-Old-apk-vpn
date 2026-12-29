package p000;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SU0 extends ValueAnimator implements Choreographer.FrameCallback {

    /* renamed from: l */
    public C13393uU0 f13921l;

    /* renamed from: a */
    public final CopyOnWriteArraySet f13910a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public final CopyOnWriteArraySet f13911b = new CopyOnWriteArraySet();

    /* renamed from: c */
    public final CopyOnWriteArraySet f13912c = new CopyOnWriteArraySet();

    /* renamed from: d */
    public float f13913d = 1.0f;

    /* renamed from: e */
    public boolean f13914e = false;

    /* renamed from: f */
    public long f13915f = 0;

    /* renamed from: g */
    public float f13916g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: h */
    public float f13917h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: i */
    public int f13918i = 0;

    /* renamed from: j */
    public float f13919j = -2.14748365E9f;

    /* renamed from: k */
    public float f13920k = 2.14748365E9f;

    /* renamed from: m */
    public boolean f13922m = false;

    /* renamed from: n */
    public boolean f13923n = false;

    /* renamed from: a */
    public final float m6727a() {
        C13393uU0 c13393uU0 = this.f13921l;
        if (c13393uU0 == null) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f = this.f13917h;
        float f2 = c13393uU0.f58477l;
        return (f - f2) / (c13393uU0.f58478m - f2);
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.f13911b.add(animatorListener);
    }

    @Override // android.animation.Animator
    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f13912c.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f13910a.add(animatorUpdateListener);
    }

    /* renamed from: b */
    public final float m6728b() {
        C13393uU0 c13393uU0 = this.f13921l;
        if (c13393uU0 == null) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f = this.f13920k;
        return f == 2.14748365E9f ? c13393uU0.f58478m : f;
    }

    /* renamed from: c */
    public final float m6729c() {
        C13393uU0 c13393uU0 = this.f13921l;
        if (c13393uU0 == null) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f = this.f13919j;
        return f == -2.14748365E9f ? c13393uU0.f58477l : f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.f13911b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        m6731e(m6730d());
        m6733g(true);
    }

    /* renamed from: d */
    public final boolean m6730d() {
        return this.f13913d < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z = false;
        if (this.f13922m) {
            m6733g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        C13393uU0 c13393uU0 = this.f13921l;
        if (c13393uU0 == null || !this.f13922m) {
            return;
        }
        float abs = (this.f13915f != 0 ? j - r2 : 0L) / ((1.0E9f / c13393uU0.f58479n) / Math.abs(this.f13913d));
        float f = this.f13916g;
        if (m6730d()) {
            abs = -abs;
        }
        float f2 = f + abs;
        float m6729c = m6729c();
        float m6728b = m6728b();
        PointF pointF = AbstractC14135z01.f61590a;
        if (f2 >= m6729c && f2 <= m6728b) {
            z = true;
        }
        float f3 = this.f13916g;
        float m36259b = AbstractC14135z01.m36259b(f2, m6729c(), m6728b());
        this.f13916g = m36259b;
        if (this.f13923n) {
            m36259b = (float) Math.floor(m36259b);
        }
        this.f13917h = m36259b;
        this.f13915f = j;
        if (z) {
            if (!this.f13923n || this.f13916g != f3) {
                m6732f();
            }
        } else if (getRepeatCount() == -1 || this.f13918i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f13914e = !this.f13914e;
                this.f13913d = -this.f13913d;
            } else {
                float m6728b2 = m6730d() ? m6728b() : m6729c();
                this.f13916g = m6728b2;
                this.f13917h = m6728b2;
            }
            this.f13915f = j;
            if (!this.f13923n || this.f13916g != f3) {
                m6732f();
            }
            Iterator it = this.f13911b.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
            }
            this.f13918i++;
        } else {
            float m6729c2 = this.f13913d < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? m6729c() : m6728b();
            this.f13916g = m6729c2;
            this.f13917h = m6729c2;
            m6733g(true);
            if (!this.f13923n || this.f13916g != f3) {
                m6732f();
            }
            m6731e(m6730d());
        }
        if (this.f13921l == null) {
            return;
        }
        float f4 = this.f13917h;
        if (f4 < this.f13919j || f4 > this.f13920k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f13919j), Float.valueOf(this.f13920k), Float.valueOf(this.f13917h)));
        }
    }

    /* renamed from: e */
    public final void m6731e(boolean z) {
        Iterator it = this.f13911b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, z);
        }
    }

    /* renamed from: f */
    public final void m6732f() {
        Iterator it = this.f13910a.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    /* renamed from: g */
    public final void m6733g(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.f13922m = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float m6729c;
        float m6728b;
        float m6729c2;
        if (this.f13921l == null) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (m6730d()) {
            m6729c = m6728b() - this.f13917h;
            m6728b = m6728b();
            m6729c2 = m6729c();
        } else {
            m6729c = this.f13917h - m6729c();
            m6728b = m6728b();
            m6729c2 = m6729c();
        }
        return m6729c / (m6728b - m6729c2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(m6727a());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        C13393uU0 c13393uU0 = this.f13921l;
        if (c13393uU0 == null) {
            return 0L;
        }
        return (long) c13393uU0.m34908b();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    /* renamed from: h */
    public final void m6734h(float f) {
        if (this.f13916g == f) {
            return;
        }
        float m36259b = AbstractC14135z01.m36259b(f, m6729c(), m6728b());
        this.f13916g = m36259b;
        if (this.f13923n) {
            m36259b = (float) Math.floor(m36259b);
        }
        this.f13917h = m36259b;
        this.f13915f = 0L;
        m6732f();
    }

    /* renamed from: i */
    public final void m6735i(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException("minFrame (" + f + ") must be <= maxFrame (" + f2 + ")");
        }
        C13393uU0 c13393uU0 = this.f13921l;
        float f3 = c13393uU0 == null ? -3.4028235E38f : c13393uU0.f58477l;
        float f4 = c13393uU0 == null ? Float.MAX_VALUE : c13393uU0.f58478m;
        float m36259b = AbstractC14135z01.m36259b(f, f3, f4);
        float m36259b2 = AbstractC14135z01.m36259b(f2, f3, f4);
        if (m36259b == this.f13919j && m36259b2 == this.f13920k) {
            return;
        }
        this.f13919j = m36259b;
        this.f13920k = m36259b2;
        m6734h((int) AbstractC14135z01.m36259b(this.f13917h, m36259b, m36259b2));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f13922m;
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        this.f13911b.clear();
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        this.f13910a.clear();
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.f13911b.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f13912c.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f13910a.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Animator setDuration(long j) {
        setDuration(j);
        throw null;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.f13914e) {
            return;
        }
        this.f13914e = false;
        this.f13913d = -this.f13913d;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
