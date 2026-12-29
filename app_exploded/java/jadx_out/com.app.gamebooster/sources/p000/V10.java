package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V10 implements InterfaceC11466ig2 {

    /* renamed from: a */
    public final W10 f15951a;

    /* renamed from: b */
    public final String[] f15952b;

    /* renamed from: c */
    public final String f15953c;

    public V10(W10 w10, String... strArr) {
        AbstractC10379bz0.m10865q(w10, "kind");
        AbstractC10379bz0.m10865q(strArr, "formatParams");
        this.f15951a = w10;
        this.f15952b = strArr;
        G10[] g10Arr = G10.f4731a;
        String str = w10.f16675a;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        this.f15953c = String.format("[Error type: %s]", Arrays.copyOf(new Object[]{String.format(str, Arrays.copyOf(copyOf, copyOf.length))}, 1));
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: b */
    public final Collection mo1042b() {
        return C12994s00.f56619a;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: c */
    public final InterfaceC8602zx mo1043c() {
        X10.f17359a.getClass();
        return X10.f17361c;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: d */
    public final boolean mo1044d() {
        return false;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: e */
    public final AbstractC11247hI0 mo1045e() {
        return (C8298vN) C8298vN.f59021f.getValue();
    }

    @Override // p000.InterfaceC11466ig2
    public final List getParameters() {
        return C12994s00.f56619a;
    }

    public final String toString() {
        return this.f15953c;
    }
}
