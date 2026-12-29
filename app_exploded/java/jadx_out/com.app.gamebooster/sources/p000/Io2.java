package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.AbstractC1898j;
import androidx.recyclerview.widget.AbstractC1905q;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Io2 extends AbstractC1898j {

    /* renamed from: i */
    public final ArrayList f6615i = new ArrayList();

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final int getItemCount() {
        return this.f6615i.size();
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final void onBindViewHolder(AbstractC1905q abstractC1905q, int i) {
        Jo2 jo2 = (Jo2) abstractC1905q;
        AbstractC10379bz0.m10865q(jo2, "holder");
        View view = jo2.itemView;
        AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view;
        Object obj = this.f6615i.get(i);
        AbstractC10379bz0.m10864p(obj, "get(...)");
        View view2 = (View) obj;
        jo2.setIsRecyclable(false);
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view2.getParent() != null) {
            ViewParent parent = view2.getParent();
            AbstractC10379bz0.m10863o(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
            ((FrameLayout) parent).removeView(view2);
        }
        frameLayout.addView(view2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final AbstractC1905q onCreateViewHolder(ViewGroup viewGroup, int i) {
        AbstractC10379bz0.m10865q(viewGroup, "parent");
        int i2 = Jo2.f7431b;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setSaveEnabled(false);
        return new Jo2(frameLayout);
    }
}
