package p000;

import android.os.Build;
import android.view.ViewConfiguration;

/* renamed from: qb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7968qb implements Bn2 {

    /* renamed from: a */
    public final ViewConfiguration f55677a;

    public C7968qb(ViewConfiguration viewConfiguration) {
        this.f55677a = viewConfiguration;
    }

    @Override // p000.Bn2
    /* renamed from: a */
    public final long mo850a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // p000.Bn2
    /* renamed from: b */
    public final long mo851b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // p000.Bn2
    /* renamed from: c */
    public final float mo852c() {
        int scaledHandwritingSlop;
        if (Build.VERSION.SDK_INT < 34) {
            return 2.0f;
        }
        scaledHandwritingSlop = this.f55677a.getScaledHandwritingSlop();
        return scaledHandwritingSlop;
    }

    @Override // p000.Bn2
    /* renamed from: e */
    public final float mo854e() {
        return this.f55677a.getScaledMaximumFlingVelocity();
    }

    @Override // p000.Bn2
    /* renamed from: f */
    public final float mo855f() {
        return this.f55677a.getScaledTouchSlop();
    }

    @Override // p000.Bn2
    /* renamed from: g */
    public final float mo856g() {
        int scaledHandwritingGestureLineMargin;
        if (Build.VERSION.SDK_INT < 34) {
            return 16.0f;
        }
        scaledHandwritingGestureLineMargin = this.f55677a.getScaledHandwritingGestureLineMargin();
        return scaledHandwritingGestureLineMargin;
    }
}
