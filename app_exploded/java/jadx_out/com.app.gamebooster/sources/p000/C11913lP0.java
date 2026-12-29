package p000;

import android.view.View;
import android.widget.AdapterView;

/* renamed from: lP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11913lP0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: a */
    public final /* synthetic */ int f51550a;

    /* renamed from: b */
    public final /* synthetic */ Object f51551b;

    public /* synthetic */ C11913lP0(Object obj, int i) {
        this.f51550a = i;
        this.f51551b = obj;
    }

    /* renamed from: a */
    private final void m32211a(AdapterView adapterView) {
    }

    /* renamed from: b */
    private final void m32212b(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        C0297EX c0297ex;
        switch (this.f51550a) {
            case 0:
                if (i != -1 && (c0297ex = ((C12894rP0) this.f51551b).f56122c) != null) {
                    c0297ex.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((C8359wI) this.f51551b).m3087o(i);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i = this.f51550a;
    }
}
