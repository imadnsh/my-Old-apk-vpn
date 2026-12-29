package p000;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;

/* renamed from: iJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11413iJ1 extends View {

    /* renamed from: f */
    public static final int[] f47045f = {R.attr.state_pressed, R.attr.state_enabled};

    /* renamed from: g */
    public static final int[] f47046g = new int[0];

    /* renamed from: a */
    public Kj2 f47047a;

    /* renamed from: b */
    public Boolean f47048b;

    /* renamed from: c */
    public Long f47049c;

    /* renamed from: d */
    public RunnableC10740eA1 f47050d;

    /* renamed from: e */
    public InterfaceC13254te0 f47051e;

    private final void setRippleState(boolean z) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f47050d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.f47049c;
        long longValue = currentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (z || longValue >= 5) {
            int[] iArr = z ? f47045f : f47046g;
            Kj2 kj2 = this.f47047a;
            if (kj2 != null) {
                kj2.setState(iArr);
            }
        } else {
            RunnableC10740eA1 runnableC10740eA1 = new RunnableC10740eA1(this, 9);
            this.f47050d = runnableC10740eA1;
            postDelayed(runnableC10740eA1, 50L);
        }
        this.f47049c = Long.valueOf(currentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(C11413iJ1 c11413iJ1) {
        Kj2 kj2 = c11413iJ1.f47047a;
        if (kj2 != null) {
            kj2.setState(f47046g);
        }
        c11413iJ1.f47050d = null;
    }

    /* renamed from: b */
    public final void m30277b(C8959Fr1 c8959Fr1, boolean z, long j, int i, long j2, float f, InterfaceC13254te0 interfaceC13254te0) {
        if (this.f47047a == null || !Boolean.valueOf(z).equals(this.f47048b)) {
            Kj2 kj2 = new Kj2(z);
            setBackground(kj2);
            this.f47047a = kj2;
            this.f47048b = Boolean.valueOf(z);
        }
        Kj2 kj22 = this.f47047a;
        AbstractC10379bz0.m10862n(kj22);
        this.f47051e = interfaceC13254te0;
        m30280e(f, i, j, j2);
        if (z) {
            kj22.setHotspot(C13089sd1.m34279d(c8959Fr1.f4574a), C13089sd1.m34280e(c8959Fr1.f4574a));
        } else {
            kj22.setHotspot(kj22.getBounds().centerX(), kj22.getBounds().centerY());
        }
        setRippleState(true);
    }

    /* renamed from: c */
    public final void m30278c() {
        this.f47051e = null;
        RunnableC10740eA1 runnableC10740eA1 = this.f47050d;
        if (runnableC10740eA1 != null) {
            removeCallbacks(runnableC10740eA1);
            RunnableC10740eA1 runnableC10740eA12 = this.f47050d;
            AbstractC10379bz0.m10862n(runnableC10740eA12);
            runnableC10740eA12.run();
        } else {
            Kj2 kj2 = this.f47047a;
            if (kj2 != null) {
                kj2.setState(f47046g);
            }
        }
        Kj2 kj22 = this.f47047a;
        if (kj22 == null) {
            return;
        }
        kj22.setVisible(false, false);
        unscheduleDrawable(kj22);
    }

    /* renamed from: d */
    public final void m30279d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            m30278c();
        }
    }

    /* renamed from: e */
    public final void m30280e(float f, int i, long j, long j2) {
        Kj2 kj2 = this.f47047a;
        if (kj2 == null) {
            return;
        }
        Integer num = kj2.f8150c;
        if (num == null || num.intValue() != i) {
            kj2.f8150c = Integer.valueOf(i);
            kj2.setRadius(i);
        }
        if (Build.VERSION.SDK_INT < 28) {
            f *= 2;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        long m36408b = C8604zz.m36408b(f, j2);
        C8604zz c8604zz = kj2.f8149b;
        if (!(c8604zz == null ? false : C8604zz.m36409c(c8604zz.f62156a, m36408b))) {
            kj2.f8149b = new C8604zz(m36408b);
            kj2.setColor(ColorStateList.valueOf(AbstractC14007yB2.m36023a0(m36408b)));
        }
        Rect rect = new Rect(0, 0, C10987fk0.m29576l0(C12417oV1.m33005d(j)), C10987fk0.m29576l0(C12417oV1.m33003b(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        kj2.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        InterfaceC13254te0 interfaceC13254te0 = this.f47051e;
        if (interfaceC13254te0 != null) {
            interfaceC13254te0.invoke();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
