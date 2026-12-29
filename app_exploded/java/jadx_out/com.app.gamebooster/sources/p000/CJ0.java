package p000;

import androidx.compose.p003ui.node.LayoutNode;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CJ0 implements Z12 {

    /* renamed from: a */
    public EnumC10270bJ0 f1782a = EnumC10270bJ0.f21743b;

    /* renamed from: b */
    public float f1783b;

    /* renamed from: c */
    public float f1784c;

    /* renamed from: d */
    public final /* synthetic */ HJ0 f1785d;

    public CJ0(HJ0 hj0) {
        this.f1785d = hj0;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f1784c;
    }

    @Override // p000.Z12
    /* renamed from: e */
    public final List mo1142e(Object obj, Function2 function2) {
        HJ0 hj0 = this.f1785d;
        hj0.m3044h();
        LayoutNode layoutNode = hj0.f5611a;
        EnumC12882rJ0 enumC12882rJ0 = layoutNode.f20652H.f61009d;
        EnumC12882rJ0 enumC12882rJ02 = EnumC12882rJ0.f56053a;
        if (enumC12882rJ0 != enumC12882rJ02 && enumC12882rJ0 != EnumC12882rJ0.f56055c && enumC12882rJ0 != EnumC12882rJ0.f56054b && enumC12882rJ0 != EnumC12882rJ0.f56056d) {
            AbstractC13145sw0.m34491b("subcompose can only be used inside the measure or layout blocks");
        }
        O31 o31 = hj0.f5617g;
        Object m5135g = o31.m5135g(obj);
        if (m5135g == null) {
            m5135g = (LayoutNode) hj0.f5620j.m5139k(obj);
            if (m5135g != null) {
                if (hj0.f5625o <= 0) {
                    AbstractC13145sw0.m34491b("Check failed.");
                }
                hj0.f5625o--;
            } else {
                m5135g = hj0.m3049m(obj);
                if (m5135g == null) {
                    int i = hj0.f5614d;
                    LayoutNode layoutNode2 = new LayoutNode(2);
                    layoutNode.f20680r = true;
                    layoutNode.m9463D(i, layoutNode2);
                    layoutNode.f20680r = false;
                    m5135g = layoutNode2;
                }
            }
            o31.m5141m(obj, m5135g);
        }
        LayoutNode layoutNode3 = (LayoutNode) m5135g;
        if (AbstractC8207tz.m34798T0(hj0.f5614d, layoutNode.m9501o()) != layoutNode3) {
            int m8114j = ((X31) ((C31) layoutNode.m9501o()).f1571b).m8114j(layoutNode3);
            if (m8114j < hj0.f5614d) {
                AbstractC13145sw0.m34490a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i2 = hj0.f5614d;
            if (i2 != m8114j) {
                hj0.m3046j(m8114j, i2);
            }
        }
        hj0.f5614d++;
        hj0.m3048l(layoutNode3, obj, false, function2);
        return (enumC12882rJ0 == enumC12882rJ02 || enumC12882rJ0 == EnumC12882rJ0.f56055c) ? layoutNode3.m9500n() : layoutNode3.m9499m();
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f1783b;
    }

    @Override // p000.InterfaceC9728Ty0
    public final EnumC10270bJ0 getLayoutDirection() {
        return this.f1782a;
    }

    @Override // p000.InterfaceC12584pX0
    /* renamed from: j0 */
    public final InterfaceC12420oX0 mo1143j0(int i, int i2, Map map, Function1 function1, Function1 function12) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            AbstractC13145sw0.m34491b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new BJ0(i, i2, map, function1, this, this.f1785d, function12);
    }

    @Override // p000.InterfaceC9728Ty0
    /* renamed from: z */
    public final boolean mo1144z() {
        EnumC12882rJ0 enumC12882rJ0 = this.f1785d.f5611a.f20652H.f61009d;
        return enumC12882rJ0 == EnumC12882rJ0.f56056d || enumC12882rJ0 == EnumC12882rJ0.f56054b;
    }
}
