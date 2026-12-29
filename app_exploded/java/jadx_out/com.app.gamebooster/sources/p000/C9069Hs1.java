package p000;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* renamed from: Hs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9069Hs1 extends FrameLayout {

    /* renamed from: a */
    public Integer f6046a;

    /* renamed from: b */
    public boolean f6047b;

    /* renamed from: c */
    public boolean f6048c;

    /* renamed from: d */
    public double f6049d;

    /* renamed from: e */
    public ProgressBar f6050e;

    private final void setColor(ProgressBar progressBar) {
        Drawable indeterminateDrawable = progressBar.isIndeterminate() ? progressBar.getIndeterminateDrawable() : progressBar.getProgressDrawable();
        if (indeterminateDrawable == null) {
            return;
        }
        Integer num = this.f6046a;
        if (num != null) {
            indeterminateDrawable.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        } else {
            indeterminateDrawable.clearColorFilter();
        }
    }

    /* renamed from: a */
    public final void m3327a() {
        ProgressBar progressBar = this.f6050e;
        if (progressBar == null) {
            throw new JSApplicationIllegalArgumentException("setStyle() not called");
        }
        progressBar.setIndeterminate(this.f6047b);
        setColor(progressBar);
        progressBar.setProgress((int) (this.f6049d * 1000));
        progressBar.setVisibility(this.f6048c ? 0 : 4);
    }

    public final boolean getAnimating$ReactAndroid_release() {
        return this.f6048c;
    }

    public final Integer getColor$ReactAndroid_release() {
        return this.f6046a;
    }

    public final boolean getIndeterminate$ReactAndroid_release() {
        return this.f6047b;
    }

    public final double getProgress$ReactAndroid_release() {
        return this.f6049d;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        AbstractC10379bz0.m10865q(accessibilityNodeInfo, Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH);
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(2131362458);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    public final void setAnimating$ReactAndroid_release(boolean z) {
        this.f6048c = z;
    }

    public final void setColor$ReactAndroid_release(Integer num) {
        this.f6046a = num;
    }

    public final void setIndeterminate$ReactAndroid_release(boolean z) {
        this.f6047b = z;
    }

    public final void setProgress$ReactAndroid_release(double d) {
        this.f6049d = d;
    }

    public final void setStyle$ReactAndroid_release(String str) {
        ReactProgressBarViewManager.Companion.getClass();
        ProgressBar m35094a = C13517vB1.m35094a(C13517vB1.m35095b(str), getContext());
        m35094a.setMax(1000);
        this.f6050e = m35094a;
        removeAllViews();
        addView(this.f6050e, new ViewGroup.LayoutParams(-1, -1));
    }
}
