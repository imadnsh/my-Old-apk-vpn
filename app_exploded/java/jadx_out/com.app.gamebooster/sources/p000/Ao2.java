package p000;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.AbstractC1900l;
import androidx.recyclerview.widget.C1901m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Ao2 extends LinearLayoutManager {

    /* renamed from: E */
    public final /* synthetic */ Go2 f522E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ao2(Go2 go2) {
        super(1);
        this.f522E = go2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: D0 */
    public final void mo316D0(JE1 je1, int[] iArr) {
        Go2 go2 = this.f522E;
        int offscreenPageLimit = go2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.mo316D0(je1, iArr);
            return;
        }
        int pageSize = go2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: V */
    public final void mo317V(C1901m c1901m, JE1 je1, C1592Y2 c1592y2) {
        super.mo317V(c1901m, je1, c1592y2);
        this.f522E.f5278t.getClass();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: X */
    public final void mo318X(C1901m c1901m, JE1 je1, View view, C1592Y2 c1592y2) {
        int i;
        int i2;
        Go2 go2 = (Go2) this.f522E.f5278t.f13112d;
        if (go2.getOrientation() == 1) {
            go2.f5265g.getClass();
            i = AbstractC1900l.m10401H(view);
        } else {
            i = 0;
        }
        if (go2.getOrientation() == 0) {
            go2.f5265g.getClass();
            i2 = AbstractC1900l.m10401H(view);
        } else {
            i2 = 0;
        }
        c1592y2.m8374q(Ow2.m5453v(i, 1, i2, 1, false));
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: i0 */
    public final boolean mo319i0(C1901m c1901m, JE1 je1, int i, Bundle bundle) {
        this.f522E.f5278t.getClass();
        return super.mo319i0(c1901m, je1, i, bundle);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: n0 */
    public final boolean mo320n0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }
}
