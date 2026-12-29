package com.iab.omid.library.applovin.walking.async;

import com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC3205b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.iab.omid.library.applovin.walking.async.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3206c implements AbstractAsyncTaskC3205b.a {

    /* renamed from: a */
    private final BlockingQueue<Runnable> f27754a;

    /* renamed from: b */
    private final ThreadPoolExecutor f27755b;

    /* renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC3205b> f27756c = new ArrayDeque<>();

    /* renamed from: d */
    private AbstractAsyncTaskC3205b f27757d = null;

    public C3206c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f27754a = linkedBlockingQueue;
        this.f27755b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* renamed from: a */
    private void m17141a() {
        AbstractAsyncTaskC3205b poll = this.f27756c.poll();
        this.f27757d = poll;
        if (poll != null) {
            poll.m17137a(this.f27755b);
        }
    }

    /* renamed from: b */
    public void m17142b(AbstractAsyncTaskC3205b abstractAsyncTaskC3205b) {
        abstractAsyncTaskC3205b.m17135a(this);
        this.f27756c.add(abstractAsyncTaskC3205b);
        if (this.f27757d == null) {
            m17141a();
        }
    }

    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC3205b.a
    /* renamed from: a */
    public void mo17138a(AbstractAsyncTaskC3205b abstractAsyncTaskC3205b) {
        this.f27757d = null;
        m17141a();
    }
}
