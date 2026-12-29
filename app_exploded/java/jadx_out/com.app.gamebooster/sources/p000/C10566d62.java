package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: d62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10566d62 extends AbstractC11627jg0 {

    /* renamed from: T */
    public float f43083T;

    /* renamed from: U */
    public float f43084U;

    /* renamed from: V */
    public float f43085V;

    /* renamed from: W */
    public float f43086W;

    /* renamed from: X */
    public float f43087X;

    /* renamed from: Y */
    public float f43088Y;

    /* renamed from: Z */
    public Handler f43089Z;

    /* renamed from: a0 */
    public int f43090a0;

    /* renamed from: L */
    public float f43075L = Float.MIN_VALUE;

    /* renamed from: M */
    public float f43076M = Float.MIN_VALUE;

    /* renamed from: N */
    public float f43077N = Float.MIN_VALUE;

    /* renamed from: O */
    public long f43078O = 500;

    /* renamed from: P */
    public long f43079P = 200;

    /* renamed from: Q */
    public int f43080Q = 1;

    /* renamed from: R */
    public int f43081R = 1;

    /* renamed from: S */
    public int f43082S = 1;

    /* renamed from: b0 */
    public final RunnableC10740eA1 f43091b0 = new RunnableC10740eA1(this, 21);

    public C10566d62() {
        this.f50224y = true;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: A */
    public final void mo636A() {
        super.mo636A();
        this.f43075L = Float.MIN_VALUE;
        this.f43076M = Float.MIN_VALUE;
        this.f43077N = Float.MIN_VALUE;
        this.f43078O = 500L;
        this.f43079P = 200L;
        this.f43080Q = 1;
        this.f43081R = 1;
        this.f50224y = true;
    }

    /* renamed from: J */
    public final void m28725J() {
        Handler handler = this.f43089Z;
        if (handler == null) {
            this.f43089Z = new Handler(Looper.getMainLooper());
        } else {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.f43089Z;
        AbstractC10379bz0.m10862n(handler2);
        handler2.postDelayed(this.f43091b0, this.f43078O);
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: a */
    public final void mo4104a(boolean z) {
        super.mo4104a(z);
        m31718k();
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: t */
    public final void mo4632t() {
        Handler handler = this.f43089Z;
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
        int i = this.f50205f;
        int actionMasked = motionEvent2.getActionMasked();
        if (i == 0) {
            this.f43085V = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f43086W = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f43083T = AbstractC14007yB2.m36048y(motionEvent2, true);
            this.f43084U = AbstractC14007yB2.m36049z(motionEvent2, true);
        }
        if (actionMasked == 5 || actionMasked == 6) {
            this.f43085V = (this.f43087X - this.f43083T) + this.f43085V;
            this.f43086W = (this.f43088Y - this.f43084U) + this.f43086W;
            this.f43087X = AbstractC14007yB2.m36048y(motionEvent2, true);
            float m36049z = AbstractC14007yB2.m36049z(motionEvent2, true);
            this.f43088Y = m36049z;
            this.f43083T = this.f43087X;
            this.f43084U = m36049z;
        } else {
            this.f43087X = AbstractC14007yB2.m36048y(motionEvent2, true);
            this.f43088Y = AbstractC14007yB2.m36049z(motionEvent2, true);
        }
        if (this.f43082S < motionEvent2.getPointerCount()) {
            this.f43082S = motionEvent2.getPointerCount();
        }
        float f = (this.f43087X - this.f43083T) + this.f43085V;
        if (this.f43075L == Float.MIN_VALUE || Math.abs(f) <= this.f43075L) {
            float f2 = (this.f43088Y - this.f43084U) + this.f43086W;
            if (this.f43076M == Float.MIN_VALUE || Math.abs(f2) <= this.f43076M) {
                float f3 = (f * f) + (f2 * f2);
                float f4 = this.f43077N;
                if (f4 == Float.MIN_VALUE || f3 <= f4 * f4) {
                    if (i == 0) {
                        if (actionMasked == 0 || actionMasked == 11) {
                            m31714d();
                        }
                        m28725J();
                        return;
                    }
                    if (i == 2) {
                        if (actionMasked != 0) {
                            if (actionMasked != 1) {
                                if (actionMasked != 11) {
                                    if (actionMasked != 12) {
                                        return;
                                    }
                                }
                            }
                            Handler handler = this.f43089Z;
                            if (handler == null) {
                                this.f43089Z = new Handler(Looper.getMainLooper());
                            } else {
                                handler.removeCallbacksAndMessages(null);
                            }
                            int i2 = this.f43090a0 + 1;
                            this.f43090a0 = i2;
                            if (i2 == this.f43080Q && this.f43082S >= this.f43081R) {
                                mo4104a(false);
                                return;
                            }
                            Handler handler2 = this.f43089Z;
                            AbstractC10379bz0.m10862n(handler2);
                            handler2.postDelayed(this.f43091b0, this.f43079P);
                            return;
                        }
                        m28725J();
                        return;
                    }
                    return;
                }
            }
        }
        m31720m();
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: y */
    public final void mo640y() {
        this.f43090a0 = 0;
        this.f43082S = 0;
        Handler handler = this.f43089Z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
