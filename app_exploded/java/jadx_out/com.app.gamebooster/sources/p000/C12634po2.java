package p000;

import com.onesignal.core.activities.PermissionsActivity;
import kotlin.Lazy;

/* renamed from: po2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12634po2 implements Lazy {

    /* renamed from: a */
    public final XD0 f55108a;

    /* renamed from: b */
    public final PermissionsActivity.C5475b f55109b;

    /* renamed from: c */
    public final PermissionsActivity.C5474a f55110c;

    /* renamed from: d */
    public final PermissionsActivity.C5476c f55111d;

    /* renamed from: e */
    public AbstractC12305no2 f55112e;

    public C12634po2(XD0 xd0, PermissionsActivity.C5475b c5475b, PermissionsActivity.C5474a c5474a, PermissionsActivity.C5476c c5476c) {
        AbstractC10379bz0.m10865q(xd0, "viewModelClass");
        this.f55108a = xd0;
        this.f55109b = c5475b;
        this.f55110c = c5474a;
        this.f55111d = c5476c;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        AbstractC12305no2 abstractC12305no2 = this.f55112e;
        if (abstractC12305no2 != null) {
            return abstractC12305no2;
        }
        RQ1 rq1 = new RQ1((C13286to2) this.f55109b.invoke(), (InterfaceC12960ro2) this.f55110c.invoke(), (AbstractC8161tH) this.f55111d.invoke());
        XD0 xd0 = this.f55108a;
        AbstractC10379bz0.m10865q(xd0, "modelClass");
        String mo8167h = xd0.mo8167h();
        if (mo8167h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        AbstractC12305no2 m6389g = rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), xd0);
        this.f55112e = m6389g;
        return m6389g;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.f55112e != null;
    }
}
