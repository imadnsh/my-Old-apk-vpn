package com.adapty.internal.utils;

import android.content.Context;
import android.webkit.WebSettings;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class UserAgentRetriever$retrieveUserAgent$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ UserAgentRetriever this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAgentRetriever$retrieveUserAgent$1(UserAgentRetriever userAgentRetriever) {
        super(0);
        this.this$0 = userAgentRetriever;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36455invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36455invoke() {
        ReentrantReadWriteLock reentrantReadWriteLock;
        ReentrantReadWriteLock reentrantReadWriteLock2;
        Context context;
        try {
            reentrantReadWriteLock2 = this.this$0.lock;
            reentrantReadWriteLock2.writeLock().lock();
            UserAgentRetriever userAgentRetriever = this.this$0;
            context = userAgentRetriever.appContext;
            userAgentRetriever.userAgent = WebSettings.getDefaultUserAgent(context);
        } catch (Throwable unused) {
        }
        reentrantReadWriteLock = this.this$0.lock;
        reentrantReadWriteLock.writeLock().unlock();
    }
}
