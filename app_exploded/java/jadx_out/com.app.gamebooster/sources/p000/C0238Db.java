package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p003ui.node.LayoutNode;
import java.util.HashMap;

/* renamed from: Db */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0238Db extends ViewGroup {

    /* renamed from: a */
    public final HashMap f2771a;

    /* renamed from: b */
    public final HashMap f2772b;

    public C0238Db(Context context) {
        super(context);
        setClipChildren(false);
        this.f2771a = new HashMap();
        this.f2772b = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<AbstractC8515yb, LayoutNode> getHolderToLayoutNode() {
        return this.f2771a;
    }

    public final HashMap<LayoutNode, AbstractC8515yb> getLayoutNodeToHolder() {
        return this.f2772b;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (AbstractC8515yb abstractC8515yb : this.f2771a.keySet()) {
            abstractC8515yb.layout(abstractC8515yb.getLeft(), abstractC8515yb.getTop(), abstractC8515yb.getRight(), abstractC8515yb.getBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (!(View.MeasureSpec.getMode(i) == 1073741824)) {
            AbstractC13145sw0.m34490a("widthMeasureSpec should be EXACTLY");
        }
        if (!(View.MeasureSpec.getMode(i2) == 1073741824)) {
            AbstractC13145sw0.m34490a("heightMeasureSpec should be EXACTLY");
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        for (AbstractC8515yb abstractC8515yb : this.f2771a.keySet()) {
            int i4 = abstractC8515yb.f61280v;
            if (i4 != Integer.MIN_VALUE && (i3 = abstractC8515yb.f61281w) != Integer.MIN_VALUE) {
                abstractC8515yb.measure(i4, i3);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutNode layoutNode = (LayoutNode) this.f2771a.get(childAt);
            if (childAt.isLayoutRequested() && layoutNode != null) {
                LayoutNode.m9457Y(layoutNode, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
