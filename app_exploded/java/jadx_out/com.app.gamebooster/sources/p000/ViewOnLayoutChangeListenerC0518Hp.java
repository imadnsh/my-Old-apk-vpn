package p000;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;

/* renamed from: Hp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnLayoutChangeListenerC0518Hp implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f5999a;

    /* renamed from: b */
    public final /* synthetic */ Object f6000b;

    public /* synthetic */ ViewOnLayoutChangeListenerC0518Hp(Object obj, int i) {
        this.f5999a = i;
        this.f6000b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.f5999a) {
            case 0:
                throw null;
            default:
                C8359wI c8359wI = (C8359wI) this.f6000b;
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = c8359wI.f5730p;
                View view2 = c8359wI.f5738x;
                if (view2.getWidth() > 1) {
                    Resources resources = c8359wI.getContext().getResources();
                    int paddingLeft = c8359wI.f5732r.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean z = c8359wI.getLayoutDirection() == 1;
                    int dimensionPixelSize = c8359wI.f5712O ? resources.getDimensionPixelSize(2131165226) + resources.getDimensionPixelSize(2131165225) : 0;
                    searchView$SearchAutoComplete.getDropDownBackground().getPadding(rect);
                    searchView$SearchAutoComplete.setDropDownHorizontalOffset(z ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                    searchView$SearchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                    return;
                }
                return;
        }
    }
}
