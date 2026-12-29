package p000;

import android.net.Uri;
import android.view.InputEvent;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: wX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13725wX0 extends AbstractC13888xX0 {

    /* renamed from: a */
    public final AX0 f59767a;

    public C13725wX0(AX0 ax0) {
        this.f59767a = ax0;
    }

    @Override // p000.AbstractC13888xX0
    /* renamed from: b */
    public ListenableFuture mo35401b() {
        return AbstractC11188gw2.m29904h(AbstractC13263th0.m34710c(AbstractC1676ZI.m8923b(AbstractC0624JU.f7176a), new C13236tX0(this, null)));
    }

    @Override // p000.AbstractC13888xX0
    /* renamed from: c */
    public ListenableFuture mo35402c(Uri uri, InputEvent inputEvent) {
        AbstractC10379bz0.m10865q(uri, "attributionSource");
        return AbstractC11188gw2.m29904h(AbstractC13263th0.m34710c(AbstractC1676ZI.m8923b(AbstractC0624JU.f7176a), new C13399uX0(this, uri, inputEvent, null)));
    }

    @Override // p000.AbstractC13888xX0
    /* renamed from: d */
    public ListenableFuture mo35403d(Uri uri) {
        AbstractC10379bz0.m10865q(uri, "trigger");
        return AbstractC11188gw2.m29904h(AbstractC13263th0.m34710c(AbstractC1676ZI.m8923b(AbstractC0624JU.f7176a), new C13562vX0(this, uri, null)));
    }

    /* renamed from: e */
    public ListenableFuture m35404e(AbstractC1617YQ abstractC1617YQ) {
        AbstractC10379bz0.m10865q(abstractC1617YQ, "deletionRequest");
        throw null;
    }

    /* renamed from: f */
    public ListenableFuture m35405f(MX1 mx1) {
        AbstractC10379bz0.m10865q(mx1, "request");
        throw null;
    }

    /* renamed from: g */
    public ListenableFuture m35406g(Ar2 ar2) {
        AbstractC10379bz0.m10865q(ar2, "request");
        throw null;
    }

    /* renamed from: h */
    public ListenableFuture m35407h(Br2 br2) {
        AbstractC10379bz0.m10865q(br2, "request");
        throw null;
    }
}
