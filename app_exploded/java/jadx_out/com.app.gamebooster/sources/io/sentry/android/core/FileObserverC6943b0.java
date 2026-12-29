package io.sentry.android.core;

import android.os.FileObserver;
import io.sentry.C6826L;
import io.sentry.C7313q1;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.util.AbstractC7386b;
import java.io.File;
import p000.AbstractC8323vk;

/* renamed from: io.sentry.android.core.b0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class FileObserverC6943b0 extends FileObserver {

    /* renamed from: a */
    public final String f47907a;

    /* renamed from: b */
    public final C7313q1 f47908b;

    /* renamed from: c */
    public final ILogger f47909c;

    /* renamed from: d */
    public final long f47910d;

    public FileObserverC6943b0(String str, C7313q1 c7313q1, ILogger iLogger, long j) {
        super(str);
        this.f47907a = str;
        this.f47908b = c7313q1;
        AbstractC7386b.m31279t(iLogger, "Logger is required.");
        this.f47909c = iLogger;
        this.f47910d = j;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        if (str == null || i != 8) {
            return;
        }
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        Integer valueOf = Integer.valueOf(i);
        String str2 = this.f47907a;
        ILogger iLogger = this.f47909c;
        iLogger.mo30505i(enumC7361t2, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", valueOf, str2, str);
        C6826L m31265f = AbstractC7386b.m31265f(new C6934a0(this.f47910d, iLogger));
        StringBuilder m35205p = AbstractC8323vk.m35205p(str2);
        m35205p.append(File.separator);
        m35205p.append(str);
        String sb = m35205p.toString();
        C7313q1 c7313q1 = this.f47908b;
        c7313q1.getClass();
        AbstractC7386b.m31279t(sb, "Path is required.");
        c7313q1.mo30447b(new File(sb), m31265f);
    }
}
