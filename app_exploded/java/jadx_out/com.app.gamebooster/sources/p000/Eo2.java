package p000;

import android.content.Context;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Eo2 extends RecyclerView {

    /* renamed from: a */
    public final /* synthetic */ Go2 f3727a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Eo2(Go2 go2, Context context) {
        super(context);
        this.f3727a = go2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        this.f3727a.f5278t.getClass();
        return super.getAccessibilityClassName();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        Go2 go2 = this.f3727a;
        accessibilityEvent.setFromIndex(go2.f5262d);
        accessibilityEvent.setToIndex(go2.f5262d);
        accessibilityEvent.setSource((Go2) go2.f5278t.f13112d);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f3727a.f5276r && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f3727a.f5276r && super.onTouchEvent(motionEvent);
    }
}
