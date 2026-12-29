package p000;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class BI0 implements InterfaceC13657w32 {

    /* renamed from: a */
    public final /* synthetic */ Context f944a;

    public /* synthetic */ BI0(Context context) {
        this.f944a = context;
    }

    @Override // p000.InterfaceC13657w32
    /* renamed from: f */
    public InterfaceC13820x32 mo495f(ZT1 zt1) {
        Context context = this.f944a;
        AbstractC10379bz0.m10865q(context, "$context");
        String str = (String) zt1.f19287d;
        CK0 ck0 = (CK0) zt1.f19288e;
        AbstractC10379bz0.m10865q(ck0, "callback");
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        return new C11132ge0(context, str, ck0, true, true);
    }
}
