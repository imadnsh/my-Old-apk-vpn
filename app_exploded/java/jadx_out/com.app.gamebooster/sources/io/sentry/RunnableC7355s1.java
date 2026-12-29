package io.sentry;

import com.adjust.sdk.Constants;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.cache.C7132c;
import io.sentry.cache.InterfaceC7133d;
import io.sentry.config.AbstractC7152a;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.protocol.C7307w;
import io.sentry.util.C7385a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Date;

/* renamed from: io.sentry.s1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC7355s1 implements Runnable {

    /* renamed from: b */
    public static final Charset f49328b = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final SentryAndroidOptions f49329a;

    public RunnableC7355s1(SentryAndroidOptions sentryAndroidOptions) {
        this.f49329a = sentryAndroidOptions;
    }

    /* renamed from: a */
    public final Date m31242a(File file) {
        SentryAndroidOptions sentryAndroidOptions = this.f49329a;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f49328b));
            try {
                String readLine = bufferedReader.readLine();
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Crash marker file has %s timestamp.", readLine);
                Date m31054x = AbstractC7152a.m31054x(readLine);
                bufferedReader.close();
                return m31054x;
            } finally {
            }
        } catch (IOException e) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Error reading the crash marker file.", e);
            return null;
        } catch (IllegalArgumentException e2) {
            sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, e2, "Error converting the crash timestamp.", new Object[0]);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        SentryAndroidOptions sentryAndroidOptions = this.f49329a;
        String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Cache dir is not set, not finalizing the previous session.", new Object[0]);
            return;
        }
        InterfaceC7133d envelopeDiskCache = sentryAndroidOptions.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof C7132c) && !((C7132c) envelopeDiskCache).m30975l()) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Timed out waiting to flush previous session to its own file in session finalizer.", new Object[0]);
            return;
        }
        Charset charset = C7132c.f48600i;
        File file = new File(cacheDirPath, "previous_session.json");
        InterfaceC7251n0 serializer = sentryAndroidOptions.getSerializer();
        if (file.exists()) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f49328b));
                try {
                    C7171f3 c7171f3 = (C7171f3) serializer.mo30581d(bufferedReader, C7171f3.class);
                    if (c7171f3 == null) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                    } else {
                        File file2 = new File(sentryAndroidOptions.getCacheDirPath(), ".sentry-native/last_crash");
                        EnumC7166e3 enumC7166e3 = c7171f3.f48705g;
                        EnumC7166e3 enumC7166e32 = EnumC7166e3.Crashed;
                        if (enumC7166e3 == enumC7166e32) {
                            C6888a2 c6888a2 = C6888a2.f47627d;
                            C7385a c7385a = c6888a2.f47630c;
                            c7385a.m31259c();
                            try {
                                c6888a2.f47628a = false;
                                c6888a2.f47629b = null;
                                c7385a.close();
                                c6888a2.m30682a(true);
                            } finally {
                            }
                        } else if (file2.exists()) {
                            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Crash marker file exists, last Session is gonna be Crashed.", new Object[0]);
                            Date m31242a = m31242a(file2);
                            c7171f3.m31117c(enumC7166e32, null, true, null);
                            c7171f3.m31116b(m31242a);
                        } else if (c7171f3.f48712n == null) {
                            c7171f3.m31116b(new Date());
                        }
                        if (file2.exists() && !file2.delete()) {
                            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to delete the crash marker file. %s.", file2.getAbsolutePath());
                        }
                        AbstractC6855S1.m30601d().mo30559i(new C7213c((C7307w) null, sentryAndroidOptions.getSdkVersion(), C7201i2.m31130e(serializer, c7171f3)), new C6826L());
                    }
                    bufferedReader.close();
                } finally {
                }
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Error processing previous session.", th);
            }
            if (file.delete()) {
                return;
            }
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to delete the previous session file.", new Object[0]);
        }
    }
}
