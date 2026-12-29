package p000;

import android.graphics.PointF;
import android.view.MotionEvent;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KJ1 extends AbstractC11627jg0 {

    /* renamed from: L */
    public JJ1 f7855L;

    /* renamed from: M */
    public double f7856M;

    /* renamed from: N */
    public double f7857N;

    /* renamed from: O */
    public float f7858O = Float.NaN;

    /* renamed from: P */
    public float f7859P = Float.NaN;

    /* renamed from: Q */
    public final C13893xZ1 f7860Q = new C13893xZ1(this, 29);

    @Override // p000.AbstractC11627jg0
    /* renamed from: B */
    public final void mo4103B() {
        this.f7857N = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f7856M = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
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
    /* renamed from: v */
    public final void mo639v(MotionEvent motionEvent, MotionEvent motionEvent2) {
        AbstractC10379bz0.m10865q(motionEvent2, "sourceEvent");
        if (this.f50205f == 0) {
            mo4103B();
            this.f7855L = new JJ1(this.f7860Q);
            this.f7858O = motionEvent.getX();
            this.f7859P = motionEvent.getY();
            m31714d();
        }
        JJ1 jj1 = this.f7855L;
        if (jj1 != null) {
            C13893xZ1 c13893xZ1 = jj1.f7024a;
            int[] iArr = jj1.f7032i;
            int actionMasked = motionEvent2.getActionMasked();
            if (actionMasked == 0) {
                jj1.f7031h = false;
                iArr[0] = motionEvent2.getPointerId(motionEvent2.getActionIndex());
                iArr[1] = -1;
            } else if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 5) {
                        if (!jj1.f7031h || jj1.f7033j) {
                            iArr[1] = motionEvent2.getPointerId(motionEvent2.getActionIndex());
                            jj1.m3782a(motionEvent2);
                        }
                        if (!jj1.f7031h) {
                            jj1.f7031h = true;
                            jj1.f7026c = motionEvent2.getEventTime();
                            jj1.f7027d = Double.NaN;
                        }
                    } else if (actionMasked == 6 && jj1.f7031h) {
                        int pointerId = motionEvent2.getPointerId(motionEvent2.getActionIndex());
                        if (pointerId == iArr[0]) {
                            iArr[0] = iArr[1];
                            iArr[1] = -1;
                            if (!jj1.f7033j) {
                                jj1.f7033j = true;
                            }
                        } else if (pointerId == iArr[1]) {
                            iArr[1] = -1;
                            if (!jj1.f7033j) {
                                jj1.f7033j = true;
                            }
                        }
                    }
                } else if (jj1.f7031h) {
                    jj1.m3782a(motionEvent2);
                    if (!jj1.f7033j && c13893xZ1 != null) {
                        KJ1 kj1 = (KJ1) c13893xZ1.f60442b;
                        double d = kj1.f7856M;
                        double d2 = jj1.f7028e + d;
                        kj1.f7856M = d2;
                        long j = jj1.f7025b - jj1.f7026c;
                        if (j > 0) {
                            kj1.f7857N = (d2 - d) / j;
                        }
                        if (Math.abs(d2) >= 0.08726646259971647d && kj1.f50205f == 2) {
                            kj1.mo4104a(false);
                        }
                    }
                }
            } else if (jj1.f7031h) {
                jj1.f7033j = false;
                jj1.f7031h = false;
                if (c13893xZ1 != null) {
                    KJ1 kj12 = (KJ1) c13893xZ1.f60442b;
                    if (kj12.f50205f == 4) {
                        kj12.m31718k();
                    } else {
                        kj12.m31720m();
                    }
                }
            }
        }
        JJ1 jj12 = this.f7855L;
        if (jj12 != null) {
            PointF pointF = new PointF(jj12.f7029f, jj12.f7030g);
            C11953lg0 c11953lg0 = this.f50225z;
            if (c11953lg0 != null) {
                c11953lg0.m32260k(this.f50204e, pointF);
            } else {
                pointF.x = Float.NaN;
                pointF.y = Float.NaN;
            }
            this.f7858O = pointF.x;
            this.f7859P = pointF.y;
        }
        if (motionEvent2.getActionMasked() == 1 && this.f50205f == 2) {
            m31720m();
        }
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: y */
    public final void mo640y() {
        this.f7855L = null;
        this.f7858O = Float.NaN;
        this.f7859P = Float.NaN;
        mo4103B();
    }
}
