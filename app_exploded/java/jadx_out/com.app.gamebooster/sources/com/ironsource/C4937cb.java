package com.ironsource;

import com.ironsource.InterfaceC3334Cb;
import kotlin.NoWhenBranchMatchedException;
import p000.C12400oN0;

/* renamed from: com.ironsource.cb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4937cb {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final String m21311b(InterfaceC3334Cb<C12400oN0> interfaceC3334Cb) {
        if (interfaceC3334Cb instanceof InterfaceC3334Cb.b) {
            return "success";
        }
        if (interfaceC3334Cb instanceof InterfaceC3334Cb.a) {
            return "failure";
        }
        throw new NoWhenBranchMatchedException();
    }
}
