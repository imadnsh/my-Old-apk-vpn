package com.ironsource.mediationsdk.logger;

import com.ironsource.C5367ub;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class IronSourceLoggerManager extends IronSourceLogger {

    /* renamed from: d */
    private static volatile IronSourceLoggerManager f36451d;

    /* renamed from: c */
    private final List<IronSourceLogger> f36452c;

    private IronSourceLoggerManager(String str) {
        super(str, 3);
        this.f36452c = new CopyOnWriteArrayList();
        m22828c();
    }

    /* renamed from: c */
    private void m22828c() {
        this.f36452c.add(new C5169a(0));
    }

    public static IronSourceLoggerManager getLogger() {
        if (f36451d == null) {
            synchronized (IronSourceLoggerManager.class) {
                try {
                    if (f36451d == null) {
                        f36451d = new IronSourceLoggerManager("IronSourceLoggerManager");
                    }
                } finally {
                }
            }
        }
        return f36451d;
    }

    /* renamed from: a */
    public void m22829a(IronSourceLogger.IronSourceTag ironSourceTag, C5367ub c5367ub) {
        if (m22827a(c5367ub.m24396a())) {
            return;
        }
        m22831a(ironSourceTag, c5367ub.m24397c(), c5367ub.m24396a());
    }

    public void addLogger(IronSourceLogger ironSourceLogger) {
        this.f36452c.add(ironSourceLogger);
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    @Deprecated(forRemoval = true, since = "8.3.0")
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
        if (m22827a(i)) {
            return;
        }
        m22831a(ironSourceTag, str, i);
    }

    @Override // com.ironsource.mediationsdk.logger.IronSourceLogger
    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        if (th == null) {
            Iterator<IronSourceLogger> it = this.f36452c.iterator();
            while (it.hasNext()) {
                it.next().log(ironSourceTag, str, 3);
            }
        } else {
            Iterator<IronSourceLogger> it2 = this.f36452c.iterator();
            while (it2.hasNext()) {
                it2.next().logException(ironSourceTag, str, th);
            }
        }
    }

    public void onLog(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
        log(ironSourceTag, str, i);
    }

    public void setLoggerDebugLevel(String str, int i) {
        if (str == null) {
            return;
        }
        IronSourceLogger m22826a = m22826a(str);
        if (m22826a == null) {
            log(IronSourceLogger.IronSourceTag.NATIVE, "Failed to find logger:setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i + ")", 0);
            return;
        }
        if (i < 0 || i > 3) {
            this.f36452c.remove(m22826a);
            return;
        }
        log(IronSourceLogger.IronSourceTag.NATIVE, "setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i + ")", 0);
        m22826a.setDebugLevel(i);
    }

    /* renamed from: a */
    public void m22830a(IronSourceLogger.IronSourceTag ironSourceTag, C5367ub c5367ub, Throwable th) {
        if (m22827a(c5367ub.m24396a())) {
            return;
        }
        logException(ironSourceTag, c5367ub.m24397c(), th);
    }

    private IronSourceLoggerManager(String str, int i) {
        super(str, i);
        this.f36452c = new CopyOnWriteArrayList();
        m22828c();
    }

    /* renamed from: a */
    private boolean m22827a(int i) {
        return i < this.f36447a;
    }

    /* renamed from: a */
    public void m22831a(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
        for (IronSourceLogger ironSourceLogger : this.f36452c) {
            if (ironSourceLogger.m22823a() <= i) {
                ironSourceLogger.log(ironSourceTag, str, i);
            }
        }
    }

    public static IronSourceLoggerManager getLogger(int i) {
        IronSourceLoggerManager logger = getLogger();
        logger.f36447a = i;
        return logger;
    }

    /* renamed from: a */
    private IronSourceLogger m22826a(String str) {
        for (IronSourceLogger ironSourceLogger : this.f36452c) {
            if (ironSourceLogger.m22824b().equals(str)) {
                return ironSourceLogger;
            }
        }
        return null;
    }
}
