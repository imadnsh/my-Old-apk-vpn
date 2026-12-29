package p000;

import androidx.compose.p003ui.node.LayoutNode;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BJ0 implements InterfaceC12420oX0 {

    /* renamed from: a */
    public final /* synthetic */ int f965a;

    /* renamed from: b */
    public final /* synthetic */ int f966b;

    /* renamed from: c */
    public final /* synthetic */ Map f967c;

    /* renamed from: d */
    public final /* synthetic */ Function1 f968d;

    /* renamed from: e */
    public final /* synthetic */ CJ0 f969e;

    /* renamed from: f */
    public final /* synthetic */ HJ0 f970f;

    /* renamed from: g */
    public final /* synthetic */ Function1 f971g;

    public BJ0(int i, int i2, Map map, Function1 function1, CJ0 cj0, HJ0 hj0, Function1 function12) {
        this.f965a = i;
        this.f966b = i2;
        this.f967c = map;
        this.f968d = function1;
        this.f969e = cj0;
        this.f970f = hj0;
        this.f971g = function12;
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: a */
    public final Map mo510a() {
        return this.f967c;
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: b */
    public final void mo511b() {
        C8752Bw0 c8752Bw0;
        LayoutNode layoutNode = this.f970f.f5611a;
        boolean mo1144z = this.f969e.mo1144z();
        Function1 function1 = this.f971g;
        if (!mo1144z || (c8752Bw0 = ((C8806Cw0) layoutNode.f20651G.f55489d).f2312S) == null) {
            function1.invoke(((C8806Cw0) layoutNode.f20651G.f55489d).f18588l);
        } else {
            function1.invoke(c8752Bw0.f18588l);
        }
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: c */
    public final Function1 mo512c() {
        return this.f968d;
    }

    @Override // p000.InterfaceC12420oX0
    public final int getHeight() {
        return this.f966b;
    }

    @Override // p000.InterfaceC12420oX0
    public final int getWidth() {
        return this.f965a;
    }
}
