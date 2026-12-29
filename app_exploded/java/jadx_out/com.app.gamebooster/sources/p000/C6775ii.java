package p000;

import java.lang.reflect.Array;
import java.util.ArrayList;

/* renamed from: ii */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6775ii extends AbstractC12607pf2 {

    /* renamed from: c */
    public static final C6711hi f47262c = new C6711hi();

    /* renamed from: a */
    public final Class f47263a;

    /* renamed from: b */
    public final ZV0 f47264b;

    public C6775ii(C9696Ti0 c9696Ti0, AbstractC12607pf2 abstractC12607pf2, Class cls) {
        this.f47264b = new ZV0(c9696Ti0, abstractC12607pf2, cls);
        this.f47263a = cls;
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
            c12541pC0.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c12541pC0.beginArray();
        while (c12541pC0.hasNext()) {
            arrayList.add(((AbstractC12607pf2) this.f47264b.f19304c).read(c12541pC0));
        }
        c12541pC0.endArray();
        int size = arrayList.size();
        Class cls = this.f47263a;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object newInstance = Array.newInstance((Class<?>) cls, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        if (obj == null) {
            hc0.mo1836i();
            return;
        }
        hc0.beginArray();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f47264b.write(hc0, Array.get(obj, i));
        }
        hc0.endArray();
    }
}
