package p000;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.vungle.ads.internal.protos.Sdk;

/* renamed from: Pa0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC9462Pa0 {

    /* renamed from: a */
    public static final int[] f11662a = new int[2];

    /* renamed from: b */
    public static final Rect f11663b = new Rect();

    /* renamed from: a */
    public static final C11403iE1 m5651a(View view, View view2) {
        int[] iArr = f11662a;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        view2.getLocationInWindow(iArr);
        int i3 = iArr[0];
        float f = i2 - iArr[1];
        view.getFocusedRect(f11663b);
        float f2 = (i - i3) + r1.left;
        return new C11403iE1(f2, r1.top + f, r1.width() + f2, f + r1.top + r1.height());
    }

    /* renamed from: b */
    public static final boolean m5652b(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return ((AndroidComposeView) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return findNextFocusFromRect != null ? findNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return findNextFocus != null ? findNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    /* renamed from: c */
    public static final Integer m5653c(int i) {
        if (i == 5) {
            return 33;
        }
        if (i == 6) {
            return Integer.valueOf(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE);
        }
        if (i == 3) {
            return 17;
        }
        if (i == 4) {
            return 66;
        }
        if (i == 1) {
            return 2;
        }
        return i == 2 ? 1 : null;
    }

    /* renamed from: d */
    public static final C9030Ha0 m5654d(int i) {
        if (i == 1) {
            return new C9030Ha0(2);
        }
        if (i == 2) {
            return new C9030Ha0(1);
        }
        if (i == 17) {
            return new C9030Ha0(3);
        }
        if (i == 33) {
            return new C9030Ha0(5);
        }
        if (i == 66) {
            return new C9030Ha0(4);
        }
        if (i != 130) {
            return null;
        }
        return new C9030Ha0(6);
    }
}
