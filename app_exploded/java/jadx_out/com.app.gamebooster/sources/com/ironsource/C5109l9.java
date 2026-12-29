package com.ironsource;

import android.graphics.drawable.Drawable;
import android.webkit.URLUtil;
import java.io.File;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8978Ga2;

/* renamed from: com.ironsource.l9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5109l9 implements InterfaceC5131m9 {

    /* renamed from: a */
    private final InterfaceC4990f4 f35499a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5109l9() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    private final Object m22253b(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return AbstractC13426uh0.m34972o(new Exception("file does not exists"));
        }
        Drawable createFromPath = Drawable.createFromPath(file.getPath());
        return createFromPath == null ? AbstractC13426uh0.m34972o(new Exception("failed to create a drawable")) : createFromPath;
    }

    /* renamed from: c */
    private final Object m22254c(String str) {
        InputStream mo20035a = this.f35499a.mo20035a(str);
        try {
            Drawable createFromStream = Drawable.createFromStream(mo20035a, new File(str).getName());
            AbstractC8978Ga2.m2713q(mo20035a, null);
            return createFromStream == null ? AbstractC13426uh0.m34972o(new Exception("failed to create a drawable")) : createFromStream;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8978Ga2.m2713q(mo20035a, th);
                throw th2;
            }
        }
    }

    /* renamed from: d */
    private final boolean m22255d(String str) {
        return URLUtil.isHttpsUrl(str);
    }

    @Override // com.ironsource.InterfaceC5131m9
    /* renamed from: a */
    public Object mo22256a(String str) {
        AbstractC10379bz0.m10865q(str, "url");
        try {
            return m22255d(str) ? m22254c(str) : m22253b(str);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return AbstractC13426uh0.m34972o(e);
        }
    }

    public C5109l9(InterfaceC4990f4 interfaceC4990f4) {
        AbstractC10379bz0.m10865q(interfaceC4990f4, "connectionFactory");
        this.f35499a = interfaceC4990f4;
    }

    public /* synthetic */ C5109l9(InterfaceC4990f4 interfaceC4990f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C3686W4.f30111a : interfaceC4990f4);
    }
}
