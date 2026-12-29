package p000;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class UF0 extends AbstractC11039g11 implements TF0 {

    /* renamed from: a */
    public Function1 f15301a;

    /* renamed from: b */
    public Function1 f15302b;

    @Override // p000.TF0
    /* renamed from: L */
    public final boolean mo6984L(KeyEvent keyEvent) {
        Function1 function1 = this.f15302b;
        if (function1 != null) {
            return ((Boolean) function1.invoke(new OF0(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // p000.TF0
    /* renamed from: T */
    public final boolean mo6985T(KeyEvent keyEvent) {
        Function1 function1 = this.f15301a;
        if (function1 != null) {
            return ((Boolean) function1.invoke(new OF0(keyEvent))).booleanValue();
        }
        return false;
    }
}
