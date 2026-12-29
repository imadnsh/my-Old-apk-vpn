package p000;

import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class NN0 implements PN0 {

    /* renamed from: a */
    public final /* synthetic */ int f10094a;

    /* renamed from: b */
    public final /* synthetic */ Object f10095b;

    /* renamed from: c */
    public final /* synthetic */ Serializable f10096c;

    /* renamed from: d */
    public final /* synthetic */ Object f10097d;

    public /* synthetic */ NN0(Object obj, Serializable serializable, Object obj2, int i) {
        this.f10094a = i;
        this.f10095b = obj;
        this.f10096c = serializable;
        this.f10097d = obj2;
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        switch (this.f10094a) {
            case 0:
                C10933fO0 c10933fO0 = (C10933fO0) this.f10095b;
                YE1 ye1 = (YE1) this.f10096c;
                Function1 function1 = (Function1) this.f10097d;
                int i = ON0.f10865a[en0.ordinal()];
                if (i == 1) {
                    ye1.f18428a = function1.invoke(c10933fO0);
                    break;
                } else if (i == 2) {
                    InterfaceC11096gO0 interfaceC11096gO0 = (InterfaceC11096gO0) ye1.f18428a;
                    if (interfaceC11096gO0 != null) {
                        interfaceC11096gO0.runStopOrDisposeEffect();
                    }
                    ye1.f18428a = null;
                    break;
                }
                break;
            default:
                C13240tZ0 c13240tZ0 = (C13240tZ0) this.f10095b;
                FN0 fn0 = (FN0) this.f10096c;
                JZ0 jz0 = (JZ0) this.f10097d;
                c13240tZ0.getClass();
                Runnable runnable = c13240tZ0.f57805a;
                CopyOnWriteArrayList copyOnWriteArrayList = c13240tZ0.f57806b;
                EN0.Companion.getClass();
                int ordinal = fn0.ordinal();
                EN0 en02 = null;
                if (en0 != (ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : EN0.ON_RESUME : EN0.ON_START : EN0.ON_CREATE)) {
                    EN0 en03 = EN0.ON_DESTROY;
                    if (en0 != en03) {
                        int ordinal2 = fn0.ordinal();
                        if (ordinal2 == 2) {
                            en02 = en03;
                        } else if (ordinal2 == 3) {
                            en02 = EN0.ON_STOP;
                        } else if (ordinal2 == 4) {
                            en02 = EN0.ON_PAUSE;
                        }
                        if (en0 == en02) {
                            copyOnWriteArrayList.remove(jz0);
                            runnable.run();
                            break;
                        }
                    } else {
                        c13240tZ0.m34653b(jz0);
                        break;
                    }
                } else {
                    copyOnWriteArrayList.add(jz0);
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
