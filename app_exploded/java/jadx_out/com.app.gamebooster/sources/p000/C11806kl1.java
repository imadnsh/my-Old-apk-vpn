package p000;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: kl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11806kl1 extends AbstractC11627jg0 {

    /* renamed from: L */
    public float f51108L;

    /* renamed from: M */
    public float f51109M;

    /* renamed from: N */
    public final float f51110N;

    /* renamed from: O */
    public float f51111O;

    /* renamed from: c0 */
    public float f51125c0;

    /* renamed from: d0 */
    public float f51126d0;

    /* renamed from: e0 */
    public float f51127e0;

    /* renamed from: f0 */
    public float f51128f0;

    /* renamed from: g0 */
    public float f51129g0;

    /* renamed from: h0 */
    public float f51130h0;

    /* renamed from: i0 */
    public VelocityTracker f51131i0;

    /* renamed from: j0 */
    public boolean f51132j0;

    /* renamed from: k0 */
    public long f51133k0;

    /* renamed from: m0 */
    public Handler f51135m0;

    /* renamed from: P */
    public float f51112P = Float.MAX_VALUE;

    /* renamed from: Q */
    public float f51113Q = Float.MIN_VALUE;

    /* renamed from: R */
    public float f51114R = Float.MIN_VALUE;

    /* renamed from: S */
    public float f51115S = Float.MAX_VALUE;

    /* renamed from: T */
    public float f51116T = Float.MAX_VALUE;

    /* renamed from: U */
    public float f51117U = Float.MIN_VALUE;

    /* renamed from: V */
    public float f51118V = Float.MIN_VALUE;

    /* renamed from: W */
    public float f51119W = Float.MAX_VALUE;

    /* renamed from: X */
    public float f51120X = Float.MAX_VALUE;

    /* renamed from: Y */
    public float f51121Y = Float.MAX_VALUE;

    /* renamed from: Z */
    public float f51122Z = Float.MAX_VALUE;

    /* renamed from: a0 */
    public int f51123a0 = 1;

    /* renamed from: b0 */
    public int f51124b0 = 10;

    /* renamed from: l0 */
    public final RunnableC12416oV0 f51134l0 = new RunnableC12416oV0(this, 16);

    /* renamed from: n0 */
    public K12 f51136n0 = new K12();

    public C11806kl1(Context context) {
        this.f51111O = Float.MIN_VALUE;
        AbstractC10379bz0.m10862n(context);
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f51110N = scaledTouchSlop;
        this.f51111O = scaledTouchSlop;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: A */
    public final void mo636A() {
        super.mo636A();
        this.f51112P = Float.MAX_VALUE;
        this.f51113Q = Float.MIN_VALUE;
        this.f51114R = Float.MIN_VALUE;
        this.f51115S = Float.MAX_VALUE;
        this.f51116T = Float.MAX_VALUE;
        this.f51117U = Float.MIN_VALUE;
        this.f51118V = Float.MIN_VALUE;
        this.f51119W = Float.MAX_VALUE;
        this.f51120X = Float.MAX_VALUE;
        this.f51121Y = Float.MAX_VALUE;
        this.f51122Z = Float.MAX_VALUE;
        this.f51111O = this.f51110N;
        this.f51123a0 = 1;
        this.f51124b0 = 10;
        this.f51133k0 = 0L;
        this.f51132j0 = false;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: B */
    public final void mo4103B() {
        this.f51125c0 = this.f51129g0;
        this.f51126d0 = this.f51130h0;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: a */
    public final void mo4104a(boolean z) {
        if (this.f50205f != 4) {
            mo4103B();
        }
        super.mo4104a(z);
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: t */
    public final void mo4632t() {
        Handler handler = this.f51135m0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: v */
    public final void mo639v(MotionEvent motionEvent, MotionEvent motionEvent2) {
        AbstractC10379bz0.m10865q(motionEvent2, "sourceEvent");
        if (m31709G(motionEvent2)) {
            return;
        }
        if (motionEvent.getToolType(0) == 2) {
            this.f51136n0 = LV1.m4408v(motionEvent);
        }
        int i = this.f50205f;
        int actionMasked = motionEvent2.getActionMasked();
        if (actionMasked == 5 || actionMasked == 6) {
            this.f51127e0 = (this.f51129g0 - this.f51125c0) + this.f51127e0;
            this.f51128f0 = (this.f51130h0 - this.f51126d0) + this.f51128f0;
            this.f51129g0 = AbstractC14007yB2.m36048y(motionEvent2, this.f51132j0);
            float m36049z = AbstractC14007yB2.m36049z(motionEvent2, this.f51132j0);
            this.f51130h0 = m36049z;
            this.f51125c0 = this.f51129g0;
            this.f51126d0 = m36049z;
        } else {
            this.f51129g0 = AbstractC14007yB2.m36048y(motionEvent2, this.f51132j0);
            this.f51130h0 = AbstractC14007yB2.m36049z(motionEvent2, this.f51132j0);
        }
        if (i != 0 || motionEvent2.getPointerCount() < this.f51123a0) {
            VelocityTracker velocityTracker = this.f51131i0;
            if (velocityTracker != null) {
                C10084a91.m9218c(velocityTracker, motionEvent2);
                VelocityTracker velocityTracker2 = this.f51131i0;
                AbstractC10379bz0.m10862n(velocityTracker2);
                velocityTracker2.computeCurrentVelocity(1000);
                VelocityTracker velocityTracker3 = this.f51131i0;
                AbstractC10379bz0.m10862n(velocityTracker3);
                this.f51108L = velocityTracker3.getXVelocity();
                VelocityTracker velocityTracker4 = this.f51131i0;
                AbstractC10379bz0.m10862n(velocityTracker4);
                this.f51109M = velocityTracker4.getYVelocity();
            }
        } else {
            mo4103B();
            this.f51127e0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f51128f0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f51108L = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f51109M = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            VelocityTracker obtain = VelocityTracker.obtain();
            this.f51131i0 = obtain;
            C10084a91.m9218c(obtain, motionEvent2);
            m31714d();
            if (this.f51133k0 > 0) {
                if (this.f51135m0 == null) {
                    this.f51135m0 = new Handler(Looper.getMainLooper());
                }
                Handler handler = this.f51135m0;
                AbstractC10379bz0.m10862n(handler);
                handler.postDelayed(this.f51134l0, this.f51133k0);
            }
        }
        if (actionMasked == 1 || actionMasked == 12) {
            if (i == 4) {
                m31718k();
                return;
            } else {
                m31720m();
                return;
            }
        }
        if (actionMasked == 5 && motionEvent2.getPointerCount() > this.f51124b0) {
            if (i == 4) {
                m31715e();
                return;
            } else {
                m31720m();
                return;
            }
        }
        if (actionMasked == 6 && i == 4 && motionEvent2.getPointerCount() < this.f51123a0) {
            m31720m();
            return;
        }
        if (i == 2) {
            float f = (this.f51129g0 - this.f51125c0) + this.f51127e0;
            float f2 = (this.f51130h0 - this.f51126d0) + this.f51128f0;
            if (this.f51133k0 > 0) {
                float f3 = (f2 * f2) + (f * f);
                float f4 = this.f51110N;
                if (f3 > f4 * f4) {
                    Handler handler2 = this.f51135m0;
                    if (handler2 != null) {
                        handler2.removeCallbacksAndMessages(null);
                    }
                    m31720m();
                }
            }
            float f5 = this.f51114R;
            if (f5 == Float.MIN_VALUE || f >= f5) {
                float f6 = this.f51115S;
                if (f6 == Float.MAX_VALUE || f <= f6) {
                    float f7 = this.f51118V;
                    if (f7 == Float.MIN_VALUE || f2 >= f7) {
                        float f8 = this.f51119W;
                        if (f8 == Float.MAX_VALUE || f2 <= f8) {
                            float f9 = this.f51112P;
                            if (f9 == Float.MAX_VALUE || f >= f9) {
                                float f10 = this.f51113Q;
                                if (f10 == Float.MIN_VALUE || f <= f10) {
                                    float f11 = this.f51116T;
                                    if (f11 == Float.MAX_VALUE || f2 >= f11) {
                                        float f12 = this.f51117U;
                                        if (f12 == Float.MIN_VALUE || f2 <= f12) {
                                            float f13 = (f2 * f2) + (f * f);
                                            float f14 = this.f51111O;
                                            if (f14 == Float.MAX_VALUE || f13 < f14 * f14) {
                                                float f15 = this.f51108L;
                                                if (this.f51120X == Float.MAX_VALUE || Math.abs(f15) < Math.abs(this.f51120X)) {
                                                    float f16 = this.f51109M;
                                                    if (this.f51121Y == Float.MAX_VALUE || Math.abs(f16) < Math.abs(this.f51121Y)) {
                                                        float f17 = (f16 * f16) + (f15 * f15);
                                                        float f18 = this.f51122Z;
                                                        if (f18 == Float.MAX_VALUE || f17 < f18 * f18) {
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            mo4104a(false);
                            return;
                        }
                    }
                }
            }
            m31720m();
        }
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: y */
    public final void mo640y() {
        Handler handler = this.f51135m0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        VelocityTracker velocityTracker = this.f51131i0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f51131i0 = null;
        }
        this.f51136n0 = new K12();
    }
}
