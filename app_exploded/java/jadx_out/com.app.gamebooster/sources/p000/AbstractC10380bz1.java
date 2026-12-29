package p000;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: bz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10380bz1 {

    /* renamed from: a */
    public static final Rect f22189a = new Rect();

    /* renamed from: a */
    public static final void m10875a(ViewGroup viewGroup, Rect rect) {
        AbstractC10379bz0.m10865q(rect, "outputRect");
        ViewParent parent = viewGroup.getParent();
        if (parent == null) {
            rect.setEmpty();
            return;
        }
        if (parent instanceof InterfaceC10217az1) {
            InterfaceC10217az1 interfaceC10217az1 = (InterfaceC10217az1) parent;
            if (interfaceC10217az1.getRemoveClippedSubviews()) {
                Rect rect2 = f22189a;
                interfaceC10217az1.getClippingRect(rect2);
                if (!rect2.intersect(viewGroup.getLeft(), viewGroup.getTop() + ((int) viewGroup.getTranslationY()), viewGroup.getRight(), viewGroup.getBottom() + ((int) viewGroup.getTranslationY()))) {
                    rect.setEmpty();
                    return;
                }
                rect2.offset(-viewGroup.getLeft(), -viewGroup.getTop());
                rect2.offset(-((int) viewGroup.getTranslationX()), -((int) viewGroup.getTranslationY()));
                rect2.offset(viewGroup.getScrollX(), viewGroup.getScrollY());
                rect.set(rect2);
                return;
            }
        }
        viewGroup.getDrawingRect(rect);
    }
}
