package com.vungle.ads.internal.task;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.internal.network.C6173r;
import com.vungle.ads.internal.util.PathProvider;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.OM0;

/* renamed from: com.vungle.ads.internal.task.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6288l implements InterfaceC6279c {

    /* renamed from: a */
    public final Context f42596a;

    public C6288l(Context context, PathProvider pathProvider) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        this.f42596a = context;
    }

    @Override // com.vungle.ads.internal.task.InterfaceC6279c
    /* renamed from: a */
    public final int mo28371a(Bundle bundle, InterfaceC6283g interfaceC6283g) {
        AbstractC10379bz0.m10865q(bundle, "bundle");
        AbstractC10379bz0.m10865q(interfaceC6283g, "jobRunner");
        ((C6173r) AbstractC13019s81.m34079V(OM0.f10861a, new C6287k(this.f42596a)).getValue()).m28161b();
        return 0;
    }
}
