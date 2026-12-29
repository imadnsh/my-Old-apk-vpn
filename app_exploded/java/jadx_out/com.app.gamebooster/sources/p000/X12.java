package p000;

import androidx.compose.p003ui.node.LayoutNode;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X12 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f17366i;

    /* renamed from: j */
    public final /* synthetic */ Y12 f17367j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X12(Y12 y12, int i) {
        super(2);
        this.f17366i = i;
        this.f17367j = y12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f17366i) {
            case 0:
                this.f17367j.m8357a().f5612b = (AbstractC0340FC) obj2;
                break;
            case 1:
                HJ0 m8357a = this.f17367j.m8357a();
                ((LayoutNode) obj).m9490f0(new EJ0(m8357a, (Function2) obj2, m8357a.f5626p));
                break;
            default:
                LayoutNode layoutNode = (LayoutNode) obj;
                Y12 y12 = this.f17367j;
                InterfaceC10227b22 interfaceC10227b22 = y12.f18202a;
                HJ0 hj0 = layoutNode.f20653I;
                if (hj0 == null) {
                    hj0 = new HJ0(layoutNode, interfaceC10227b22);
                    layoutNode.f20653I = hj0;
                }
                y12.f18203b = hj0;
                y12.m8357a().m3044h();
                HJ0 m8357a2 = y12.m8357a();
                if (m8357a2.f5613c != interfaceC10227b22) {
                    m8357a2.f5613c = interfaceC10227b22;
                    m8357a2.m3045i(false);
                    LayoutNode.m9457Y(m8357a2.f5611a, false, 7);
                }
                break;
        }
        return Ti2.f14964a;
    }
}
