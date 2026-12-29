package p000;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* renamed from: nw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7772nw {

    /* renamed from: a */
    public final C12352o41 f53634a;

    /* renamed from: b */
    public final C10428cG1 f53635b;

    /* renamed from: c */
    public final Collection f53636c;

    /* renamed from: d */
    public final Function1 f53637d;

    /* renamed from: e */
    public final InterfaceC6726hw[] f53638e;

    public C7772nw(C12352o41 c12352o41, C10428cG1 c10428cG1, Collection collection, Function1 function1, InterfaceC6726hw... interfaceC6726hwArr) {
        this.f53634a = c12352o41;
        this.f53635b = c10428cG1;
        this.f53636c = collection;
        this.f53637d = function1;
        this.f53638e = interfaceC6726hwArr;
    }

    public /* synthetic */ C7772nw(C12352o41 c12352o41, InterfaceC6726hw[] interfaceC6726hwArr) {
        this(c12352o41, interfaceC6726hwArr, C0506Hd.f5895k);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7772nw(C12352o41 c12352o41, InterfaceC6726hw[] interfaceC6726hwArr, Function1 function1) {
        this(c12352o41, null, null, function1, (InterfaceC6726hw[]) Arrays.copyOf(interfaceC6726hwArr, interfaceC6726hwArr.length));
        AbstractC10379bz0.m10865q(c12352o41, "name");
    }

    public /* synthetic */ C7772nw(Collection collection, InterfaceC6726hw[] interfaceC6726hwArr) {
        this(collection, interfaceC6726hwArr, C0506Hd.f5897m);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7772nw(Collection collection, InterfaceC6726hw[] interfaceC6726hwArr, Function1 function1) {
        this(null, null, collection, function1, (InterfaceC6726hw[]) Arrays.copyOf(interfaceC6726hwArr, interfaceC6726hwArr.length));
        AbstractC10379bz0.m10865q(collection, "nameList");
    }
}
