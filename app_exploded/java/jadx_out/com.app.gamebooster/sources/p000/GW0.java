package p000;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.C2991d;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GW0 extends RecyclerView.OnScrollListener {

    /* renamed from: a */
    public final /* synthetic */ C2991d f5044a;

    /* renamed from: b */
    public final /* synthetic */ HW0 f5045b;

    public GW0(HW0 hw0, C2991d c2991d) {
        this.f5045b = hw0;
        this.f5044a = c2991d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        HW0 hw0;
        C9485Pk1 c9485Pk1;
        int childAdapterPosition;
        if (i != 0 || (c9485Pk1 = (hw0 = this.f5045b).f5824o) == null) {
            return;
        }
        View mo1645c = c9485Pk1.mo1645c((LinearLayoutManager) hw0.f5817h.getLayoutManager());
        if (mo1645c != null && (childAdapterPosition = recyclerView.getChildAdapterPosition(mo1645c)) != -1) {
            C2991d c2991d = this.f5044a;
            hw0.f5813d = c2991d.m16446a(childAdapterPosition);
            hw0.f5822m.setText(c2991d.m16446a(childAdapterPosition).m5854c());
            hw0.m3220n(childAdapterPosition);
        }
        hw0.m3219m();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        HW0 hw0 = this.f5045b;
        int m10299N0 = i < 0 ? ((LinearLayoutManager) hw0.f5817h.getLayoutManager()).m10299N0() : ((LinearLayoutManager) hw0.f5817h.getLayoutManager()).m10300O0();
        C9485Pk1 c9485Pk1 = hw0.f5824o;
        C2991d c2991d = this.f5044a;
        if (c9485Pk1 == null) {
            hw0.f5813d = c2991d.m16446a(m10299N0);
        }
        hw0.f5822m.setText(c2991d.m16446a(m10299N0).m5854c());
        hw0.m3220n(m10299N0);
    }
}
