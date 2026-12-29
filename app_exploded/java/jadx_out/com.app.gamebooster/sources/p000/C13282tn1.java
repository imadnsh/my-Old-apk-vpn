package p000;

/* renamed from: tn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C13282tn1 extends AbstractC7712n1 {

    /* renamed from: c */
    public static final C13282tn1 f58000c = new C13282tn1(He2.f5921e, 0);

    /* renamed from: a */
    public final He2 f58001a;

    /* renamed from: b */
    public final int f58002b;

    public C13282tn1(He2 he2, int i) {
        this.f58001a = he2;
        this.f58002b = i;
    }

    /* renamed from: a */
    public final C13282tn1 m34754a(Object obj, TO0 to0) {
        C6454dm m3267u = this.f58001a.m3267u(obj, obj != null ? obj.hashCode() : 0, 0, to0);
        return m3267u == null ? this : new C13282tn1((He2) m3267u.f43602c, this.f58002b + m3267u.f43601b);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f58001a.m3251d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f58001a.m3254g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
