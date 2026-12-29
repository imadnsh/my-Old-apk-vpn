package p000;

import android.view.View;
import androidx.recyclerview.widget.AbstractC1905q;
import androidx.recyclerview.widget.C1901m;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EO0 {

    /* renamed from: a */
    public boolean f3325a;

    /* renamed from: b */
    public int f3326b;

    /* renamed from: c */
    public int f3327c;

    /* renamed from: d */
    public int f3328d;

    /* renamed from: e */
    public int f3329e;

    /* renamed from: f */
    public int f3330f;

    /* renamed from: g */
    public int f3331g;

    /* renamed from: h */
    public int f3332h;

    /* renamed from: i */
    public int f3333i;

    /* renamed from: j */
    public int f3334j;

    /* renamed from: k */
    public List f3335k;

    /* renamed from: l */
    public boolean f3336l;

    /* renamed from: a */
    public final void m1879a(View view) {
        int layoutPosition;
        int size = this.f3335k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((AbstractC1905q) this.f3335k.get(i2)).itemView;
            AE1 ae1 = (AE1) view3.getLayoutParams();
            if (view3 != view && !ae1.f122a.isRemoved() && (layoutPosition = (ae1.f122a.getLayoutPosition() - this.f3328d) * this.f3329e) >= 0 && layoutPosition < i) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                } else {
                    i = layoutPosition;
                }
            }
        }
        if (view2 == null) {
            this.f3328d = -1;
        } else {
            this.f3328d = ((AE1) view2.getLayoutParams()).f122a.getLayoutPosition();
        }
    }

    /* renamed from: b */
    public final View m1880b(C1901m c1901m) {
        List list = this.f3335k;
        if (list == null) {
            View m10438d = c1901m.m10438d(this.f3328d);
            this.f3328d += this.f3329e;
            return m10438d;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = ((AbstractC1905q) this.f3335k.get(i)).itemView;
            AE1 ae1 = (AE1) view.getLayoutParams();
            if (!ae1.f122a.isRemoved() && this.f3328d == ae1.f122a.getLayoutPosition()) {
                m1879a(view);
                return view;
            }
        }
        return null;
    }
}
