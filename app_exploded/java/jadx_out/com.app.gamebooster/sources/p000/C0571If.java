package p000;

import android.view.View;
import android.widget.AdapterView;

/* renamed from: If */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0571If implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f6516a;

    /* renamed from: b */
    public final /* synthetic */ Object f6517b;

    public /* synthetic */ C0571If(Object obj, int i) {
        this.f6516a = i;
        this.f6517b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        CharSequence convertSelectionToString;
        switch (this.f6516a) {
            case 0:
                C0717Kf c0717Kf = (C0717Kf) this.f6517b;
                C0913Nf c0913Nf = c0717Kf.f8097G;
                c0913Nf.setSelection(i);
                if (c0913Nf.getOnItemClickListener() != null) {
                    c0913Nf.performItemClick(view, i, c0717Kf.f8094D.getItemId(i));
                }
                c0717Kf.dismiss();
                break;
            case 1:
                C13397uW0 c13397uW0 = (C13397uW0) this.f6517b;
                C12894rP0 c12894rP0 = c13397uW0.f58496e;
                convertSelectionToString = c13397uW0.convertSelectionToString(i < 0 ? !c12894rP0.f56145z.isShowing() ? null : c12894rP0.f56122c.getSelectedItem() : c13397uW0.getAdapter().getItem(i));
                c13397uW0.setText(convertSelectionToString, false);
                AdapterView.OnItemClickListener onItemClickListener = c13397uW0.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !c12894rP0.f56145z.isShowing() ? null : c12894rP0.f56122c.getSelectedView();
                        i = !c12894rP0.f56145z.isShowing() ? -1 : c12894rP0.f56122c.getSelectedItemPosition();
                        j = !c12894rP0.f56145z.isShowing() ? Long.MIN_VALUE : c12894rP0.f56122c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(c12894rP0.f56122c, view, i, j);
                }
                c12894rP0.dismiss();
                break;
            default:
                ((C8359wI) this.f6517b).m3086n(i);
                break;
        }
    }
}
