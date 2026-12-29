package p000;

import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* renamed from: Nd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9363Nd1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f10347i;

    /* renamed from: j */
    public final /* synthetic */ C9741Ud1 f10348j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9363Nd1(C9741Ud1 c9741Ud1, int i) {
        super(1);
        this.f10347i = i;
        this.f10348j = c9741Ud1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f10347i) {
            case 0:
                C8192tl c8192tl = (C8192tl) obj;
                AbstractC10379bz0.m10865q(c8192tl, "backEvent");
                C9741Ud1 c9741Ud1 = this.f10348j;
                C1181Rh c1181Rh = c9741Ud1.f15601b;
                ListIterator listIterator = c1181Rh.listIterator(c1181Rh.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((AbstractC9309Md1) obj2).isEnabled()) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                AbstractC9309Md1 abstractC9309Md1 = (AbstractC9309Md1) obj2;
                if (c9741Ud1.f15602c != null) {
                    c9741Ud1.m7371c();
                }
                c9741Ud1.f15602c = abstractC9309Md1;
                if (abstractC9309Md1 != null) {
                    abstractC9309Md1.handleOnBackStarted(c8192tl);
                }
                break;
            default:
                C8192tl c8192tl2 = (C8192tl) obj;
                AbstractC10379bz0.m10865q(c8192tl2, "backEvent");
                C9741Ud1 c9741Ud12 = this.f10348j;
                AbstractC9309Md1 abstractC9309Md12 = c9741Ud12.f15602c;
                if (abstractC9309Md12 == null) {
                    C1181Rh c1181Rh2 = c9741Ud12.f15601b;
                    ListIterator listIterator2 = c1181Rh2.listIterator(c1181Rh2.size());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj3 = listIterator2.previous();
                            if (((AbstractC9309Md1) obj3).isEnabled()) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    abstractC9309Md12 = (AbstractC9309Md1) obj3;
                }
                if (abstractC9309Md12 != null) {
                    abstractC9309Md12.handleOnBackProgressed(c8192tl2);
                }
                break;
        }
        return Ti2.f14964a;
    }
}
