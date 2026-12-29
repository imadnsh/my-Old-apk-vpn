package p000;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EW0 extends LinearLayoutManager {

    /* renamed from: E */
    public final /* synthetic */ int f3437E;

    /* renamed from: F */
    public final /* synthetic */ HW0 f3438F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EW0(HW0 hw0, int i, int i2) {
        super(i);
        this.f3438F = hw0;
        this.f3437E = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: A0 */
    public final void mo1900A0(RecyclerView recyclerView, int i) {
        C0661Ju c0661Ju = new C0661Ju(recyclerView.getContext());
        c0661Ju.f21419a = i;
        m10409B0(c0661Ju);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: D0 */
    public final void mo316D0(JE1 je1, int[] iArr) {
        int i = this.f3437E;
        HW0 hw0 = this.f3438F;
        if (i == 0) {
            iArr[0] = hw0.f5817h.getWidth();
            iArr[1] = hw0.f5817h.getWidth();
        } else {
            iArr[0] = hw0.f5817h.getHeight();
            iArr[1] = hw0.f5817h.getHeight();
        }
    }
}
