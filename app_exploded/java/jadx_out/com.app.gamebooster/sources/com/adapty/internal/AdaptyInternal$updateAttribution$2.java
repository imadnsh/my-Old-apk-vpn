package com.adapty.internal;

import com.adapty.internal.domain.ProfileInteractor;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"Ly90;", "LTi2;", "invoke", "()Ly90;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyInternal$updateAttribution$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $attributionJson;
    final /* synthetic */ String $source;
    final /* synthetic */ AdaptyInternal this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyInternal$updateAttribution$2(AdaptyInternal adaptyInternal, String str, String str2) {
        super(0);
        this.this$0 = adaptyInternal;
        this.$attributionJson = str;
        this.$source = str2;
    }

    @Override // p000.InterfaceC13254te0
    public final InterfaceC13999y90 invoke() {
        ProfileInteractor profileInteractor;
        profileInteractor = this.this$0.profileInteractor;
        return profileInteractor.updateAttribution(this.$attributionJson, this.$source);
    }
}
