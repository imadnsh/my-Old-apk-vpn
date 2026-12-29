package p000;

import android.view.View;
import java.util.WeakHashMap;

/* renamed from: Ow */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0997Ow {

    /* renamed from: a */
    public final /* synthetic */ int f11259a;

    /* renamed from: b */
    public int f11260b;

    /* renamed from: c */
    public int f11261c;

    /* renamed from: d */
    public int f11262d;

    /* renamed from: e */
    public Object f11263e;

    public /* synthetic */ C0997Ow(Object obj, int i) {
        this.f11259a = i;
        this.f11263e = obj;
    }

    /* renamed from: a */
    public void m5444a(int i) {
        int[] iArr = (int[]) this.f11263e;
        int i2 = this.f11261c;
        iArr[i2] = i;
        int i3 = this.f11262d & (i2 + 1);
        this.f11261c = i3;
        int i4 = this.f11260b;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i6];
            AbstractC7626li.m32288g0(0, i4, length, iArr, iArr2);
            AbstractC7626li.m32288g0(i5, 0, this.f11260b, (int[]) this.f11263e, iArr2);
            this.f11263e = iArr2;
            this.f11260b = 0;
            this.f11261c = length;
            this.f11262d = i6 - 1;
        }
    }

    /* renamed from: b */
    public C12405oP1 m5445b(int i) {
        return new C12405oP1(AbstractC12937rh0.m33893A((C10738e92) this.f11263e, i), i, 1L);
    }

    /* renamed from: c */
    public void m5446c() {
        View view = (View) this.f11263e;
        int top = this.f11262d - (view.getTop() - this.f11260b);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f11261c));
    }

    /* renamed from: d */
    public int m5447d() {
        return this.f11262d - this.f11261c;
    }

    /* renamed from: e */
    public int m5448e(int i) {
        return ((C11628jg1) this.f11263e).f50228h[this.f11261c + i];
    }

    /* renamed from: f */
    public Object m5449f(int i) {
        return ((C11628jg1) this.f11263e).f50230j[this.f11262d + i];
    }

    public String toString() {
        switch (this.f11259a) {
            case 1:
                return "";
            case 2:
            default:
                return super.toString();
            case 3:
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                int i = this.f11260b;
                sb.append(i);
                sb.append('-');
                C10738e92 c10738e92 = (C10738e92) this.f11263e;
                sb.append(AbstractC12937rh0.m33893A(c10738e92, i));
                sb.append(',');
                int i2 = this.f11261c;
                sb.append(i2);
                sb.append('-');
                sb.append(AbstractC12937rh0.m33893A(c10738e92, i2));
                sb.append("), prevOffset=");
                return AbstractC8323vk.m35204o(sb, this.f11262d, ')');
        }
    }

    public C0997Ow(int i) {
        this.f11259a = i;
        switch (i) {
            case 1:
                break;
            default:
                int highestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
                this.f11262d = highestOneBit - 1;
                this.f11263e = new int[highestOneBit];
                break;
        }
    }

    public C0997Ow(int i, int i2, int i3, C10738e92 c10738e92) {
        this.f11259a = 3;
        this.f11260b = i;
        this.f11261c = i2;
        this.f11262d = i3;
        this.f11263e = c10738e92;
    }
}
