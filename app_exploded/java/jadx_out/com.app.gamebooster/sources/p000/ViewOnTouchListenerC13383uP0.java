package p000;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: uP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ViewOnTouchListenerC13383uP0 implements View.OnTouchListener {

    /* renamed from: r */
    public static final int f58413r = ViewConfiguration.getTapTimeout();

    /* renamed from: a */
    public final C0311Ek f58414a;

    /* renamed from: b */
    public final AccelerateInterpolator f58415b;

    /* renamed from: c */
    public final C0297EX f58416c;

    /* renamed from: d */
    public RunnableC1464W3 f58417d;

    /* renamed from: e */
    public final float[] f58418e;

    /* renamed from: f */
    public final float[] f58419f;

    /* renamed from: g */
    public final int f58420g;

    /* renamed from: h */
    public final int f58421h;

    /* renamed from: i */
    public final float[] f58422i;

    /* renamed from: j */
    public final float[] f58423j;

    /* renamed from: k */
    public final float[] f58424k;

    /* renamed from: l */
    public boolean f58425l;

    /* renamed from: m */
    public boolean f58426m;

    /* renamed from: n */
    public boolean f58427n;

    /* renamed from: o */
    public boolean f58428o;

    /* renamed from: p */
    public boolean f58429p;

    /* renamed from: q */
    public final C0297EX f58430q;

    public ViewOnTouchListenerC13383uP0(C0297EX c0297ex) {
        C0311Ek c0311Ek = new C0311Ek();
        c0311Ek.f3617e = Long.MIN_VALUE;
        c0311Ek.f3619g = -1L;
        c0311Ek.f3618f = 0L;
        this.f58414a = c0311Ek;
        this.f58415b = new AccelerateInterpolator();
        float[] fArr = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.f58418e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f58419f = fArr2;
        float[] fArr3 = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.f58422i = fArr3;
        float[] fArr4 = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.f58423j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f58424k = fArr5;
        this.f58416c = c0297ex;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.f58420g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f58421h = f58413r;
        c0311Ek.f3613a = 500;
        c0311Ek.f3614b = 500;
        this.f58430q = c0297ex;
    }

    /* renamed from: b */
    public static float m34883b(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float m34884a(float r4, float r5, float r6, int r7) {
        /*
            r3 = this;
            float[] r0 = r3.f58418e
            r0 = r0[r7]
            float[] r1 = r3.f58419f
            r1 = r1[r7]
            float r0 = r0 * r5
            r2 = 0
            float r0 = m34883b(r0, r2, r1)
            float r1 = r3.m34885c(r4, r0)
            float r5 = r5 - r4
            float r4 = r3.m34885c(r5, r0)
            float r4 = r4 - r1
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.f58415b
            if (r5 >= 0) goto L25
            float r4 = -r4
            float r4 = r0.getInterpolation(r4)
            float r4 = -r4
            goto L2d
        L25:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 <= 0) goto L36
            float r4 = r0.getInterpolation(r4)
        L2d:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = m34883b(r4, r5, r0)
            goto L37
        L36:
            r4 = r2
        L37:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.f58422i
            r0 = r0[r7]
            float[] r1 = r3.f58423j
            r1 = r1[r7]
            float[] r2 = r3.f58424k
            r7 = r2[r7]
            float r0 = r0 * r6
            if (r5 <= 0) goto L51
            float r4 = r4 * r0
            float r4 = m34883b(r4, r1, r7)
            return r4
        L51:
            float r4 = -r4
            float r4 = r4 * r0
            float r4 = m34883b(r4, r1, r7)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnTouchListenerC13383uP0.m34884a(float, float, float, int):float");
    }

    /* renamed from: c */
    public final float m34885c(float f, float f2) {
        if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            int i = this.f58420g;
            if (i == 0 || i == 1) {
                if (f < f2) {
                    if (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        return 1.0f - (f / f2);
                    }
                    if (this.f58428o && i == 1) {
                        return 1.0f;
                    }
                }
            } else if (i == 2 && f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return f / (-f2);
            }
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: d */
    public final void m34886d() {
        int i = 0;
        if (this.f58426m) {
            this.f58428o = false;
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        C0311Ek c0311Ek = this.f58414a;
        int i2 = (int) (currentAnimationTimeMillis - c0311Ek.f3617e);
        int i3 = c0311Ek.f3614b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        c0311Ek.f3621i = i;
        c0311Ek.f3620h = c0311Ek.m1955a(currentAnimationTimeMillis);
        c0311Ek.f3619g = currentAnimationTimeMillis;
    }

    /* renamed from: e */
    public final boolean m34887e() {
        C0297EX c0297ex;
        int count;
        C0311Ek c0311Ek = this.f58414a;
        float f = c0311Ek.f3616d;
        int abs = (int) (f / Math.abs(f));
        Math.abs(c0311Ek.f3615c);
        if (abs != 0 && (count = (c0297ex = this.f58430q).getCount()) != 0) {
            int childCount = c0297ex.getChildCount();
            int firstVisiblePosition = c0297ex.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && c0297ex.getChildAt(0).getTop() >= 0)) : !(i >= count && c0297ex.getChildAt(childCount - 1).getBottom() <= c0297ex.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f58429p
            r1 = 0
            if (r0 != 0) goto L7
            goto L7d
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7d
        L17:
            r7.m34886d()
            return r1
        L1b:
            r7.f58427n = r2
            r7.f58425l = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            EX r4 = r7.f58416c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.m34884a(r0, r3, r5, r1)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.m34884a(r9, r8, r3, r2)
            Ek r9 = r7.f58414a
            r9.f3615c = r0
            r9.f3616d = r8
            boolean r8 = r7.f58428o
            if (r8 != 0) goto L7d
            boolean r8 = r7.m34887e()
            if (r8 == 0) goto L7d
            W3 r8 = r7.f58417d
            if (r8 != 0) goto L61
            W3 r8 = new W3
            r9 = 7
            r8.<init>(r7, r9)
            r7.f58417d = r8
        L61:
            r7.f58428o = r2
            r7.f58426m = r2
            boolean r8 = r7.f58425l
            if (r8 != 0) goto L76
            int r8 = r7.f58421h
            if (r8 <= 0) goto L76
            W3 r9 = r7.f58417d
            long r5 = (long) r8
            java.util.WeakHashMap r8 = p000.AbstractC13935xn2.f60606a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7b
        L76:
            W3 r8 = r7.f58417d
            r8.run()
        L7b:
            r7.f58425l = r2
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnTouchListenerC13383uP0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
