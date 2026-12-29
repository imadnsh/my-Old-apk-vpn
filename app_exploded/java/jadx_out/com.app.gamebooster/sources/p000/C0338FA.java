package p000;

import java.util.Map;

/* renamed from: FA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0338FA extends AbstractC0003A1 {

    /* renamed from: a */
    public final Object f4063a;

    /* renamed from: b */
    public int f4064b;

    /* renamed from: c */
    public final /* synthetic */ C0403GA f4065c;

    public C0338FA(C0403GA c0403ga, int i) {
        this.f4065c = c0403ga;
        Object obj = C0403GA.f4802j;
        this.f4063a = c0403ga.m2502i()[i];
        this.f4064b = i;
    }

    /* renamed from: a */
    public final void m2124a() {
        int i = this.f4064b;
        Object obj = this.f4063a;
        C0403GA c0403ga = this.f4065c;
        if (i != -1 && i < c0403ga.size()) {
            if (AbstractC0492HP.m3139w(obj, c0403ga.m2502i()[this.f4064b])) {
                return;
            }
        }
        Object obj2 = C0403GA.f4802j;
        this.f4064b = c0403ga.m2497d(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4063a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C0403GA c0403ga = this.f4065c;
        Map m2495b = c0403ga.m2495b();
        if (m2495b != null) {
            return m2495b.get(this.f4063a);
        }
        m2124a();
        int i = this.f4064b;
        if (i == -1) {
            return null;
        }
        return c0403ga.m2503j()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C0403GA c0403ga = this.f4065c;
        Map m2495b = c0403ga.m2495b();
        Object obj2 = this.f4063a;
        if (m2495b != null) {
            return m2495b.put(obj2, obj);
        }
        m2124a();
        int i = this.f4064b;
        if (i == -1) {
            c0403ga.put(obj2, obj);
            return null;
        }
        Object obj3 = c0403ga.m2503j()[i];
        c0403ga.m2503j()[this.f4064b] = obj;
        return obj3;
    }
}
