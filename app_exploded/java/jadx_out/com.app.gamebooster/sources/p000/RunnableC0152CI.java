package p000;

import android.net.Uri;
import android.os.Bundle;

/* renamed from: CI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0152CI implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f1773a;

    /* renamed from: b */
    public final /* synthetic */ Uri f1774b;

    /* renamed from: c */
    public final /* synthetic */ boolean f1775c;

    /* renamed from: d */
    public final /* synthetic */ Bundle f1776d;

    /* renamed from: e */
    public final /* synthetic */ BinderC0347FI f1777e;

    public RunnableC0152CI(BinderC0347FI binderC0347FI, int i, Uri uri, boolean z, Bundle bundle) {
        this.f1777e = binderC0347FI;
        this.f1773a = i;
        this.f1774b = uri;
        this.f1775c = z;
        this.f1776d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1777e.f4134b.onRelationshipValidationResult(this.f1773a, this.f1774b, this.f1775c, this.f1776d);
    }
}
