package p000;

import java.util.Iterator;

/* renamed from: dL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10602dL1 extends AbstractC10765eL1 implements Iterator {

    /* renamed from: a */
    public C10438cL1 f43313a;

    /* renamed from: b */
    public boolean f43314b = true;

    /* renamed from: c */
    public final /* synthetic */ C10928fL1 f43315c;

    public C10602dL1(C10928fL1 c10928fL1) {
        this.f43315c = c10928fL1;
    }

    @Override // p000.AbstractC10765eL1
    /* renamed from: a */
    public final void mo10640a(C10438cL1 c10438cL1) {
        C10438cL1 c10438cL12 = this.f43313a;
        if (c10438cL1 == c10438cL12) {
            C10438cL1 c10438cL13 = c10438cL12.f22432d;
            this.f43313a = c10438cL13;
            this.f43314b = c10438cL13 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f43314b) {
            return this.f43315c.f44901a != null;
        }
        C10438cL1 c10438cL1 = this.f43313a;
        return (c10438cL1 == null || c10438cL1.f22431c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f43314b) {
            this.f43314b = false;
            this.f43313a = this.f43315c.f44901a;
        } else {
            C10438cL1 c10438cL1 = this.f43313a;
            this.f43313a = c10438cL1 != null ? c10438cL1.f22431c : null;
        }
        return this.f43313a;
    }
}
