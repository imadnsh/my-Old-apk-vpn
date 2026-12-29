package p000;

import java.util.Set;

/* renamed from: Rm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9597Rm1 implements InterfaceC13529vG1 {

    /* renamed from: a */
    public final Set f13341a;

    /* renamed from: b */
    public final X31 f13342b = new X31(new C13692wG1[16]);

    public C9597Rm1(Set set) {
        this.f13341a = set;
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: b */
    public final void mo1534b() {
        X31 x31 = this.f13342b;
        Object[] objArr = x31.f17378a;
        int i = x31.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            InterfaceC13529vG1 interfaceC13529vG1 = ((C13692wG1) objArr[i2]).f59620a;
            this.f13341a.remove(interfaceC13529vG1);
            interfaceC13529vG1.mo1534b();
        }
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: d */
    public final void mo1535d() {
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: f */
    public final void mo1536f() {
    }
}
