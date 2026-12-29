package p000;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* renamed from: Cb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0172Cb extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f2072i = 0;

    /* renamed from: j */
    public final /* synthetic */ int f2073j;

    /* renamed from: k */
    public final /* synthetic */ Object f2074k;

    /* renamed from: l */
    public final /* synthetic */ Object f2075l;

    /* renamed from: m */
    public final /* synthetic */ Object f2076m;

    /* renamed from: n */
    public final /* synthetic */ Object f2077n;

    /* renamed from: o */
    public final /* synthetic */ Object f2078o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0172Cb(Context context, Function1 function1, C6417dC c6417dC, InterfaceC13213tL1 interfaceC13213tL1, int i, View view) {
        super(0);
        this.f2074k = context;
        this.f2075l = function1;
        this.f2076m = c6417dC;
        this.f2077n = interfaceC13213tL1;
        this.f2073j = i;
        this.f2078o = view;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f2072i) {
            case 0:
                Context context = (Context) this.f2074k;
                Function1 function1 = (Function1) this.f2075l;
                C6417dC c6417dC = (C6417dC) this.f2076m;
                InterfaceC13213tL1 interfaceC13213tL1 = (InterfaceC13213tL1) this.f2077n;
                KeyEvent.Callback callback = (View) this.f2078o;
                AbstractC10379bz0.m10863o(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
                return new En2(context, function1, c6417dC, interfaceC13213tL1, this.f2073j, (InterfaceC9159Jj1) callback).getLayoutNode();
            default:
                return new C1090QL((Long) this.f2074k, (Long) this.f2075l, (C8754Bx0) this.f2076m, this.f2073j, (InterfaceC11588jP1) this.f2077n, (Locale) this.f2078o);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0172Cb(Long l, Long l2, C8754Bx0 c8754Bx0, int i, InterfaceC11588jP1 interfaceC11588jP1, Locale locale) {
        super(0);
        this.f2074k = l;
        this.f2075l = l2;
        this.f2076m = c8754Bx0;
        this.f2073j = i;
        this.f2077n = interfaceC11588jP1;
        this.f2078o = locale;
    }
}
