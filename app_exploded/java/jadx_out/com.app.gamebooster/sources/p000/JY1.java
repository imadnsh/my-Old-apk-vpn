package p000;

import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.os.Build;
import android.os.CancellationSignal;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import android.view.WindowInsetsAnimationController;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JY1 {

    /* renamed from: p */
    public static final C7745nY f7214p = new C7745nY(1);

    /* renamed from: q */
    public static final C7745nY f7215q = new C7745nY(2);

    /* renamed from: r */
    public static final C7745nY f7216r = new C7745nY(3);

    /* renamed from: s */
    public static final C7745nY f7217s = new C7745nY(4);

    /* renamed from: t */
    public static final C7745nY f7218t = new C7745nY(5);

    /* renamed from: u */
    public static final C7745nY f7219u = new C7745nY(0);

    /* renamed from: a */
    public float f7220a;

    /* renamed from: b */
    public float f7221b;

    /* renamed from: c */
    public boolean f7222c;

    /* renamed from: d */
    public final InterfaceC10781eT1 f7223d;

    /* renamed from: e */
    public final AbstractC0677K8 f7224e;

    /* renamed from: f */
    public boolean f7225f;

    /* renamed from: g */
    public float f7226g;

    /* renamed from: h */
    public float f7227h;

    /* renamed from: i */
    public long f7228i;

    /* renamed from: j */
    public float f7229j;

    /* renamed from: k */
    public final ArrayList f7230k;

    /* renamed from: l */
    public final ArrayList f7231l;

    /* renamed from: m */
    public KY1 f7232m;

    /* renamed from: n */
    public float f7233n;

    /* renamed from: o */
    public boolean f7234o;

    public JY1(C0510Hh c0510Hh) {
        this(c0510Hh, 0);
        this.f7232m = null;
        this.f7233n = Float.MAX_VALUE;
        this.f7234o = false;
    }

    /* renamed from: d */
    public static C1964bd m3825d() {
        ThreadLocal threadLocal = C1964bd.f21887i;
        if (threadLocal.get() == null) {
            threadLocal.set(new C1964bd(new C11197gz2(3, (byte) 0)));
        }
        return (C1964bd) threadLocal.get();
    }

    /* renamed from: a */
    public final void m3826a(float f) {
        if (this.f7225f) {
            this.f7233n = f;
            return;
        }
        if (this.f7232m == null) {
            this.f7232m = new KY1(f);
        }
        this.f7232m.f8040i = f;
        m3831g();
    }

    /* renamed from: b */
    public final void m3827b() {
        if (!m3825d().m10676a()) {
            throw new AndroidRuntimeException("Animations may only be canceled from the same thread as the animation handler");
        }
        if (this.f7225f) {
            m3828c(true);
        }
        float f = this.f7233n;
        if (f != Float.MAX_VALUE) {
            KY1 ky1 = this.f7232m;
            if (ky1 == null) {
                this.f7232m = new KY1(f);
            } else {
                ky1.f8040i = f;
            }
            this.f7233n = Float.MAX_VALUE;
        }
    }

    /* renamed from: c */
    public final void m3828c(boolean z) {
        Insets shownStateInsets;
        Insets hiddenStateInsets;
        float currentFraction;
        int i = 0;
        this.f7225f = false;
        C1964bd m3825d = m3825d();
        m3825d.f21888a.remove(this);
        ArrayList arrayList = m3825d.f21889b;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
            m3825d.f21893f = true;
        }
        this.f7228i = 0L;
        this.f7222c = false;
        while (true) {
            ArrayList arrayList2 = this.f7230k;
            if (i >= arrayList2.size()) {
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    if (arrayList2.get(size) == null) {
                        arrayList2.remove(size);
                    }
                }
                return;
            }
            if (arrayList2.get(i) != null) {
                C11243hG0 c11243hG0 = (C11243hG0) arrayList2.get(i);
                float f = this.f7221b;
                int i2 = c11243hG0.f46200a;
                Object obj = c11243hG0.f46201b;
                switch (i2) {
                    case 0:
                        C11569jG0 c11569jG0 = (C11569jG0) obj;
                        if (equals((JY1) c11569jG0.f49901f)) {
                            c11569jG0.f49901f = null;
                        }
                        C13953xt2 c13953xt2 = (C13953xt2) c11569jG0.f49897b;
                        if (c13953xt2 == null) {
                            CancellationSignal cancellationSignal = (CancellationSignal) c11569jG0.f49898c;
                            if (cancellationSignal != null) {
                                cancellationSignal.cancel();
                                break;
                            } else {
                                break;
                            }
                        } else {
                            Q22 q22 = c13953xt2.f60727a;
                            int i3 = c13953xt2.m35892b().f14255d;
                            shownStateInsets = ((WindowInsetsAnimationController) q22.f12171a).getShownStateInsets();
                            int i4 = C9670Sw0.m6814d(shownStateInsets).f14255d;
                            hiddenStateInsets = ((WindowInsetsAnimationController) q22.f12171a).getHiddenStateInsets();
                            int i5 = C9670Sw0.m6814d(hiddenStateInsets).f14255d;
                            if (i3 == i4) {
                                c13953xt2.m35891a(true);
                                break;
                            } else if (i3 == i5) {
                                c13953xt2.m35891a(false);
                                break;
                            } else {
                                currentFraction = ((WindowInsetsAnimationController) q22.f12171a).getCurrentFraction();
                                if (currentFraction >= 0.15f) {
                                    c13953xt2.m35891a(!c11569jG0.f49896a);
                                    break;
                                } else {
                                    c13953xt2.m35891a(c11569jG0.f49896a);
                                    break;
                                }
                            }
                        }
                    default:
                        Wd2 wd2 = (Wd2) obj;
                        C11949le2 c11949le2 = wd2.f17079h;
                        if (z) {
                            break;
                        } else {
                            C12732qP1 c12732qP1 = C12732qP1.f55505c;
                            if (f < 1.0f) {
                                long j = c11949le2.f22692z;
                                AbstractC10481ce2 m32246P = c11949le2.m32246P(0);
                                AbstractC10481ce2 abstractC10481ce2 = m32246P.f22686t;
                                m32246P.f22686t = null;
                                c11949le2.mo11094F(-1L, wd2.f17072a);
                                c11949le2.mo11094F(j, -1L);
                                wd2.f17072a = j;
                                Runnable runnable = wd2.f17078g;
                                if (runnable != null) {
                                    runnable.run();
                                }
                                c11949le2.f22688v.clear();
                                if (abstractC10481ce2 != null) {
                                    abstractC10481ce2.m11118y(abstractC10481ce2, c12732qP1, true);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                c11949le2.m11118y(c11949le2, c12732qP1, false);
                                break;
                            }
                        }
                }
            }
            i++;
        }
    }

    /* renamed from: e */
    public final void m3829e(float f) {
        ArrayList arrayList;
        this.f7224e.mo4070u0(this.f7223d, f);
        int i = 0;
        while (true) {
            arrayList = this.f7231l;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                Wd2 wd2 = (Wd2) arrayList.get(i);
                float f2 = this.f7221b;
                C11949le2 c11949le2 = wd2.f17079h;
                long max = Math.max(-1L, Math.min(c11949le2.f22692z + 1, Math.round(f2)));
                c11949le2.mo11094F(max, wd2.f17072a);
                wd2.f17072a = max;
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* renamed from: f */
    public final void m3830f() {
        if (this.f7232m.f8033b <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!m3825d().m10676a()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f7225f) {
            this.f7234o = true;
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [Zc, java.lang.Object] */
    /* renamed from: g */
    public final void m3831g() {
        float durationScale;
        KY1 ky1 = this.f7232m;
        if (ky1 == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d = (float) ky1.f8040i;
        if (d > this.f7226g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d < this.f7227h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double abs = Math.abs(this.f7229j * 0.75f);
        ky1.f8035d = abs;
        ky1.f8036e = abs * 62.5d;
        if (!m3825d().m10676a()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        boolean z = this.f7225f;
        if (z || z) {
            return;
        }
        this.f7225f = true;
        if (!this.f7222c) {
            this.f7221b = this.f7224e.mo4054P(this.f7223d);
        }
        float f = this.f7221b;
        if (f > this.f7226g || f < this.f7227h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        C1964bd m3825d = m3825d();
        ArrayList arrayList = m3825d.f21889b;
        if (arrayList.size() == 0) {
            ((Choreographer) m3825d.f21892e.f45979b).postFrameCallback(new ChoreographerFrameCallbackC1763ad(m3825d.f21891d, 0));
            if (Build.VERSION.SDK_INT >= 33) {
                durationScale = ValueAnimator.getDurationScale();
                m3825d.f21894g = durationScale;
                if (m3825d.f21895h == null) {
                    C9568Qz0 c9568Qz0 = new C9568Qz0();
                    c9568Qz0.f12838b = m3825d;
                    m3825d.f21895h = c9568Qz0;
                }
                final C9568Qz0 c9568Qz02 = m3825d.f21895h;
                if (((C1696Zc) c9568Qz02.f12837a) == null) {
                    ?? r2 = new ValueAnimator.DurationScaleChangeListener() { // from class: Zc
                        @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                        public final void onChanged(float f2) {
                            ((C1964bd) C9568Qz0.this.f12838b).f21894g = f2;
                        }
                    };
                    c9568Qz02.f12837a = r2;
                    ValueAnimator.registerDurationScaleChangeListener(r2);
                }
            }
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public JY1(C0510Hh c0510Hh, int i) {
        this.f7220a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f7221b = Float.MAX_VALUE;
        this.f7222c = false;
        this.f7225f = false;
        this.f7226g = Float.MAX_VALUE;
        this.f7227h = -3.4028235E38f;
        this.f7228i = 0L;
        this.f7230k = new ArrayList();
        this.f7231l = new ArrayList();
        this.f7223d = null;
        this.f7224e = new C7816oY(c0510Hh);
        this.f7229j = 1.0f;
    }

    public JY1(InterfaceC10781eT1 interfaceC10781eT1, AbstractC0677K8 abstractC0677K8) {
        this.f7220a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f7221b = Float.MAX_VALUE;
        this.f7222c = false;
        this.f7225f = false;
        this.f7226g = Float.MAX_VALUE;
        this.f7227h = -3.4028235E38f;
        this.f7228i = 0L;
        this.f7230k = new ArrayList();
        this.f7231l = new ArrayList();
        this.f7223d = interfaceC10781eT1;
        this.f7224e = abstractC0677K8;
        if (abstractC0677K8 != f7216r && abstractC0677K8 != f7217s && abstractC0677K8 != f7218t) {
            if (abstractC0677K8 == f7219u) {
                this.f7229j = 0.00390625f;
            } else if (abstractC0677K8 != f7214p && abstractC0677K8 != f7215q) {
                this.f7229j = 1.0f;
            } else {
                this.f7229j = 0.002f;
            }
        } else {
            this.f7229j = 0.1f;
        }
        this.f7232m = null;
        this.f7233n = Float.MAX_VALUE;
        this.f7234o = false;
    }
}
