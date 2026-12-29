package io.sentry.internal.modules;

import android.content.Context;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AbstractC7386b;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: io.sentry.internal.modules.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7221f extends AbstractC7219d {

    /* renamed from: e */
    public final /* synthetic */ int f48821e = 1;

    /* renamed from: f */
    public final Object f48822f;

    public C7221f(List list, ILogger iLogger) {
        super(iLogger);
        this.f48822f = list;
    }

    @Override // io.sentry.internal.modules.AbstractC7219d
    /* renamed from: b */
    public final Map mo31145b() {
        switch (this.f48821e) {
            case 0:
                ILogger iLogger = this.f48817a;
                TreeMap treeMap = new TreeMap();
                try {
                    InputStream resourceAsStream = ((ClassLoader) this.f48822f).getResourceAsStream("sentry-external-modules.txt");
                    try {
                        if (resourceAsStream == null) {
                            iLogger.mo30505i(EnumC7361t2.INFO, "%s file was not found.", "sentry-external-modules.txt");
                            if (resourceAsStream != null) {
                                resourceAsStream.close();
                            }
                        } else {
                            TreeMap m31146c = m31146c(resourceAsStream);
                            resourceAsStream.close();
                            treeMap = m31146c;
                        }
                    } catch (Throwable th) {
                        if (resourceAsStream != null) {
                            try {
                                resourceAsStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    iLogger.mo30504f(EnumC7361t2.INFO, "Access to resources failed.", e);
                } catch (SecurityException e2) {
                    iLogger.mo30504f(EnumC7361t2.INFO, "Access to resources denied.", e2);
                }
                return treeMap;
            case 1:
                ILogger iLogger2 = this.f48817a;
                TreeMap treeMap2 = new TreeMap();
                try {
                    InputStream open = ((Context) this.f48822f).getAssets().open("sentry-external-modules.txt");
                    try {
                        TreeMap m31146c2 = m31146c(open);
                        if (open != null) {
                            open.close();
                        }
                        return m31146c2;
                    } finally {
                    }
                } catch (FileNotFoundException unused) {
                    iLogger2.mo30505i(EnumC7361t2.INFO, "%s file was not found.", "sentry-external-modules.txt");
                    return treeMap2;
                } catch (IOException e3) {
                    iLogger2.mo30504f(EnumC7361t2.ERROR, "Error extracting modules.", e3);
                    return treeMap2;
                }
            default:
                TreeMap treeMap3 = new TreeMap();
                Iterator it = ((List) this.f48822f).iterator();
                while (it.hasNext()) {
                    Map mo31144a = ((InterfaceC7216a) it.next()).mo31144a();
                    if (mo31144a != null) {
                        treeMap3.putAll(mo31144a);
                    }
                }
                return treeMap3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7221f(ILogger iLogger) {
        super(iLogger);
        ClassLoader classLoader = C7221f.class.getClassLoader();
        this.f48822f = AbstractC7386b.m31263d(classLoader);
    }

    public C7221f(Context context, SentryAndroidOptions sentryAndroidOptions) {
        super(sentryAndroidOptions.getLogger());
        Context applicationContext = context.getApplicationContext();
        this.f48822f = applicationContext != null ? applicationContext : context;
        try {
            sentryAndroidOptions.getExecutorService().submit(new RunnableC7022t(this, 9));
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "AssetsModulesLoader submit failed", th);
        }
    }
}
