package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FZ0 extends C0297EX {

    /* renamed from: m */
    public final int f4309m;

    /* renamed from: n */
    public final int f4310n;

    /* renamed from: o */
    public InterfaceC13403uZ0 f4311o;

    /* renamed from: p */
    public C13566vZ0 f4312p;

    public FZ0(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f4309m = 21;
            this.f4310n = 22;
        } else {
            this.f4309m = 22;
            this.f4310n = 21;
        }
    }

    @Override // p000.C0297EX, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C12096mZ0 c12096mZ0;
        int i;
        int pointToPosition;
        int i2;
        if (this.f4311o != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                c12096mZ0 = (C12096mZ0) headerViewListAdapter.getWrappedAdapter();
            } else {
                c12096mZ0 = (C12096mZ0) adapter;
                i = 0;
            }
            C13566vZ0 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= c12096mZ0.getCount()) ? null : c12096mZ0.getItem(i2);
            C13566vZ0 c13566vZ0 = this.f4312p;
            if (c13566vZ0 != item) {
                MenuC12588pZ0 menuC12588pZ0 = c12096mZ0.f52564a;
                if (c13566vZ0 != null) {
                    this.f4311o.mo2664d(menuC12588pZ0, c13566vZ0);
                }
                this.f4312p = item;
                if (item != null) {
                    this.f4311o.mo2666p(menuC12588pZ0, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.f4309m) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.f4310n) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (C12096mZ0) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C12096mZ0) adapter).f52564a.m33300c(false);
        return true;
    }

    public void setHoverListener(InterfaceC13403uZ0 interfaceC13403uZ0) {
        this.f4311o = interfaceC13403uZ0;
    }

    @Override // p000.C0297EX, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
