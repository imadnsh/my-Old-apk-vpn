package p000;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;

/* renamed from: mf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7689mf extends ContentFrameLayout {

    /* renamed from: i */
    public final /* synthetic */ LayoutInflaterFactory2C7823of f52621i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7689mf(LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of, C8290vF c8290vF) {
        super(c8290vF, null);
        this.f52621i = layoutInflaterFactory2C7823of;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f52621i.m33047v(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = this.f52621i;
                layoutInflaterFactory2C7823of.m33046t(layoutInflaterFactory2C7823of.m33032A(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(AbstractC12602pe0.m33386y(i, getContext()));
    }
}
