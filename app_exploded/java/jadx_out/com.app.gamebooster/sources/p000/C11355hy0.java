package p000;

import java.util.AbstractList;
import java.util.List;

/* renamed from: hy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11355hy0 extends AbstractList {

    /* renamed from: a */
    public final List f46727a;

    /* renamed from: b */
    public final InterfaceC11192gy0 f46728b;

    public C11355hy0(List list, InterfaceC11192gy0 interfaceC11192gy0) {
        this.f46727a = list;
        this.f46728b = interfaceC11192gy0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.f46728b.convert(this.f46727a.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46727a.size();
    }
}
