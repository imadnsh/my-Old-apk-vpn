package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: hv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6725hv implements InterfaceC10139aZ0 {

    /* renamed from: b */
    public final String f46693b;

    /* renamed from: c */
    public final InterfaceC10139aZ0[] f46694c;

    public C6725hv(String str, InterfaceC10139aZ0[] interfaceC10139aZ0Arr) {
        this.f46693b = str;
        this.f46694c = interfaceC10139aZ0Arr;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: a */
    public final Set mo386a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : this.f46694c) {
            AbstractC8539yz.m36252x0(interfaceC10139aZ0.mo386a(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: b */
    public final Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        InterfaceC10139aZ0[] interfaceC10139aZ0Arr = this.f46694c;
        int length = interfaceC10139aZ0Arr.length;
        if (length == 0) {
            return C12994s00.f56619a;
        }
        if (length == 1) {
            return interfaceC10139aZ0Arr[0].mo1496b(c12352o41, t81);
        }
        Collection collection = null;
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : interfaceC10139aZ0Arr) {
            collection = AbstractC14007yB2.m36037n(collection, interfaceC10139aZ0.mo1496b(c12352o41, t81));
        }
        return collection == null ? C13972y00.f60869a : collection;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: c */
    public final Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        InterfaceC10139aZ0[] interfaceC10139aZ0Arr = this.f46694c;
        int length = interfaceC10139aZ0Arr.length;
        if (length == 0) {
            return C12994s00.f56619a;
        }
        if (length == 1) {
            return interfaceC10139aZ0Arr[0].mo1497c(c12352o41, interfaceC10945fU0);
        }
        Collection collection = null;
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : interfaceC10139aZ0Arr) {
            collection = AbstractC14007yB2.m36037n(collection, interfaceC10139aZ0.mo1497c(c12352o41, interfaceC10945fU0));
        }
        return collection == null ? C13972y00.f60869a : collection;
    }

    @Override // p000.GH1
    /* renamed from: d */
    public final Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        InterfaceC10139aZ0[] interfaceC10139aZ0Arr = this.f46694c;
        int length = interfaceC10139aZ0Arr.length;
        if (length == 0) {
            return C12994s00.f56619a;
        }
        if (length == 1) {
            return interfaceC10139aZ0Arr[0].mo387d(c8501yR, function1);
        }
        Collection collection = null;
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : interfaceC10139aZ0Arr) {
            collection = AbstractC14007yB2.m36037n(collection, interfaceC10139aZ0.mo387d(c8501yR, function1));
        }
        return collection == null ? C13972y00.f60869a : collection;
    }

    @Override // p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        InterfaceC8602zx interfaceC8602zx = null;
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : this.f46694c) {
            InterfaceC8602zx mo388e = interfaceC10139aZ0.mo388e(c12352o41, interfaceC10945fU0);
            if (mo388e != null) {
                if (!(mo388e instanceof InterfaceC0063Ax) || !((QY0) mo388e).mo907Z()) {
                    return mo388e;
                }
                if (interfaceC8602zx == null) {
                    interfaceC8602zx = mo388e;
                }
            }
        }
        return interfaceC8602zx;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: f */
    public final Set mo389f() {
        return AbstractC10379bz0.m10823F(AbstractC7626li.m32281Z(this.f46694c));
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: g */
    public final Set mo390g() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : this.f46694c) {
            AbstractC8539yz.m36252x0(interfaceC10139aZ0.mo390g(), linkedHashSet);
        }
        return linkedHashSet;
    }

    public final String toString() {
        return this.f46693b;
    }
}
