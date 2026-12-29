package p000;

import android.graphics.Canvas;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* renamed from: c3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1991c3 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f22239i;

    /* renamed from: j */
    public final /* synthetic */ Object f22240j;

    /* renamed from: k */
    public final /* synthetic */ Object f22241k;

    /* renamed from: l */
    public final /* synthetic */ Object f22242l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1991c3(C11612jb0 c11612jb0, C9786Va0 c9786Va0, Function1 function1) {
        super(1);
        this.f22239i = 6;
        this.f22240j = c11612jb0;
        this.f22241k = c9786Va0;
        this.f22242l = (EI0) function1;
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [EI0, kotlin.jvm.functions.Function1] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean booleanValue;
        switch (this.f22239i) {
            case 0:
                C1726a3 c1726a3 = new C1726a3((Function1) this.f22241k, 0);
                XN0 xn0 = (XN0) this.f22240j;
                xn0.getLifecycle().mo3078a(c1726a3);
                return new C1927b3((InterfaceC13254te0) this.f22242l, xn0, c1726a3, 0);
            case 1:
                En2 en2 = (En2) this.f22240j;
                LayoutNode layoutNode = (LayoutNode) this.f22241k;
                En2 en22 = (En2) this.f22242l;
                InterfaceC8202tu m3155B = ((InterfaceC0562IW) obj).mo3594h0().m3155B();
                if (en2.getView().getVisibility() != 8) {
                    en2.f61283y = true;
                    InterfaceC9159Jj1 interfaceC9159Jj1 = layoutNode.f20677o;
                    AndroidComposeView androidComposeView = interfaceC9159Jj1 instanceof AndroidComposeView ? (AndroidComposeView) interfaceC9159Jj1 : null;
                    if (androidComposeView != null) {
                        Canvas m29000a = AbstractC6476e8.m29000a(m3155B);
                        androidComposeView.getAndroidViewsHandler$ui().getClass();
                        en22.draw(m29000a);
                    }
                    en2.f61283y = false;
                }
                return Ti2.f14964a;
            case 2:
                return new C1927b3((C11930lX1) this.f22240j, this.f22241k, (C7969qc) this.f22242l, 1);
            case 3:
                InterfaceC14232ze2 interfaceC14232ze2 = (InterfaceC14232ze2) obj;
                C0902NV c0902nv = (C0902NV) interfaceC14232ze2;
                if (!((ViewOnDragListenerC7657m9) IK1.m3495t0((C0902NV) this.f22241k).getDragAndDropManager()).f52153b.contains(c0902nv) || !AbstractC13100sh0.m34359g(c0902nv, AbstractC13263th0.m34681A((Ow2) this.f22242l))) {
                    return EnumC14070ye2.f61311a;
                }
                ((YE1) this.f22240j).f18428a = interfaceC14232ze2;
                return EnumC14070ye2.f61313c;
            case 4:
                InterfaceC13592vi0 interfaceC13592vi0 = (InterfaceC13592vi0) obj;
                InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) this.f22241k;
                InterfaceC10548d02 interfaceC10548d022 = (InterfaceC10548d02) this.f22240j;
                BI1 bi1 = (BI1) interfaceC13592vi0;
                bi1.m497c(interfaceC10548d022 != null ? ((Number) interfaceC10548d022.getValue()).floatValue() : 1.0f);
                bi1.m503o(interfaceC10548d02 != null ? ((Number) interfaceC10548d02.getValue()).floatValue() : 1.0f);
                bi1.m504q(interfaceC10548d02 != null ? ((Number) interfaceC10548d02.getValue()).floatValue() : 1.0f);
                InterfaceC10548d02 interfaceC10548d023 = (InterfaceC10548d02) this.f22242l;
                bi1.m508x(interfaceC10548d023 != null ? ((Gd2) interfaceC10548d023.getValue()).f5155a : Gd2.f5153b);
                return Ti2.f14964a;
            case 5:
                P30 p30 = (P30) this.f22242l;
                int ordinal = ((EnumC10549d10) obj).ordinal();
                Gd2 gd2 = null;
                if (ordinal == 0) {
                    C10808ee2 c10808ee2 = p30.f11322a;
                } else if (ordinal == 1) {
                    gd2 = (Gd2) this.f22240j;
                } else {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    C10808ee2 c10808ee22 = p30.f11322a;
                }
                return new Gd2(gd2 != null ? gd2.f5155a : Gd2.f5153b);
            case 6:
                C11612jb0 c11612jb0 = (C11612jb0) obj;
                if (AbstractC10379bz0.m10859k(c11612jb0, (C11612jb0) this.f22240j)) {
                    booleanValue = false;
                } else {
                    if (AbstractC10379bz0.m10859k(c11612jb0, ((C9786Va0) this.f22241k).f16341c)) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    booleanValue = ((Boolean) ((EI0) this.f22242l).invoke(c11612jb0)).booleanValue();
                }
                return Boolean.valueOf(booleanValue);
            default:
                C9413Ob2 c9413Ob2 = (C9413Ob2) this.f22240j;
                long m5281a = c9413Ob2.m5281a();
                C9251Lb2 c9251Lb2 = (C9251Lb2) this.f22241k;
                if (C1691ZX.m8998d(m5281a, c9251Lb2.f8781b) < 0) {
                    long j = c9251Lb2.f8781b;
                    AtomicReference atomicReference = c9413Ob2.f10987b;
                    C9305Mb2 c9305Mb2 = new C9305Mb2(j);
                    while (true) {
                        Object obj2 = atomicReference.get();
                        Object invoke = c9305Mb2.invoke(obj2);
                        while (!atomicReference.compareAndSet(obj2, invoke)) {
                            if (atomicReference.get() != obj2) {
                                break;
                            }
                        }
                    }
                }
                AbstractC13263th0.m34687G(c9413Ob2, null, null, new WR1((C9888Wx0) this.f22242l, null), 3);
                return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1991c3(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.f22239i = i;
        this.f22240j = obj;
        this.f22241k = obj2;
        this.f22242l = obj3;
    }
}
