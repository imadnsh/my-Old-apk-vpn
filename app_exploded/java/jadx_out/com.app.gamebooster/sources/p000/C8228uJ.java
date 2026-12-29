package p000;

import java.io.File;
import java.util.List;

/* renamed from: uJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8228uJ implements InterfaceC0021AJ, InterfaceC8429xJ {

    /* renamed from: a */
    public final List f58348a;

    /* renamed from: b */
    public final C8297vM f58349b;

    /* renamed from: c */
    public final InterfaceC8561zJ f58350c;

    /* renamed from: d */
    public int f58351d = -1;

    /* renamed from: e */
    public KF0 f58352e;

    /* renamed from: f */
    public List f58353f;

    /* renamed from: g */
    public int f58354g;

    /* renamed from: h */
    public volatile U01 f58355h;

    /* renamed from: i */
    public File f58356i;

    public C8228uJ(List list, C8297vM c8297vM, InterfaceC8561zJ interfaceC8561zJ) {
        this.f58348a = list;
        this.f58349b = c8297vM;
        this.f58350c = interfaceC8561zJ;
    }

    @Override // p000.InterfaceC0021AJ
    /* renamed from: b */
    public final boolean mo136b() {
        while (true) {
            List list = this.f58353f;
            boolean z = false;
            if (list != null && this.f58354g < list.size()) {
                this.f58355h = null;
                while (!z && this.f58354g < this.f58353f.size()) {
                    List list2 = this.f58353f;
                    int i = this.f58354g;
                    this.f58354g = i + 1;
                    V01 v01 = (V01) list2.get(i);
                    File file = this.f58356i;
                    C8297vM c8297vM = this.f58349b;
                    this.f58355h = v01.mo297b(file, c8297vM.f59000e, c8297vM.f59001f, c8297vM.f59004i);
                    if (this.f58355h != null && this.f58349b.m35122c(this.f58355h.f15134c.mo2370a()) != null) {
                        this.f58355h.f15134c.mo2372d(this.f58349b.f59010o, this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f58351d + 1;
            this.f58351d = i2;
            if (i2 >= this.f58348a.size()) {
                return false;
            }
            KF0 kf0 = (KF0) this.f58348a.get(this.f58351d);
            C8297vM c8297vM2 = this.f58349b;
            File mo10889d = c8297vM2.f59003h.m35259f().mo10889d(new C8294vJ(kf0, c8297vM2.f59009n));
            this.f58356i = mo10889d;
            if (mo10889d != null) {
                this.f58352e = kf0;
                this.f58353f = this.f58349b.f58998c.m35184a().m29412f(mo10889d);
                this.f58354g = 0;
            }
        }
    }

    @Override // p000.InterfaceC8429xJ
    /* renamed from: c */
    public final void mo4094c(Exception exc) {
        this.f58350c.mo3819c(this.f58352e, exc, this.f58355h.f15134c, 3);
    }

    @Override // p000.InterfaceC0021AJ
    public final void cancel() {
        U01 u01 = this.f58355h;
        if (u01 != null) {
            u01.f15134c.cancel();
        }
    }

    @Override // p000.InterfaceC8429xJ
    /* renamed from: f */
    public final void mo4095f(Object obj) {
        this.f58350c.mo3818a(this.f58352e, obj, this.f58355h.f15134c, 3, this.f58352e);
    }
}
