package p000;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.C1895g;
import androidx.recyclerview.widget.C1903o;

/* renamed from: Ok1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9431Ok1 extends C1895g {

    /* renamed from: q */
    public final /* synthetic */ C9485Pk1 f11096q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9431Ok1(C9485Pk1 c9485Pk1, Context context) {
        super(context);
        this.f11096q = c9485Pk1;
    }

    @Override // androidx.recyclerview.widget.C1895g
    /* renamed from: d */
    public final float mo3924d(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.C1895g
    /* renamed from: e */
    public final int mo5359e(int i) {
        return Math.min(100, super.mo5359e(i));
    }

    @Override // androidx.recyclerview.widget.C1895g
    /* renamed from: h */
    public final void mo5360h(View view, C1903o c1903o) {
        C9485Pk1 c9485Pk1 = this.f11096q;
        int[] mo5684b = c9485Pk1.mo5684b(c9485Pk1.f21488a.getLayoutManager(), view);
        int i = mo5684b[0];
        int i2 = mo5684b[1];
        int ceil = (int) Math.ceil(mo5359e(Math.max(Math.abs(i), Math.abs(i2))) / 0.3356d);
        if (ceil > 0) {
            c1903o.f21468a = i;
            c1903o.f21469b = i2;
            c1903o.f21470c = ceil;
            c1903o.f21472e = this.f21428j;
            c1903o.f21473f = true;
        }
    }
}
