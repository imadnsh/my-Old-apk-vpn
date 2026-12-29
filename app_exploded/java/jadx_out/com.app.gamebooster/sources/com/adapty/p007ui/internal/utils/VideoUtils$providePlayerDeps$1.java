package com.adapty.p007ui.internal.utils;

import android.content.Context;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC0255Ds;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LDs;", "invoke", "()LDs;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class VideoUtils$providePlayerDeps$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Context $context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoUtils$providePlayerDeps$1(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // p000.InterfaceC13254te0
    public final InterfaceC0255Ds invoke() {
        InterfaceC0255Ds createPlayerCache;
        createPlayerCache = VideoUtils.createPlayerCache(this.$context);
        return createPlayerCache;
    }
}
