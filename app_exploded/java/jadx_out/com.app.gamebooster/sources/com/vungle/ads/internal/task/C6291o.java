package com.vungle.ads.internal.task;

import android.content.Context;
import com.iab.omid.library.vungle.AbstractC3234d;
import com.vungle.ads.internal.util.PathProvider;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.task.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6291o implements InterfaceC6280d {

    /* renamed from: a */
    public final Context f42597a;

    /* renamed from: b */
    public final PathProvider f42598b;

    public C6291o(Context context, PathProvider pathProvider) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        this.f42597a = context;
        this.f42598b = pathProvider;
    }

    /* renamed from: a */
    public final InterfaceC6279c m28385a(String str) {
        AbstractC10379bz0.m10865q(str, "tag");
        if (str.length() == 0) {
            throw new C6290n("Job tag is null");
        }
        if (str.equals("CleanupJob")) {
            return new C6278b(this.f42597a, this.f42598b);
        }
        if (str.equals("ResendTpatJob")) {
            return new C6288l(this.f42597a, this.f42598b);
        }
        throw new C6290n(AbstractC3234d.m17210a("Unknown Job Type ", str));
    }
}
