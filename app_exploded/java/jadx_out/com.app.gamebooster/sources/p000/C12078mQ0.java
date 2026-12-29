package p000;

/* renamed from: mQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12078mQ0 implements InterfaceC11945ld1 {

    /* renamed from: a */
    public final AbstractC11426iQ0 f52465a;

    /* renamed from: b */
    public final InterfaceC11589jQ0 f52466b;

    /* renamed from: c */
    public boolean f52467c = false;

    public C12078mQ0(AbstractC11426iQ0 abstractC11426iQ0, InterfaceC11589jQ0 interfaceC11589jQ0) {
        this.f52465a = abstractC11426iQ0;
        this.f52466b = interfaceC11589jQ0;
    }

    @Override // p000.InterfaceC11945ld1
    /* renamed from: a */
    public final void mo8266a(Object obj) {
        this.f52467c = true;
        this.f52466b.onLoadFinished(this.f52465a, obj);
    }

    public final String toString() {
        return this.f52466b.toString();
    }
}
