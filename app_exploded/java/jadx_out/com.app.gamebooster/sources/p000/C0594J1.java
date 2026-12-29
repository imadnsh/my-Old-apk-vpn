package p000;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: J1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0594J1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f6802a;

    /* renamed from: b */
    public final /* synthetic */ Collection f6803b;

    public /* synthetic */ C0594J1(int i, Collection collection) {
        this.f6802a = i;
        this.f6803b = collection;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean contains;
        switch (this.f6802a) {
            case 0:
                contains = this.f6803b.contains(obj);
                break;
            case 1:
                contains = this.f6803b.contains(obj);
                break;
            default:
                contains = ((List) obj).retainAll(this.f6803b);
                break;
        }
        return Boolean.valueOf(contains);
    }
}
