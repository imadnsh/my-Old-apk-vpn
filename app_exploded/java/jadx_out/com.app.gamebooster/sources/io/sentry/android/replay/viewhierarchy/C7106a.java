package io.sentry.android.replay.viewhierarchy;

import androidx.compose.p003ui.node.LayoutNode;
import java.lang.reflect.Method;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: io.sentry.android.replay.viewhierarchy.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7106a extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public static final C7106a f48545i = new C7106a(0);

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        try {
            Method declaredMethod = LayoutNode.class.getDeclaredMethod("getCollapsedSemantics$ui_release", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }
}
