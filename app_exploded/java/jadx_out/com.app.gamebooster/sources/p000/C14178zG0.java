package p000;

import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.WindowInsetsAnimationController;
import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;

/* renamed from: zG0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14178zG0 extends TC1 {

    /* renamed from: a */
    public final S92 f61734a;

    /* renamed from: b */
    public boolean f61735b;

    /* renamed from: c */
    public float f61736c;

    /* renamed from: d */
    public float f61737d;

    /* renamed from: e */
    public int f61738e;

    /* renamed from: f */
    public int f61739f;

    /* renamed from: g */
    public int f61740g;

    /* renamed from: h */
    public C12665pz0 f61741h;

    /* renamed from: i */
    public boolean f61742i;

    /* renamed from: j */
    public boolean f61743j;

    /* renamed from: k */
    public final Rect f61744k;

    /* renamed from: l */
    public final C11569jG0 f61745l;

    /* renamed from: m */
    public VelocityTracker f61746m;

    public C14178zG0(S92 s92) {
        super(s92);
        this.f61734a = s92;
        this.f61741h = new C12665pz0(1);
        this.f61743j = true;
        this.f61744k = new Rect();
        this.f61745l = new C11569jG0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        r0 = r0.getBounds();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getWindowHeight() {
        /*
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L29
            S92 r0 = r2.f61734a
            com.facebook.react.bridge.ReactApplicationContext r0 = r0.f13719a
            android.app.Activity r0 = r0.getCurrentActivity()
            if (r0 == 0) goto L1b
            android.view.WindowManager r0 = r0.getWindowManager()
            if (r0 == 0) goto L1b
            android.view.WindowMetrics r0 = p000.AbstractC1204S2.m6587k(r0)
            goto L1c
        L1b:
            r0 = 0
        L1c:
            if (r0 == 0) goto L29
            android.graphics.Rect r0 = p000.AbstractC12537pA2.m33151d(r0)
            if (r0 == 0) goto L29
            int r0 = r0.height()
            return r0
        L29:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14178zG0.getWindowHeight():int");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Insets shownStateInsets;
        Insets hiddenStateInsets;
        float currentFraction;
        C9670Sw0 mo2445g;
        if (this.f61746m == null) {
            this.f61746m = VelocityTracker.obtain();
        }
        Integer valueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        Rect rect = this.f61744k;
        if (valueOf != null && valueOf.intValue() == 0) {
            VelocityTracker velocityTracker = this.f61746m;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            this.f61736c = motionEvent.getX();
            this.f61737d = motionEvent.getY();
            AbstractC13263th0.m34722m(this, rect);
            this.f61738e = rect.top;
        } else {
            C11569jG0 c11569jG0 = this.f61745l;
            if (valueOf != null && valueOf.intValue() == 2) {
                AbstractC13263th0.m34722m(this, rect);
                int i = rect.top - this.f61738e;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.offsetLocation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i);
                VelocityTracker velocityTracker2 = this.f61746m;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(obtain);
                }
                float x = obtain.getX() - this.f61736c;
                float y = obtain.getY() - this.f61737d;
                if (!this.f61735b) {
                    this.f61735b = Math.abs(y) > Math.abs(x) && Math.abs(y) >= ((float) ViewConfiguration.get(getContext()).getScaledTouchSlop());
                }
                if (this.f61735b) {
                    if (((C13953xt2) c11569jG0.f49897b) != null) {
                        if (this.f61739f == 0) {
                            this.f61739f = c11569jG0.m31471t();
                        }
                        int m33460a = this.f61741h.m33460a(C10987fk0.m29576l0(y), getWindowHeight() - ((int) motionEvent.getRawY()), c11569jG0.m31471t(), this.f61740g);
                        if (m33460a != 0) {
                            C13953xt2 c13953xt2 = (C13953xt2) c11569jG0.f49897b;
                            if (c13953xt2 == null) {
                                throw new IllegalStateException("Current WindowInsetsAnimationController is null.This should only be called if isAnimationInProgress() returns true");
                            }
                            AbstractC8978Ga2.f5104k = true;
                            c11569jG0.m31473v(c13953xt2.m35892b().f14255d - m33460a);
                        }
                    } else if (((CancellationSignal) c11569jG0.f49898c) == null) {
                        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                        Qt2 m33688a = AbstractC12794qn2.m33688a(this);
                        if (this.f61741h.m33460a(C10987fk0.m29576l0(y), getWindowHeight() - ((int) motionEvent.getRawY()), (m33688a == null || (mo2445g = m33688a.f12764a.mo2445g(8)) == null) ? 0 : mo2445g.f14255d, this.f61740g) != 0) {
                            if (m33688a != null && m33688a.f12764a.mo2450q(8)) {
                                r4 = true;
                            }
                            if (y >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? !(y <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || !r4 || !this.f61743j) : !(r4 || !this.f61742i)) {
                                c11569jG0.m31464G(this, null);
                            }
                        }
                    }
                    this.f61737d = motionEvent.getY();
                    this.f61736c = motionEvent.getX();
                    this.f61738e = rect.top;
                }
            } else if (valueOf != null && valueOf.intValue() == 1) {
                VelocityTracker velocityTracker3 = this.f61746m;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
                VelocityTracker velocityTracker4 = this.f61746m;
                if (velocityTracker4 != null) {
                    velocityTracker4.computeCurrentVelocity(500);
                }
                VelocityTracker velocityTracker5 = this.f61746m;
                Float valueOf2 = velocityTracker5 != null ? Float.valueOf(velocityTracker5.getYVelocity()) : null;
                if (((C13953xt2) c11569jG0.f49897b) != null && this.f61739f == c11569jG0.m31471t()) {
                    valueOf2 = null;
                }
                C13953xt2 c13953xt22 = (C13953xt2) c11569jG0.f49897b;
                if (c13953xt22 == null) {
                    CancellationSignal cancellationSignal = (CancellationSignal) c11569jG0.f49898c;
                    if (cancellationSignal != null) {
                        cancellationSignal.cancel();
                    }
                } else {
                    Q22 q22 = c13953xt22.f60727a;
                    AbstractC8978Ga2.f5104k = false;
                    int i2 = c13953xt22.m35892b().f14255d;
                    shownStateInsets = ((WindowInsetsAnimationController) q22.f12171a).getShownStateInsets();
                    int i3 = C9670Sw0.m6814d(shownStateInsets).f14255d;
                    hiddenStateInsets = ((WindowInsetsAnimationController) q22.f12171a).getHiddenStateInsets();
                    int i4 = C9670Sw0.m6814d(hiddenStateInsets).f14255d;
                    if (valueOf2 != null) {
                        c11569jG0.m31465m(valueOf2.floatValue() < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, valueOf2);
                    } else if (i2 == i3) {
                        c13953xt22.m35891a(true);
                    } else if (i2 == i4) {
                        c13953xt22.m35891a(false);
                    } else {
                        currentFraction = ((WindowInsetsAnimationController) q22.f12171a).getCurrentFraction();
                        if (currentFraction >= 0.15f) {
                            c11569jG0.m31465m(!c11569jG0.f49896a, null);
                        } else {
                            c11569jG0.m31465m(c11569jG0.f49896a, null);
                        }
                    }
                }
                m36302i();
            } else if (valueOf != null && valueOf.intValue() == 3) {
                C13953xt2 c13953xt23 = (C13953xt2) c11569jG0.f49897b;
                if (c13953xt23 != null) {
                    c13953xt23.m35891a(c11569jG0.f49896a);
                }
                CancellationSignal cancellationSignal2 = (CancellationSignal) c11569jG0.f49898c;
                if (cancellationSignal2 != null) {
                    cancellationSignal2.cancel();
                }
                JY1 jy1 = (JY1) c11569jG0.f49901f;
                if (jy1 != null) {
                    jy1.m3827b();
                }
                c11569jG0.m31459B();
                m36302i();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i */
    public final void m36302i() {
        this.f61735b = false;
        this.f61736c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f61737d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f61738e = 0;
        this.f61739f = 0;
        this.f61744k.setEmpty();
        VelocityTracker velocityTracker = this.f61746m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f61746m = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final void setInterpolator(String str) {
        AbstractC10379bz0.m10865q(str, "interpolator");
        C12665pz0 c12665pz0 = (C12665pz0) AG0.f130a.get(str);
        if (c12665pz0 == null) {
            c12665pz0 = new C12665pz0(1);
        }
        this.f61741h = c12665pz0;
    }

    public final void setOffset(double d) {
        this.f61740g = (int) (((float) d) * Resources.getSystem().getDisplayMetrics().density);
    }

    public final void setScrollKeyboardOffScreenWhenVisible(boolean z) {
        this.f61743j = z;
    }

    public final void setScrollKeyboardOnScreenWhenNotVisible(boolean z) {
        this.f61742i = z;
    }
}
