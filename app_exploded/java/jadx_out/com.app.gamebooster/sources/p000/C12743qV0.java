package p000;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import java.lang.ref.WeakReference;

/* renamed from: qV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12743qV0 implements UIManagerListener {

    /* renamed from: a */
    public final FrameLayout f55621a;

    /* renamed from: b */
    public final boolean f55622b;

    /* renamed from: c */
    public C12580pV0 f55623c;

    /* renamed from: d */
    public WeakReference f55624d;

    /* renamed from: e */
    public Rect f55625e;

    /* renamed from: f */
    public boolean f55626f;

    public C12743qV0(FrameLayout frameLayout, boolean z) {
        this.f55621a = frameLayout;
        this.f55622b = z;
    }

    /* renamed from: a */
    public final void m33538a() {
        float y;
        int height;
        C12580pV0 c12580pV0 = this.f55623c;
        if (c12580pV0 == null) {
            return;
        }
        FrameLayout frameLayout = this.f55621a;
        TC1 tc1 = (TC1) frameLayout.getChildAt(0);
        if (tc1 == null) {
            return;
        }
        boolean z = this.f55622b;
        int scrollX = z ? frameLayout.getScrollX() : frameLayout.getScrollY();
        int childCount = tc1.getChildCount();
        for (int i = c12580pV0.f54853a; i < childCount; i++) {
            View childAt = tc1.getChildAt(i);
            if (z) {
                y = childAt.getX();
                height = childAt.getWidth();
            } else {
                y = childAt.getY();
                height = childAt.getHeight();
            }
            if (y + height > scrollX || i == tc1.getChildCount() - 1) {
                this.f55624d = new WeakReference(childAt);
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                this.f55625e = rect;
                return;
            }
        }
    }

    /* renamed from: b */
    public final UIManager m33539b() {
        FrameLayout frameLayout = this.f55621a;
        ReactContext reactContext = (ReactContext) frameLayout.getContext();
        if (reactContext == null) {
            throw new IllegalStateException("Required value was null.");
        }
        UIManager m4352H = LV1.m4352H(reactContext, AbstractC10351bp2.m10729a(frameLayout.getId()), true);
        if (m4352H != null) {
            return m4352H;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* renamed from: c */
    public final void m33540c() {
        if (this.f55626f) {
            return;
        }
        this.f55626f = true;
        m33539b().addUIManagerEventListener(this);
    }

    /* renamed from: d */
    public final void m33541d() {
        if (this.f55626f) {
            this.f55626f = false;
            m33539b().removeUIManagerEventListener(this);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didDispatchMountItems(UIManager uIManager) {
        AbstractC10379bz0.m10865q(uIManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didMountItems(UIManager uIManager) {
        AbstractC10379bz0.m10865q(uIManager, "uiManager");
        m33542e();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didScheduleMountItems(UIManager uIManager) {
        AbstractC10379bz0.m10865q(uIManager, "uiManager");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final void m33542e() {
        Rect rect;
        View view;
        C12580pV0 c12580pV0 = this.f55623c;
        if (c12580pV0 == null) {
            return;
        }
        Integer num = c12580pV0.f54854b;
        WeakReference weakReference = this.f55624d;
        if (weakReference == null || (rect = this.f55625e) == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        Rect rect2 = new Rect();
        view.getHitRect(rect2);
        boolean z = this.f55622b;
        FrameLayout frameLayout = this.f55621a;
        if (z) {
            int i = rect2.left - rect.left;
            if (i != 0) {
                int scrollX = frameLayout.getScrollX();
                UB1 ub1 = (UB1) frameLayout;
                ub1.mo1679a(i + scrollX, frameLayout.getScrollY());
                this.f55625e = rect2;
                if (num == null || scrollX > num.intValue()) {
                    return;
                }
                ub1.mo1680b(0, frameLayout.getScrollY());
                return;
            }
            return;
        }
        int i2 = rect2.top - rect.top;
        if (i2 != 0) {
            int scrollY = frameLayout.getScrollY();
            UB1 ub12 = (UB1) frameLayout;
            ub12.mo1679a(frameLayout.getScrollX(), i2 + scrollY);
            this.f55625e = rect2;
            if (num == null || scrollY > num.intValue()) {
                return;
            }
            ub12.mo1680b(frameLayout.getScrollX(), 0);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willDispatchViewUpdates(UIManager uIManager) {
        AbstractC10379bz0.m10865q(uIManager, "uiManager");
        UiThreadUtil.runOnUiThread(new RunnableC12416oV0(this, 0));
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willMountItems(UIManager uIManager) {
        AbstractC10379bz0.m10865q(uIManager, "uiManager");
        m33538a();
    }
}
