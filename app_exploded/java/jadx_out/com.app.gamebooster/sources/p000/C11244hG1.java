package p000;

import java.util.AbstractMap;
import java.util.Objects;

/* renamed from: hG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11244hG1 extends AbstractC12315ns0 {

    /* renamed from: c */
    public final /* synthetic */ C11407iG1 f46202c;

    public C11244hG1(C11407iG1 c11407iG1) {
        this.f46202c = c11407iG1;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C11407iG1 c11407iG1 = this.f46202c;
        Cg2.m1351w(i, c11407iG1.f47021f);
        Object[] objArr = c11407iG1.f47020e;
        int i2 = i * 2;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: k */
    public final boolean mo29650k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46202c.f47021f;
    }
}
