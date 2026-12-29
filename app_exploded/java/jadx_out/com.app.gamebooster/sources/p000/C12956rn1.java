package p000;

/* renamed from: rn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12956rn1 extends C13282tn1 implements InterfaceC13119sn1 {

    /* renamed from: d */
    public static final C12956rn1 f56457d = new C12956rn1(He2.f5921e, 0);

    /* renamed from: b */
    public final C12956rn1 m33959b(AbstractC10695dv1 abstractC10695dv1, El2 el2) {
        C6454dm m3267u = this.f58001a.m3267u(abstractC10695dv1, abstractC10695dv1.hashCode(), 0, el2);
        return m3267u == null ? this : new C12956rn1((He2) m3267u.f43602c, this.f58002b + m3267u.f43601b);
    }

    @Override // p000.C13282tn1, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC10695dv1) {
            return super.containsKey((AbstractC10695dv1) obj);
        }
        return false;
    }

    @Override // p000.AbstractC7712n1, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof El2) {
            return super.containsValue((El2) obj);
        }
        return false;
    }

    @Override // p000.C13282tn1, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC10695dv1) {
            return (El2) super.get((AbstractC10695dv1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC10695dv1) ? obj2 : (El2) super.getOrDefault((AbstractC10695dv1) obj, (El2) obj2);
    }
}
