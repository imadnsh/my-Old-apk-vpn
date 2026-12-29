package p000;

import android.view.autofill.AutofillManager;
import androidx.compose.p003ui.node.LayoutNode;

/* renamed from: Z7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1664Z7 extends EI0 implements InterfaceC9094Ie0 {

    /* renamed from: i */
    public final /* synthetic */ C1732a8 f19019i;

    /* renamed from: j */
    public final /* synthetic */ LayoutNode f19020j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664Z7(C1732a8 c1732a8, LayoutNode layoutNode) {
        super(4);
        this.f19019i = c1732a8;
        this.f19020j = layoutNode;
    }

    @Override // p000.InterfaceC9094Ie0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        int intValue3 = ((Number) obj3).intValue();
        int intValue4 = ((Number) obj4).intValue();
        C1732a8 c1732a8 = this.f19019i;
        c1732a8.f19832f.set(intValue, intValue2, intValue3, intValue4);
        T41 t41 = c1732a8.f19827a;
        ((AutofillManager) t41.f14375b).requestAutofill(c1732a8.f19829c, this.f19020j.f20664b, c1732a8.f19832f);
        return Ti2.f14964a;
    }
}
