package p000;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class QB1 implements Predicate {

    /* renamed from: a */
    public final /* synthetic */ int f12290a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f12291b;

    public /* synthetic */ QB1(Function1 function1, int i) {
        this.f12290a = i;
        this.f12291b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f12290a) {
            case 0:
                return ((Boolean) ((PB1) this.f12291b).invoke(obj)).booleanValue();
            case 1:
                return ((Boolean) ((PB1) this.f12291b).invoke(obj)).booleanValue();
            default:
                return ((Boolean) ((C11215h52) this.f12291b).invoke(obj)).booleanValue();
        }
    }
}
