package p000;

import java.util.ArrayList;

/* renamed from: YB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1601YB {

    /* renamed from: a */
    public final C6548fC f18324a;

    /* renamed from: b */
    public C7990qv f18325b;

    /* renamed from: c */
    public boolean f18326c;

    /* renamed from: f */
    public int f18329f;

    /* renamed from: g */
    public int f18330g;

    /* renamed from: l */
    public int f18335l;

    /* renamed from: d */
    public final C9078Hx0 f18327d = new C9078Hx0();

    /* renamed from: e */
    public boolean f18328e = true;

    /* renamed from: h */
    public final ArrayList f18331h = new ArrayList();

    /* renamed from: i */
    public int f18332i = -1;

    /* renamed from: j */
    public int f18333j = -1;

    /* renamed from: k */
    public int f18334k = -1;

    public C1601YB(C6548fC c6548fC, C7990qv c7990qv) {
        this.f18324a = c6548fC;
        this.f18325b = c7990qv;
    }

    /* renamed from: a */
    public final void m8466a() {
        m8468c();
        ArrayList arrayList = this.f18331h;
        if (arrayList.isEmpty()) {
            this.f18330g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    /* renamed from: b */
    public final void m8467b() {
        int i = this.f18330g;
        if (i > 0) {
            C11628jg1 c11628jg1 = this.f18325b.f55853f;
            c11628jg1.m31730a0(C9529Qf1.f12579d);
            c11628jg1.f50228h[c11628jg1.f50229i - c11628jg1.f50226f[c11628jg1.f50227g - 1].f13696b] = i;
            this.f18330g = 0;
        }
        ArrayList arrayList = this.f18331h;
        if (arrayList.isEmpty()) {
            return;
        }
        C7990qv c7990qv = this.f18325b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        c7990qv.getClass();
        if (size != 0) {
            C11628jg1 c11628jg12 = c7990qv.f55853f;
            c11628jg12.m31730a0(C12606pf1.f54971d);
            AbstractC9028Gz0.m2867Y(c11628jg12, 0, objArr);
        }
        arrayList.clear();
    }

    /* renamed from: c */
    public final void m8468c() {
        int i = this.f18335l;
        if (i > 0) {
            int i2 = this.f18332i;
            if (i2 >= 0) {
                m8467b();
                C11628jg1 c11628jg1 = this.f18325b.f55853f;
                c11628jg1.m31730a0(C8881Ef1.f3558d);
                int i3 = c11628jg1.f50229i - c11628jg1.f50226f[c11628jg1.f50227g - 1].f13696b;
                int[] iArr = c11628jg1.f50228h;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.f18332i = -1;
            } else {
                int i4 = this.f18334k;
                int i5 = this.f18333j;
                m8467b();
                C11628jg1 c11628jg12 = this.f18325b.f55853f;
                c11628jg12.m31730a0(C8665Af1.f407d);
                int i6 = c11628jg12.f50229i - c11628jg12.f50226f[c11628jg12.f50227g - 1].f13696b;
                int[] iArr2 = c11628jg12.f50228h;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.f18333j = -1;
                this.f18334k = -1;
            }
            this.f18335l = 0;
        }
    }

    /* renamed from: d */
    public final void m8469d(boolean z) {
        C6548fC c6548fC = this.f18324a;
        int i = z ? c6548fC.f44750G.f45021i : c6548fC.f44750G.f45019g;
        int i2 = i - this.f18329f;
        if (i2 < 0) {
            AbstractC6613gC.m29747a("Tried to seek backward");
        }
        if (i2 > 0) {
            C11628jg1 c11628jg1 = this.f18325b.f55853f;
            c11628jg1.m31730a0(C11462if1.f47229d);
            c11628jg1.f50228h[c11628jg1.f50229i - c11628jg1.f50226f[c11628jg1.f50227g - 1].f13696b] = i2;
            this.f18329f = i;
        }
    }

    /* renamed from: e */
    public final void m8470e(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                AbstractC6613gC.m29747a("Invalid remove index " + i);
            }
            if (this.f18332i == i) {
                this.f18335l += i2;
                return;
            }
            m8468c();
            this.f18332i = i;
            this.f18335l = i2;
        }
    }
}
