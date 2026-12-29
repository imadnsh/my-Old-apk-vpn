package com.adapty.internal.crossplatform.p005ui;

import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"<anonymous>", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "invoke", "()Ljava/lang/Object;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = 176)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$safeInject$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $named;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dependencies$safeInject$1(String str) {
        super(0);
        this.$named = str;
    }

    @Override // p000.InterfaceC13254te0
    public final T invoke() {
        try {
            Dependencies.INSTANCE.getMap$crossplatform_release();
            AbstractC10379bz0.m10849c0();
            throw null;
        } catch (Throwable th) {
            if (C11574jI1.m31478a(AbstractC13426uh0.m34972o(th)) == null) {
                return null;
            }
            AdaptyLogLevel.Companion companion = AdaptyLogLevel.INSTANCE;
            AbstractC10379bz0.m10849c0();
            throw null;
        }
    }
}
