package com.swmansion.reanimated.keyboard;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactApplicationContext;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p000.AbstractC10853et2;
import p000.AbstractC12631pn2;
import p000.AbstractC13935xn2;
import p000.C0367Fb;
import p000.Qt2;
import p000.RunnableC1578Xq;
import p000.RunnableC7710n;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class WindowsInsetsManager {
    private final Keyboard mKeyboard;
    private final NotifyAboutKeyboardChangeFunction mNotifyAboutKeyboardChange;
    private final WeakReference<ReactApplicationContext> mReactContext;
    private boolean mIsStatusBarTranslucent = false;
    private boolean mIsNavigationBarTranslucent = false;
    private final String MissingContextErrorMsg = "Unable to get reference to react activity";

    public WindowsInsetsManager(WeakReference<ReactApplicationContext> weakReference, Keyboard keyboard, NotifyAboutKeyboardChangeFunction notifyAboutKeyboardChangeFunction) {
        this.mReactContext = weakReference;
        this.mKeyboard = keyboard;
        this.mNotifyAboutKeyboardChange = notifyAboutKeyboardChangeFunction;
    }

    private Activity getCurrentActivity() {
        return this.mReactContext.get().getCurrentActivity();
    }

    private FrameLayout.LayoutParams getLayoutParams(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (this.mIsStatusBarTranslucent) {
            i = 0;
        }
        if (this.mIsNavigationBarTranslucent) {
            i2 = 0;
        }
        layoutParams.setMargins(0, i, 0, i2);
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateInsets$1(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = getLayoutParams(i, i2);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            AbstractC6925S.m30751h("Reanimated", "Unable to get reference to react activity");
        } else {
            currentActivity.getWindow().getDecorView().findViewById(2131361860).setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateWindowDecor$0(boolean z) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            AbstractC6925S.m30751h("Reanimated", "Unable to get reference to react activity");
        } else {
            AbstractC10853et2.m29216b(currentActivity.getWindow(), z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Qt2 onApplyWindowInsetsListener(View view, Qt2 qt2) {
        Qt2 m35851k = AbstractC13935xn2.m35851k(view, qt2);
        if (this.mKeyboard.getState() == KeyboardState.OPEN) {
            this.mKeyboard.updateHeight(qt2, this.mIsNavigationBarTranslucent);
            this.mNotifyAboutKeyboardChange.call();
        }
        setWindowInsets(m35851k);
        return m35851k;
    }

    private void setWindowInsets(Qt2 qt2) {
        updateInsets(qt2.f12764a.mo2445g(519).f14253b, qt2.f12764a.mo2445g(519).f14255d);
    }

    private void updateInsets(int i, int i2) {
        new Handler(Looper.getMainLooper()).post(new RunnableC1578Xq(i, i2, 1, this));
    }

    private void updateWindowDecor(boolean z) {
        new Handler(Looper.getMainLooper()).post(new RunnableC7710n(this, z, 10));
    }

    public void startObservingChanges(KeyboardAnimationCallback keyboardAnimationCallback, boolean z, boolean z2) {
        this.mIsStatusBarTranslucent = z;
        this.mIsNavigationBarTranslucent = z2;
        updateWindowDecor(false);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            AbstractC6925S.m30751h("Reanimated", "Unable to get reference to react activity");
            return;
        }
        View decorView = currentActivity.getWindow().getDecorView();
        C0367Fb c0367Fb = new C0367Fb(this, 7);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33424m(decorView, c0367Fb);
        AbstractC13935xn2.m35859s(decorView, keyboardAnimationCallback);
    }

    public void stopObservingChanges() {
        updateWindowDecor((this.mIsStatusBarTranslucent || this.mIsNavigationBarTranslucent) ? false : true);
        updateInsets(0, 0);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            AbstractC6925S.m30751h("Reanimated", "Unable to get reference to react activity");
            return;
        }
        View decorView = currentActivity.getWindow().getDecorView();
        AbstractC13935xn2.m35859s(decorView, null);
        AbstractC12631pn2.m33424m(decorView, null);
    }
}
