package p000;

/* renamed from: cv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10531cv0 implements InterfaceC6771id {

    /* renamed from: a */
    public final InterfaceC1758aY f42886a;

    /* renamed from: b */
    public final long f42887b;

    public C10531cv0(InterfaceC1758aY interfaceC1758aY, long j) {
        EnumC10104aH1 enumC10104aH1 = EnumC10104aH1.f19924a;
        this.f42886a = interfaceC1758aY;
        this.f42887b = j;
    }

    @Override // p000.InterfaceC6771id
    /* renamed from: a */
    public final InterfaceC12136mm2 mo4748a(InterfaceC12115mf2 interfaceC12115mf2) {
        InterfaceC12465om2 mo4748a = this.f42886a.mo4748a(interfaceC12115mf2);
        EnumC10104aH1 enumC10104aH1 = EnumC10104aH1.f19924a;
        return new XU0(mo4748a, this.f42887b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10531cv0)) {
            return false;
        }
        C10531cv0 c10531cv0 = (C10531cv0) obj;
        if (!c10531cv0.f42886a.equals(this.f42886a)) {
            return false;
        }
        EnumC10104aH1 enumC10104aH1 = EnumC10104aH1.f19924a;
        return c10531cv0.f42887b == this.f42887b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f42887b) + ((EnumC10104aH1.f19924a.hashCode() + (this.f42886a.hashCode() * 31)) * 31);
    }
}
