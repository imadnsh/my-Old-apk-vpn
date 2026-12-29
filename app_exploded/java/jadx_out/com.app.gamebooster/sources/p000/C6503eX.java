package p000;

import android.graphics.Rect;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;

/* renamed from: eX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6503eX extends C0134C2 {

    /* renamed from: d */
    public final Rect f44168d = new Rect();

    /* renamed from: e */
    public final /* synthetic */ AbstractC7541kX f44169e;

    public C6503eX(AbstractC7541kX abstractC7541kX) {
        this.f44169e = abstractC7541kX;
    }

    @Override // p000.C0134C2
    /* renamed from: a */
    public final boolean mo987a(View view, AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            return this.f1542a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        accessibilityEvent.getText();
        AbstractC7541kX abstractC7541kX = this.f44169e;
        View m31978e = abstractC7541kX.m31978e();
        if (m31978e == null) {
            return true;
        }
        int m31980g = abstractC7541kX.m31980g(m31978e);
        abstractC7541kX.getClass();
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Gravity.getAbsoluteGravity(m31980g, abstractC7541kX.getLayoutDirection());
        return true;
    }

    @Override // p000.C0134C2
    /* renamed from: c */
    public final void mo989c(View view, AccessibilityEvent accessibilityEvent) {
        super.mo989c(view, accessibilityEvent);
        accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
    }

    @Override // p000.C0134C2
    /* renamed from: d */
    public final void mo990d(C1592Y2 c1592y2, View view) {
        AccessibilityNodeInfo accessibilityNodeInfo = c1592y2.f18207a;
        boolean z = AbstractC7541kX.f50898F;
        View.AccessibilityDelegate accessibilityDelegate = this.f1542a;
        if (z) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        } else {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, obtain);
            c1592y2.f18209c = -1;
            accessibilityNodeInfo.setSource(view);
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            Object parentForAccessibility = view.getParentForAccessibility();
            if (parentForAccessibility instanceof View) {
                c1592y2.f18208b = -1;
                accessibilityNodeInfo.setParent((View) parentForAccessibility);
            }
            Rect rect = this.f44168d;
            obtain.getBoundsInScreen(rect);
            c1592y2.m8369l(rect);
            accessibilityNodeInfo.setVisibleToUser(obtain.isVisibleToUser());
            accessibilityNodeInfo.setPackageName(obtain.getPackageName());
            c1592y2.m8371n(obtain.getClassName());
            c1592y2.m8375r(obtain.getContentDescription());
            accessibilityNodeInfo.setEnabled(obtain.isEnabled());
            accessibilityNodeInfo.setFocused(obtain.isFocused());
            accessibilityNodeInfo.setAccessibilityFocused(obtain.isAccessibilityFocused());
            accessibilityNodeInfo.setSelected(obtain.isSelected());
            c1592y2.m8360a(obtain.getActions());
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (AbstractC7541kX.m31970i(childAt)) {
                    accessibilityNodeInfo.addChild(childAt);
                }
            }
        }
        c1592y2.m8371n("androidx.drawerlayout.widget.DrawerLayout");
        accessibilityNodeInfo.setFocusable(false);
        accessibilityNodeInfo.setFocused(false);
        accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C1267T2.f14327e.f14342a);
        accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) C1267T2.f14328f.f14342a);
    }

    @Override // p000.C0134C2
    /* renamed from: f */
    public final boolean mo992f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        if (AbstractC7541kX.f50898F || AbstractC7541kX.m31970i(view)) {
            return this.f1542a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
        return false;
    }
}
