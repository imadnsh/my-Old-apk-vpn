package com.applovin.impl.communicator;

import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorMessagingService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p000.RunnableC12416oV0;
import p000.ThreadFactoryC2030cd;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class MessagingServiceImpl implements AppLovinCommunicatorMessagingService {

    /* renamed from: a */
    private ScheduledThreadPoolExecutor f23881a;

    /* renamed from: b */
    private final Object f23882b = new Object();

    /* renamed from: c */
    private final Map f23883c = new HashMap();

    /* renamed from: d */
    private final Object f23884d = new Object();

    /* renamed from: a */
    private Queue m12016a(String str) {
        LinkedList linkedList;
        synchronized (this.f23884d) {
            try {
                Queue queue = (Queue) this.f23883c.get(str);
                linkedList = queue != null ? new LinkedList(queue) : new LinkedList();
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedList;
    }

    /* renamed from: b */
    private void m12019b(CommunicatorMessageImpl communicatorMessageImpl) {
        if (communicatorMessageImpl.sticky) {
            synchronized (this.f23884d) {
                try {
                    Queue queue = (Queue) this.f23883c.get(communicatorMessageImpl.getTopic());
                    if (queue != null) {
                        queue.add(communicatorMessageImpl);
                        if (queue.size() > 10) {
                            queue.remove();
                        }
                    } else {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(communicatorMessageImpl);
                        this.f23883c.put(communicatorMessageImpl.getTopic(), linkedList);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: c */
    private void m12020c(CommunicatorMessageImpl communicatorMessageImpl) {
        ScheduledThreadPoolExecutor m12017a = m12017a();
        this.f23881a = m12017a;
        m12017a.execute(new RunnableC12416oV0(communicatorMessageImpl, 6));
    }

    public void maybeSendStickyMessages(String str) {
        Iterator it = m12016a(str).iterator();
        while (it.hasNext()) {
            m12020c((CommunicatorMessageImpl) it.next());
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorMessagingService
    public void publish(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        m12020c(appLovinCommunicatorMessage);
        m12019b(appLovinCommunicatorMessage);
    }

    public String toString() {
        return "MessagingServiceImpl{}";
    }

    /* renamed from: a */
    private ScheduledThreadPoolExecutor m12017a() {
        synchronized (this.f23882b) {
            try {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f23881a;
                if (scheduledThreadPoolExecutor != null) {
                    return scheduledThreadPoolExecutor;
                }
                return new ScheduledThreadPoolExecutor(1, new ThreadFactoryC2030cd(1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ Thread m12015a(Runnable runnable) {
        Thread thread = new Thread(runnable, "AppLovinSdk:communicator");
        thread.setPriority(1);
        thread.setDaemon(true);
        return thread;
    }
}
