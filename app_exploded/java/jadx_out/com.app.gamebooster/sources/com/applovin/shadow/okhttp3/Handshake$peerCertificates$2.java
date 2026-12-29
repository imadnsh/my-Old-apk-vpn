package com.applovin.shadow.okhttp3;

import com.vungle.ads.internal.protos.Sdk;
import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import p000.C12994s00;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m32050d2 = {"<anonymous>", "", "Ljava/security/cert/Certificate;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Handshake$peerCertificates$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ InterfaceC13254te0 $peerCertificatesFn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Handshake$peerCertificates$2(InterfaceC13254te0 interfaceC13254te0) {
        super(0);
        this.$peerCertificatesFn = interfaceC13254te0;
    }

    @Override // p000.InterfaceC13254te0
    public final List<Certificate> invoke() {
        try {
            return (List) this.$peerCertificatesFn.invoke();
        } catch (SSLPeerUnverifiedException unused) {
            return C12994s00.f56619a;
        }
    }
}
