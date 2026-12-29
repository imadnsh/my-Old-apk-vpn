package p000;

import android.graphics.Rect;
import android.view.autofill.AutofillManager;

/* renamed from: Y7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1597Y7 extends EI0 implements InterfaceC9094Ie0 {

    /* renamed from: i */
    public final /* synthetic */ C1732a8 f18265i;

    /* renamed from: j */
    public final /* synthetic */ int f18266j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1597Y7(C1732a8 c1732a8, int i) {
        super(4);
        this.f18265i = c1732a8;
        this.f18266j = i;
    }

    @Override // p000.InterfaceC9094Ie0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        int intValue3 = ((Number) obj3).intValue();
        int intValue4 = ((Number) obj4).intValue();
        C1732a8 c1732a8 = this.f18265i;
        T41 t41 = c1732a8.f19827a;
        ((AutofillManager) t41.f14375b).notifyViewEntered(c1732a8.f19829c, this.f18266j, new Rect(intValue, intValue2, intValue3, intValue4));
        return Ti2.f14964a;
    }
}
