package p000;

import java.util.Iterator;

/* renamed from: bL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10275bL1 extends AbstractC10765eL1 implements Iterator {

    /* renamed from: a */
    public C10438cL1 f21761a;

    /* renamed from: b */
    public C10438cL1 f21762b;

    /* renamed from: c */
    public final /* synthetic */ int f21763c;

    public C10275bL1(C10438cL1 c10438cL1, C10438cL1 c10438cL12, int i) {
        this.f21763c = i;
        this.f21761a = c10438cL12;
        this.f21762b = c10438cL1;
    }

    @Override // p000.AbstractC10765eL1
    /* renamed from: a */
    public final void mo10640a(C10438cL1 c10438cL1) {
        C10438cL1 c10438cL12;
        C10438cL1 c10438cL13 = null;
        if (this.f21761a == c10438cL1 && c10438cL1 == this.f21762b) {
            this.f21762b = null;
            this.f21761a = null;
        }
        C10438cL1 c10438cL14 = this.f21761a;
        if (c10438cL14 == c10438cL1) {
            switch (this.f21763c) {
                case 0:
                    c10438cL12 = c10438cL14.f22432d;
                    break;
                default:
                    c10438cL12 = c10438cL14.f22431c;
                    break;
            }
            this.f21761a = c10438cL12;
        }
        C10438cL1 c10438cL15 = this.f21762b;
        if (c10438cL15 == c10438cL1) {
            C10438cL1 c10438cL16 = this.f21761a;
            if (c10438cL15 != c10438cL16 && c10438cL16 != null) {
                c10438cL13 = m10641b(c10438cL15);
            }
            this.f21762b = c10438cL13;
        }
    }

    /* renamed from: b */
    public final C10438cL1 m10641b(C10438cL1 c10438cL1) {
        switch (this.f21763c) {
            case 0:
                return c10438cL1.f22431c;
            default:
                return c10438cL1.f22432d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21762b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C10438cL1 c10438cL1 = this.f21762b;
        C10438cL1 c10438cL12 = this.f21761a;
        this.f21762b = (c10438cL1 == c10438cL12 || c10438cL12 == null) ? null : m10641b(c10438cL1);
        return c10438cL1;
    }
}
