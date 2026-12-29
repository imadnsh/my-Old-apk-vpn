package p000;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: Mp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0858Mp extends AbstractC12361o71 {
    @Override // p000.AbstractC12361o71
    public int getMaxItemCount() {
        return 6;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i2) == 1073741824 || suggestedMinimumHeight <= 0) {
            i3 = i2;
        } else {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), getPaddingBottom() + getPaddingTop() + suggestedMinimumHeight), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i3);
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            setMeasuredDimension(getMeasuredWidth(), Math.max(getMeasuredHeight(), getPaddingBottom() + getPaddingTop() + getSuggestedMinimumHeight()));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        C0656Jp c0656Jp = (C0656Jp) getMenuView();
        if (c0656Jp.f7436f0 != z) {
            c0656Jp.setItemHorizontalTranslationEnabled(z);
            getPresenter().mo1914h(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(InterfaceC0727Kp interfaceC0727Kp) {
        setOnItemReselectedListener(interfaceC0727Kp);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(InterfaceC0793Lp interfaceC0793Lp) {
        setOnItemSelectedListener(interfaceC0793Lp);
    }
}
