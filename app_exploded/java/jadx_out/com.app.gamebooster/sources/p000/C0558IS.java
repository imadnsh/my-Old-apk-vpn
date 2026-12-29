package p000;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import java.util.HashSet;

/* renamed from: IS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0558IS extends ArrayAdapter {

    /* renamed from: a */
    public final /* synthetic */ HashSet f6363a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0558IS(Activity activity, HashSet hashSet, String[] strArr) {
        super(activity, R.layout.simple_list_item_1, strArr);
        this.f6363a = hashSet;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "parent");
        View view2 = super.getView(i, view, viewGroup);
        AbstractC10379bz0.m10864p(view2, "getView(...)");
        view2.setEnabled(isEnabled(i));
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return !this.f6363a.contains(getItem(i));
    }
}
