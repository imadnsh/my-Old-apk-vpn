package p000;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: Ka0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9192Ka0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f8052i;

    /* renamed from: j */
    public final /* synthetic */ ViewTreeObserverOnGlobalFocusChangeListenerC9246La0 f8053j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9192Ka0(ViewTreeObserverOnGlobalFocusChangeListenerC9246La0 viewTreeObserverOnGlobalFocusChangeListenerC9246La0, int i) {
        super(1);
        this.f8052i = i;
        this.f8053j = viewTreeObserverOnGlobalFocusChangeListenerC9246La0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f8052i) {
            case 0:
                C6593fu c6593fu = (C6593fu) obj;
                ViewTreeObserverOnGlobalFocusChangeListenerC9246La0 viewTreeObserverOnGlobalFocusChangeListenerC9246La0 = this.f8053j;
                View m33915i = AbstractC12937rh0.m33915i(viewTreeObserverOnGlobalFocusChangeListenerC9246La0);
                if (!m33915i.isFocused() && !m33915i.hasFocus()) {
                    InterfaceC9678Ta0 focusOwner = IK1.m3495t0(viewTreeObserverOnGlobalFocusChangeListenerC9246La0).getFocusOwner();
                    View m2920U = H02.m2920U(viewTreeObserverOnGlobalFocusChangeListenerC9246La0);
                    Integer m5653c = AbstractC9462Pa0.m5653c(c6593fu.f45262a);
                    int[] iArr = new int[2];
                    m2920U.getLocationOnScreen(iArr);
                    int[] iArr2 = new int[2];
                    m33915i.getLocationOnScreen(iArr2);
                    C11612jb0 m10515k = AbstractC10216az0.m10515k(((C9786Va0) focusOwner).f16341c);
                    Rect rect = null;
                    C11403iE1 m10517m = m10515k != null ? AbstractC10216az0.m10517m(m10515k) : null;
                    if (m10517m != null) {
                        int i = (int) m10517m.f47005a;
                        int i2 = iArr[0];
                        int i3 = iArr2[0];
                        int i4 = (int) m10517m.f47006b;
                        int i5 = iArr[1];
                        int i6 = iArr2[1];
                        rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) m10517m.f47007c) + i2) - i3, (((int) m10517m.f47008d) + i5) - i6);
                    }
                    if (!AbstractC9462Pa0.m5652b(m33915i, m5653c, rect)) {
                        c6593fu.f45263b = true;
                    }
                }
                break;
            default:
                AbstractC12937rh0.m33915i(this.f8053j);
                break;
        }
        return Ti2.f14964a;
    }
}
