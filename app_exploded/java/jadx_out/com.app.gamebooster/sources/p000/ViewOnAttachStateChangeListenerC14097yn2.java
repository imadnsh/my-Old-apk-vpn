package p000;

import android.view.View;
import android.view.ViewParent;
import java.util.Iterator;

/* renamed from: yn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnAttachStateChangeListenerC14097yn2 implements View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f61421a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC7777o0 f61422b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC14097yn2(AbstractC7777o0 abstractC7777o0, int i) {
        this.f61421a = i;
        this.f61422b = abstractC7777o0;
    }

    /* renamed from: a */
    private final void m36214a(View view) {
    }

    /* renamed from: b */
    private final void m36215b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.f61421a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z;
        switch (this.f61421a) {
            case 0:
                this.f61422b.disposeComposition();
                break;
            default:
                AbstractC7777o0 abstractC7777o0 = this.f61422b;
                Iterator it = AbstractC13386uQ1.m34896m0(abstractC7777o0.getParent(), On2.f11135b).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            AbstractC10379bz0.m10865q(view2, "<this>");
                            Object tag = view2.getTag(2131362279);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z = true;
                            }
                        }
                    }
                }
                if (!z) {
                    abstractC7777o0.disposeComposition();
                    break;
                }
                break;
        }
    }
}
