package p000;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* renamed from: df */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6447df extends AbstractC14007yB2 {

    /* renamed from: i */
    public final /* synthetic */ int f43512i;

    /* renamed from: j */
    public final /* synthetic */ Object f43513j;

    public /* synthetic */ C6447df(Object obj, int i) {
        this.f43512i = i;
        this.f43513j = obj;
    }

    @Override // p000.AbstractC14007yB2, p000.Mo2
    /* renamed from: b */
    public void mo4825b() {
        int i = this.f43512i;
        Object obj = this.f43513j;
        switch (i) {
            case 0:
                ((RunnableC2032cf) obj).f22694b.f54175v.setVisibility(0);
                break;
            case 1:
                LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) obj;
                layoutInflaterFactory2C7823of.f54175v.setVisibility(0);
                if (layoutInflaterFactory2C7823of.f54175v.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C7823of.f54175v.getParent();
                    WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                    AbstractC12302nn2.m32815c(view);
                    break;
                }
                break;
        }
    }

    @Override // p000.Mo2
    /* renamed from: c */
    public final void mo4826c() {
        int i = this.f43512i;
        Object obj = this.f43513j;
        switch (i) {
            case 0:
                LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = ((RunnableC2032cf) obj).f22694b;
                layoutInflaterFactory2C7823of.f54175v.setAlpha(1.0f);
                layoutInflaterFactory2C7823of.f54178y.m4194d(null);
                layoutInflaterFactory2C7823of.f54178y = null;
                break;
            case 1:
                LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of2 = (LayoutInflaterFactory2C7823of) obj;
                layoutInflaterFactory2C7823of2.f54175v.setAlpha(1.0f);
                layoutInflaterFactory2C7823of2.f54178y.m4194d(null);
                layoutInflaterFactory2C7823of2.f54178y = null;
                break;
            default:
                LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of3 = (LayoutInflaterFactory2C7823of) ((C10251bA2) obj).f21692b;
                layoutInflaterFactory2C7823of3.f54175v.setVisibility(8);
                PopupWindow popupWindow = layoutInflaterFactory2C7823of3.f54176w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C7823of3.f54175v.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C7823of3.f54175v.getParent();
                    WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                    AbstractC12302nn2.m32815c(view);
                }
                layoutInflaterFactory2C7823of3.f54175v.m9385e();
                layoutInflaterFactory2C7823of3.f54178y.m4194d(null);
                layoutInflaterFactory2C7823of3.f54178y = null;
                ViewGroup viewGroup = layoutInflaterFactory2C7823of3.f54130B;
                WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                AbstractC12302nn2.m32815c(viewGroup);
                break;
        }
    }
}
