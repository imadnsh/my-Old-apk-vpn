package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p000.C12555pI1;
import p000.C13566vZ0;
import p000.InterfaceC12424oZ0;
import p000.LZ0;
import p000.MenuC12588pZ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC12424oZ0, LZ0, AdapterView.OnItemClickListener {

    /* renamed from: b */
    public static final int[] f20397b = {R.attr.background, R.attr.divider};

    /* renamed from: a */
    public MenuC12588pZ0 f20398a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C12555pI1 m33194n = C12555pI1.m33194n(R.attr.listViewStyle, 0, context, attributeSet, f20397b);
        TypedArray typedArray = (TypedArray) m33194n.f54707c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(m33194n.m33197h(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(m33194n.m33197h(1));
        }
        m33194n.m33204p();
    }

    @Override // p000.LZ0
    /* renamed from: a */
    public final void mo4441a(MenuC12588pZ0 menuC12588pZ0) {
        this.f20398a = menuC12588pZ0;
    }

    @Override // p000.InterfaceC12424oZ0
    /* renamed from: c */
    public final boolean mo9378c(C13566vZ0 c13566vZ0) {
        return this.f20398a.m33306q(c13566vZ0, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        mo9378c((C13566vZ0) getAdapter().getItem(i));
    }
}
