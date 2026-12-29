package p000;

/* renamed from: KD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0682KD {

    /* renamed from: a */
    public final Object f7786a;

    public AbstractC0682KD(Object obj) {
        this.f7786a = obj;
    }

    /* renamed from: a */
    public abstract AbstractC13206tI0 mo269a(InterfaceC12998s11 interfaceC12998s11);

    /* renamed from: b */
    public Object mo4091b() {
        return this.f7786a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Object mo4091b = mo4091b();
        AbstractC0682KD abstractC0682KD = obj instanceof AbstractC0682KD ? (AbstractC0682KD) obj : null;
        return AbstractC10379bz0.m10859k(mo4091b, abstractC0682KD != null ? abstractC0682KD.mo4091b() : null);
    }

    public final int hashCode() {
        Object mo4091b = mo4091b();
        if (mo4091b != null) {
            return mo4091b.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(mo4091b());
    }
}
