package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.L4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3489L4 implements InterfaceC4995f9, InterfaceC4973e9 {

    /* renamed from: a */
    private final InterfaceC3510M7 f28870a;

    /* JADX WARN: Multi-variable type inference failed */
    public C3489L4() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.ironsource.InterfaceC4973e9
    /* renamed from: a */
    public void mo18937a(Context context, EnumC3471K4 enumC3471K4, String str, String str2) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(enumC3471K4, "source");
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(str2, "value");
        InterfaceC3579Q4 mo19030a = this.f28870a.mo19030a(context, enumC3471K4);
        if (mo19030a != null) {
            mo19030a.mo19102b(str, str2);
            return;
        }
        IronLog.INTERNAL.error("Shared storage does not exist for source: " + enumC3471K4);
    }

    public C3489L4(InterfaceC3510M7 interfaceC3510M7) {
        AbstractC10379bz0.m10865q(interfaceC3510M7, "sharedSignalsStorageFactory");
        this.f28870a = interfaceC3510M7;
    }

    @Override // com.ironsource.InterfaceC4995f9
    /* renamed from: a */
    public String mo18936a(Context context, EnumC3471K4 enumC3471K4, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(enumC3471K4, "source");
        AbstractC10379bz0.m10865q(str, "key");
        InterfaceC3579Q4 mo19030a = this.f28870a.mo19030a(context, enumC3471K4);
        if (mo19030a != null) {
            return InterfaceC3579Q4.m19378a(mo19030a, str, null, 2, null);
        }
        IronLog.INTERNAL.error("Shared storage does not exist for source: " + enumC3471K4);
        return null;
    }

    public /* synthetic */ C3489L4(InterfaceC3510M7 interfaceC3510M7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C3543O4() : interfaceC3510M7);
    }
}
