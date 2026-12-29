package p000;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: RT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1166RT extends AbstractC1126Qp {

    /* renamed from: a */
    public final DM1 f13130a;

    /* renamed from: b */
    public final View f13131b;

    /* renamed from: c */
    public float f13132c;

    /* renamed from: d */
    public float f13133d;

    /* renamed from: e */
    public float f13134e;

    /* renamed from: f */
    public final ValueAnimator f13135f;

    public C1166RT(DM1 dm1, C1098QT c1098qt, float f) {
        AbstractC10379bz0.m10865q(c1098qt, "viewToAnimate");
        this.f13130a = dm1;
        this.f13131b = c1098qt;
        this.f13132c = m6397c(dm1.getSheetLargestUndimmedDetentIndex());
        float m6397c = m6397c(C10987fk0.m29587r(dm1.getSheetLargestUndimmedDetentIndex() + 1, 0, dm1.getSheetDetents().f9369a.size() - 1));
        this.f13133d = m6397c;
        this.f13134e = m6397c - this.f13132c;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f);
        ofFloat.setDuration(1L);
        ofFloat.addUpdateListener(new C1551XP(this, 1));
        this.f13135f = ofFloat;
    }

    @Override // p000.AbstractC1126Qp
    /* renamed from: a */
    public final void mo3555a(View view, float f) {
        float f2 = this.f13132c;
        if (f2 >= f || f >= this.f13133d) {
            return;
        }
        this.f13135f.setCurrentFraction((f - f2) / this.f13134e);
    }

    @Override // p000.AbstractC1126Qp
    /* renamed from: b */
    public final void mo3556b(int i, View view) {
        if (i == 1 || i == 2) {
            DM1 dm1 = this.f13130a;
            this.f13132c = m6397c(dm1.getSheetLargestUndimmedDetentIndex());
            float m6397c = m6397c(C10987fk0.m29587r(dm1.getSheetLargestUndimmedDetentIndex() + 1, 0, dm1.getSheetDetents().f9369a.size() - 1));
            this.f13133d = m6397c;
            this.f13134e = m6397c - this.f13132c;
        }
    }

    /* renamed from: c */
    public final float m6397c(int i) {
        DM1 dm1 = this.f13130a;
        int size = dm1.getSheetDetents().f9369a.size();
        if (size == 1) {
            return (i == -1 || i != 0) ? -1.0f : 1.0f;
        }
        if (size == 2) {
            if (i != -1) {
                return i != 0 ? i != 1 ? -1.0f : 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            return -1.0f;
        }
        if (size != 3 || i == -1) {
            return -1.0f;
        }
        if (i == 0) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (i != 1) {
            return i != 2 ? -1.0f : 1.0f;
        }
        BottomSheetBehavior<DM1> sheetBehavior = dm1.getSheetBehavior();
        AbstractC10379bz0.m10862n(sheetBehavior);
        return sheetBehavior.f26976G;
    }
}
