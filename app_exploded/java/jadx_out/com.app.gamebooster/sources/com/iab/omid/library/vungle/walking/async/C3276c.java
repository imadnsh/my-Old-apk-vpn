package com.iab.omid.library.vungle.walking.async;

import com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC3275b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.iab.omid.library.vungle.walking.async.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3276c implements AbstractAsyncTaskC3275b.a {

    /* renamed from: a */
    private final BlockingQueue<Runnable> f27926a;

    /* renamed from: b */
    private final ThreadPoolExecutor f27927b;

    /* renamed from: c */
    private final ArrayDeque<AbstractAsyncTaskC3275b> f27928c = new ArrayDeque<>();

    /* renamed from: d */
    private AbstractAsyncTaskC3275b f27929d = null;

    public C3276c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f27926a = linkedBlockingQueue;
        this.f27927b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* renamed from: a */
    private void m17466a() {
        AbstractAsyncTaskC3275b poll = this.f27928c.poll();
        this.f27929d = poll;
        if (poll != null) {
            poll.m17462a(this.f27927b);
        }
    }

    /* renamed from: b */
    public void m17467b(AbstractAsyncTaskC3275b abstractAsyncTaskC3275b) {
        abstractAsyncTaskC3275b.m17460a(this);
        this.f27928c.add(abstractAsyncTaskC3275b);
        if (this.f27929d == null) {
            m17466a();
        }
    }

    @Override // com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC3275b.a
    /* renamed from: a */
    public void mo17463a(AbstractAsyncTaskC3275b abstractAsyncTaskC3275b) {
        this.f27929d = null;
        m17466a();
    }
}
