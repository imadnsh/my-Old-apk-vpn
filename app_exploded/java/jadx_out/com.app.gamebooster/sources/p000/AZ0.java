package p000;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AZ0 implements UT1, IZ0, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public Rect f289a;

    /* renamed from: n */
    public static int m209n(ListAdapter listAdapter, Context context, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i2 = 0;
        int i3 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    @Override // p000.IZ0
    /* renamed from: d */
    public final boolean mo210d(C13566vZ0 c13566vZ0) {
        return false;
    }

    @Override // p000.IZ0
    public final int getId() {
        return 0;
    }

    @Override // p000.IZ0
    /* renamed from: j */
    public final boolean mo211j(C13566vZ0 c13566vZ0) {
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: k */
    public final void mo212k(Context context, MenuC12588pZ0 menuC12588pZ0) {
    }

    /* renamed from: l */
    public abstract void mo213l(MenuC12588pZ0 menuC12588pZ0);

    /* renamed from: o */
    public abstract void mo214o(View view);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C12096mZ0) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C12096mZ0) listAdapter).f52564a.m33306q((MenuItem) listAdapter.getItem(i), this, !(this instanceof ViewOnKeyListenerC0995Ou) ? 0 : 4);
    }

    /* renamed from: p */
    public abstract void mo215p(boolean z);

    /* renamed from: q */
    public abstract void mo216q(int i);

    /* renamed from: r */
    public abstract void mo217r(int i);

    /* renamed from: s */
    public abstract void mo218s(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: t */
    public abstract void mo219t(boolean z);

    /* renamed from: u */
    public abstract void mo220u(int i);
}
