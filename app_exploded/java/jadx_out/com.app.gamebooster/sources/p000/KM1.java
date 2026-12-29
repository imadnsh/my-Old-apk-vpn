package p000;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KM1 extends TC1 {

    /* renamed from: a */
    public JM1 f7876a;

    public final JM1 getDelegate$react_native_screens_release() {
        return this.f7876a;
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        JM1 jm1 = this.f7876a;
        if (jm1 != null) {
            final DM1 dm1 = (DM1) jm1;
            int i5 = i4 - i2;
            BottomSheetBehavior<DM1> sheetBehavior = dm1.getSheetBehavior();
            if (Cg2.m1347s0(dm1) && Cg2.m1316c0(dm1) && sheetBehavior != null) {
                int i6 = sheetBehavior.f27018m;
                boolean z2 = i6 == 0;
                if (i6 != i5) {
                    if (z2) {
                        AbstractC6490eM.m29091u0(sheetBehavior, Integer.valueOf(i5), true, null);
                        dm1.requestLayout();
                        return;
                    }
                    if (!dm1.f2599A) {
                        int m1507f = dm1.m1507f(dm1.getTranslationY(), i5);
                        sheetBehavior.f27018m = m1507f;
                        dm1.layout(dm1.getLeft(), dm1.getBottom() - m1507f, dm1.getRight(), dm1.getBottom());
                        dm1.getParent().requestLayout();
                        dm1.m35981a(dm1.getWidth(), m1507f, dm1.getTop() + ((int) dm1.getTranslationY()));
                        return;
                    }
                    final float translationY = dm1.getTranslationY();
                    int m1507f2 = dm1.m1507f(translationY, i6);
                    final int m1507f3 = dm1.m1507f(translationY, i5);
                    float f = m1507f3 - m1507f2;
                    if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        return;
                    }
                    if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        dm1.animate().translationY(translationY - f).withStartAction(new RunnableC0042Ae(sheetBehavior, m1507f3, 12)).withEndAction(new Runnable() { // from class: xM1
                            @Override // java.lang.Runnable
                            public final void run() {
                                DM1 dm12 = DM1.this;
                                dm12.layout(dm12.getLeft(), dm12.getBottom() - m1507f3, dm12.getRight(), dm12.getBottom());
                                dm12.setTranslationY(translationY);
                                dm12.getParent().requestLayout();
                                dm12.m1506e();
                            }
                        }).start();
                    } else {
                        dm1.setTranslationY(dm1.getTranslationY() + f);
                        dm1.animate().translationY(translationY).withStartAction(new RunnableC6677hB(sheetBehavior, m1507f3, dm1, 8)).withEndAction(new RunnableC12687q61(dm1, 1)).start();
                    }
                }
            }
        }
    }

    public final void setDelegate$react_native_screens_release(JM1 jm1) {
        this.f7876a = jm1;
    }
}
