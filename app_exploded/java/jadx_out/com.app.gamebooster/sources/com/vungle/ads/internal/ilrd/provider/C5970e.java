package com.vungle.ads.internal.ilrd.provider;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.ilrd.provider.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5970e extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ MaxCommunicatorSubscriber f41868a;

    /* renamed from: b */
    public final /* synthetic */ AppLovinCommunicatorMessage f41869b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5970e(MaxCommunicatorSubscriber maxCommunicatorSubscriber, AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        super(0);
        this.f41868a = maxCommunicatorSubscriber;
        this.f41869b = appLovinCommunicatorMessage;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        MaxCommunicatorSubscriber maxCommunicatorSubscriber = this.f41868a;
        Bundle messageData = this.f41869b.getMessageData();
        AbstractC10379bz0.m10864p(messageData, "message.messageData");
        maxCommunicatorSubscriber.getClass();
        return MaxCommunicatorSubscriber.m27819a(messageData);
    }
}
