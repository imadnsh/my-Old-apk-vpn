package p000;

import java.util.LinkedList;

/* renamed from: Uq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C1381Uq {

    /* renamed from: a */
    public final int f15759a;

    /* renamed from: b */
    public final int f15760b;

    /* renamed from: c */
    public final LinkedList f15761c;

    /* renamed from: d */
    public int f15762d;

    public C1381Uq(int i, int i2, int i3) {
        AbstractC8978Ga2.m2710o(i > 0);
        AbstractC8978Ga2.m2710o(i2 >= 0);
        AbstractC8978Ga2.m2710o(i3 >= 0);
        this.f15759a = i;
        this.f15760b = i2;
        this.f15761c = new LinkedList();
        this.f15762d = i3;
    }

    /* renamed from: a */
    public Object m7428a() {
        return this.f15761c.poll();
    }
}
