package io.sentry.android.replay;

import io.sentry.InterfaceC6816I1;
import io.sentry.InterfaceC7168f0;
import java.util.ArrayList;
import org.apache.commons.p027io.FilenameUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.YE1;

/* renamed from: io.sentry.android.replay.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C7072k implements InterfaceC6816I1 {

    /* renamed from: a */
    public final /* synthetic */ int f48438a;

    /* renamed from: b */
    public final /* synthetic */ YE1 f48439b;

    public /* synthetic */ C7072k(YE1 ye1, int i) {
        this.f48438a = i;
        this.f48439b = ye1;
    }

    @Override // io.sentry.InterfaceC6816I1
    /* renamed from: h */
    public final void mo10650h(InterfaceC7168f0 interfaceC7168f0) {
        int i = this.f48438a;
        YE1 ye1 = this.f48439b;
        switch (i) {
            case 0:
                int i2 = ReplayIntegration.f48327p;
                AbstractC10379bz0.m10865q(interfaceC7168f0, "it");
                String screen = interfaceC7168f0.getScreen();
                ye1.f18428a = screen != null ? AbstractC13814x12.m35618d1(FilenameUtils.EXTENSION_SEPARATOR, screen, screen) : null;
                break;
            default:
                AbstractC10379bz0.m10865q(interfaceC7168f0, "scope");
                ye1.f18428a = new ArrayList(interfaceC7168f0.mo30493t());
                break;
        }
    }
}
