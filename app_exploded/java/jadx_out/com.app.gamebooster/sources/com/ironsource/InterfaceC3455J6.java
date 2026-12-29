package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.J6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC3455J6 {
    /* renamed from: a */
    void mo18694a();

    /* renamed from: a */
    void mo18695a(C12400oN0 c12400oN0);

    /* renamed from: b */
    void mo18696b(IronSourceError ironSourceError);

    /* renamed from: b */
    void mo18697b(C12400oN0 c12400oN0);

    /* renamed from: c */
    void mo18698c(IronSourceError ironSourceError);

    default void onAdInfoChanged(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
    }
}
