package com.swmansion.reanimated;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import com.swmansion.reanimated.NativeMethodsHelper;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import p000.AbstractC13263th0;
import p000.C10987fk0;
import p000.C12213nC1;
import p000.KB1;
import p000.ViewGroupOnHierarchyChangeListenerC8867Dz1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class NativeMethodsHelper {
    private static void computeBoundingBox(View view, int[] iArr) {
        RectF rectF = new RectF();
        rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, view.getWidth(), view.getHeight());
        mapRectFromViewToWindowCoords(view, rectF);
        iArr[0] = Math.round(rectF.left);
        iArr[1] = Math.round(rectF.top);
        iArr[2] = Math.round(rectF.right - rectF.left);
        iArr[3] = Math.round(rectF.bottom - rectF.top);
    }

    private static KB1 findScrollView(C12213nC1 c12213nC1) {
        for (int i = 0; i < c12213nC1.getChildCount(); i++) {
            if (c12213nC1.getChildAt(i) instanceof KB1) {
                return (KB1) c12213nC1.getChildAt(i);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$scrollTo$0(View view, int i, int i2) {
        ((ViewGroupOnHierarchyChangeListenerC8867Dz1) view).smoothScrollTo(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$scrollTo$1(View view, int i, int i2) {
        ((KB1) view).smoothScrollTo(i, i2);
    }

    private static void mapRectFromViewToWindowCoords(View view, RectF rectF) {
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.mapRect(rectF);
        }
        rectF.offset(view.getLeft(), view.getTop());
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            rectF.offset(-view2.getScrollX(), -view2.getScrollY());
            Matrix matrix2 = view2.getMatrix();
            if (!matrix2.isIdentity()) {
                matrix2.mapRect(rectF);
            }
            rectF.offset(view2.getLeft(), view2.getTop());
            parent = view2.getParent();
        }
    }

    public static float[] measure(View view) {
        View view2 = (View) C10987fk0.m29539L(view);
        if (view2 == null) {
            float[] fArr = new float[6];
            fArr[0] = -1234567.0f;
            return fArr;
        }
        int[] iArr = new int[4];
        computeBoundingBox(view2, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        computeBoundingBox(view, iArr);
        iArr[0] = iArr[0] - i;
        iArr[1] = iArr[1] - i2;
        float[] fArr2 = new float[6];
        fArr2[0] = AbstractC13263th0.m34702W(view.getLeft());
        fArr2[1] = AbstractC13263th0.m34702W(view.getTop());
        for (int i3 = 2; i3 < 6; i3++) {
            fArr2[i3] = AbstractC13263th0.m34702W(iArr[i3 - 2]);
        }
        return fArr2;
    }

    public static void scrollTo(final View view, double d, double d2, boolean z) {
        final int round = Math.round(AbstractC13263th0.m34703X((float) d));
        final int round2 = Math.round(AbstractC13263th0.m34703X((float) d2));
        boolean z2 = view instanceof ViewGroupOnHierarchyChangeListenerC8867Dz1;
        if (!z2) {
            if (view instanceof C12213nC1) {
                view = findScrollView((C12213nC1) view);
            }
            if (!(view instanceof KB1)) {
                AbstractC6925S.m30769z("REANIMATED", "NativeMethodsHelper: Unhandled scroll view type - allowed only {ReactScrollView, ReactHorizontalScrollView}");
                return;
            }
        }
        if (!z) {
            view.scrollTo(round, round2);
        } else if (z2) {
            final int i = 0;
            view.post(new Runnable() { // from class: e61
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            NativeMethodsHelper.lambda$scrollTo$0(view, round, round2);
                            break;
                        default:
                            NativeMethodsHelper.lambda$scrollTo$1(view, round, round2);
                            break;
                    }
                }
            });
        } else {
            final int i2 = 1;
            view.post(new Runnable() { // from class: e61
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            NativeMethodsHelper.lambda$scrollTo$0(view, round, round2);
                            break;
                        default:
                            NativeMethodsHelper.lambda$scrollTo$1(view, round, round2);
                            break;
                    }
                }
            });
        }
    }
}
