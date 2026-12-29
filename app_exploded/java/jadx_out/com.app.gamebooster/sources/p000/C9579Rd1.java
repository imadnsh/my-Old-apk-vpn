package p000;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.functions.Function1;

/* renamed from: Rd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9579Rd1 {

    /* renamed from: a */
    public static final C9579Rd1 f13266a = new C9579Rd1();

    /* renamed from: a */
    public final OnBackInvokedCallback m6450a(Function1 function1, Function1 function12, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02) {
        AbstractC10379bz0.m10865q(function1, "onBackStarted");
        AbstractC10379bz0.m10865q(function12, "onBackProgressed");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "onBackInvoked");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "onBackCancelled");
        return new C9525Qd1(function1, function12, interfaceC13254te0, interfaceC13254te02);
    }
}
