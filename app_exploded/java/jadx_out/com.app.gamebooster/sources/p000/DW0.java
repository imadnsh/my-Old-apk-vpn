package p000;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.datepicker.C2991d;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DW0 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f2707a;

    /* renamed from: b */
    public final Object f2708b;

    /* renamed from: c */
    public final /* synthetic */ Object f2709c;

    public /* synthetic */ DW0(HW0 hw0, C2991d c2991d, int i) {
        this.f2707a = i;
        this.f2709c = hw0;
        this.f2708b = c2991d;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2707a) {
            case 0:
                HW0 hw0 = (HW0) this.f2709c;
                int m10299N0 = ((LinearLayoutManager) hw0.f5817h.getLayoutManager()).m10299N0();
                C2991d c2991d = (C2991d) this.f2708b;
                c2991d.f27115n = 2;
                hw0.m3216j(c2991d.m16446a(m10299N0 + 1));
                break;
            case 1:
                HW0 hw02 = (HW0) this.f2709c;
                int m10300O0 = ((LinearLayoutManager) hw02.f5817h.getLayoutManager()).m10300O0();
                C2991d c2991d2 = (C2991d) this.f2708b;
                c2991d2.f27115n = 1;
                hw02.m3216j(c2991d2.m16446a(m10300O0 - 1));
                break;
            default:
                C13576vc2 c13576vc2 = (C13576vc2) this.f2709c;
                Window.Callback callback = c13576vc2.f59214k;
                if (callback != null && c13576vc2.f59215l) {
                    callback.onMenuItemSelected(0, (C0136C3) this.f2708b);
                    break;
                }
                break;
        }
    }

    public DW0(C13576vc2 c13576vc2) {
        this.f2707a = 2;
        this.f2709c = c13576vc2;
        Context context = c13576vc2.f59204a.getContext();
        CharSequence charSequence = c13576vc2.f59211h;
        C0136C3 c0136c3 = new C0136C3();
        c0136c3.f1557e = 4096;
        c0136c3.f1559g = 4096;
        c0136c3.f1564l = null;
        c0136c3.f1565m = null;
        c0136c3.f1566n = false;
        c0136c3.f1567o = false;
        c0136c3.f1568p = 16;
        c0136c3.f1561i = context;
        c0136c3.f1553a = charSequence;
        this.f2708b = c0136c3;
    }
}
