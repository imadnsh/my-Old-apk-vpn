package p000;

import java.util.AbstractList;
import java.util.List;

/* renamed from: H1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0465H1 extends AbstractList implements List, InterfaceC14174zE0 {
    /* renamed from: a */
    public abstract int mo1984a();

    /* renamed from: b */
    public abstract Object mo1985b(int i);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i) {
        return mo1985b(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo1984a();
    }
}
