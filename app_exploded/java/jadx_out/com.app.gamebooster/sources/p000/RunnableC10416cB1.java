package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.qmdeve.blurview.widget.BlurView;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Field;

/* renamed from: cB1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC10416cB1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22306a;

    /* renamed from: b */
    public final /* synthetic */ C10580dB1 f22307b;

    public /* synthetic */ RunnableC10416cB1(C10580dB1 c10580dB1, int i) {
        this.f22306a = i;
        this.f22307b = c10580dB1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.ViewParent] */
    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.f22306a;
        ViewGroup viewGroup2 = null;
        C10580dB1 c10580dB1 = this.f22307b;
        switch (i) {
            case 0:
                c10580dB1.f43226o = null;
                c10580dB1.m28795d();
                break;
            default:
                c10580dB1.f43227p = null;
                float[] fArr = C10580dB1.f43210q;
                BlurView blurView = c10580dB1.f43212a;
                if (blurView != null) {
                    ViewParent parent = c10580dB1.getParent();
                    while (true) {
                        if (parent != null) {
                            if (!parent.getClass().getName().equals("com.swmansion.rnscreens.Screen")) {
                                parent = parent.getParent();
                            } else if (parent instanceof ViewGroup) {
                                viewGroup = (ViewGroup) parent;
                            }
                        }
                    }
                    viewGroup = null;
                    if (viewGroup == null) {
                        ViewGroup viewGroup3 = c10580dB1.getParent();
                        while (true) {
                            if (viewGroup3 != null) {
                                if (!viewGroup3.getClass().getName().equals("com.facebook.react.ReactRootView")) {
                                    viewGroup3 = viewGroup3.getParent();
                                } else if (viewGroup3 instanceof ViewGroup) {
                                    viewGroup2 = viewGroup3;
                                }
                            }
                        }
                    } else {
                        viewGroup2 = viewGroup;
                    }
                    if (viewGroup2 != null) {
                        try {
                            View view = blurView.mDecorView;
                            ViewTreeObserver.OnPreDrawListener onPreDrawListener = blurView.preDrawListener;
                            if (view != null && onPreDrawListener != null) {
                                try {
                                    view.getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
                                } catch (Exception e) {
                                    e.getMessage();
                                }
                                blurView.mDecorView = viewGroup2;
                                viewGroup2.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
                                blurView.mDifferentRoot = !AbstractC10379bz0.m10859k(viewGroup2.getRootView(), blurView.getRootView());
                                try {
                                    Field declaredField = blurView.getClass().getSuperclass().getDeclaredField("mForceRedraw");
                                    declaredField.setAccessible(true);
                                    declaredField.setBoolean(blurView, true);
                                    break;
                                } catch (NoSuchFieldException e2) {
                                    AbstractC6925S.m30769z("ReactNativeProgressiveBlur", "Could not set mForceRedraw via reflection: " + e2.getMessage());
                                    return;
                                }
                            }
                        } catch (Exception e3) {
                            AbstractC6925S.m30769z("ReactNativeProgressiveBlur", "Failed to swap progressive blur root: " + e3.getMessage());
                        }
                    }
                }
                break;
        }
    }
}
