package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AbstractC7399o;
import java.util.concurrent.ConcurrentHashMap;
import p000.O02;

/* renamed from: io.sentry.T1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6859T1 implements InterfaceC6831M0 {

    /* renamed from: a */
    public boolean f47542a;

    /* renamed from: b */
    public Double f47543b;

    /* renamed from: c */
    public boolean f47544c;

    /* renamed from: d */
    public Double f47545d;

    /* renamed from: e */
    public String f47546e;

    /* renamed from: f */
    public boolean f47547f;

    /* renamed from: g */
    public boolean f47548g;

    /* renamed from: h */
    public int f47549h;

    /* renamed from: i */
    public boolean f47550i;

    /* renamed from: j */
    public boolean f47551j;

    /* renamed from: k */
    public boolean f47552k;

    /* renamed from: l */
    public boolean f47553l;

    /* renamed from: m */
    public EnumC7416w1 f47554m;

    /* renamed from: n */
    public ConcurrentHashMap f47555n;

    public C6859T1(SentryAndroidOptions sentryAndroidOptions, O02 o02) {
        this.f47544c = ((Boolean) o02.f10593a).booleanValue();
        this.f47545d = (Double) o02.f10594b;
        this.f47542a = ((Boolean) o02.f10596d).booleanValue();
        this.f47543b = (Double) o02.f10597e;
        this.f47550i = sentryAndroidOptions.getInternalTracesSampler().m31208b(AbstractC7399o.m31303a().m31300c());
        this.f47546e = sentryAndroidOptions.getProfilingTracesDirPath();
        this.f47547f = sentryAndroidOptions.isProfilingEnabled();
        this.f47548g = sentryAndroidOptions.isContinuousProfilingEnabled();
        this.f47554m = sentryAndroidOptions.getProfileLifecycle();
        this.f47549h = sentryAndroidOptions.getProfilingTracesHz();
        this.f47551j = sentryAndroidOptions.isEnableAppStartProfiling();
        this.f47552k = sentryAndroidOptions.isStartProfilerOnAppStart();
        this.f47553l = sentryAndroidOptions.isEnableLegacyProfiling();
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("profile_sampled").mo30647u(iLogger, Boolean.valueOf(this.f47542a));
        interfaceC7263p1.mo30639l("profile_sample_rate").mo30647u(iLogger, this.f47543b);
        interfaceC7263p1.mo30639l("continuous_profile_sampled").mo30647u(iLogger, Boolean.valueOf(this.f47550i));
        interfaceC7263p1.mo30639l("trace_sampled").mo30647u(iLogger, Boolean.valueOf(this.f47544c));
        interfaceC7263p1.mo30639l("trace_sample_rate").mo30647u(iLogger, this.f47545d);
        interfaceC7263p1.mo30639l("profiling_traces_dir_path").mo30647u(iLogger, this.f47546e);
        interfaceC7263p1.mo30639l("is_profiling_enabled").mo30647u(iLogger, Boolean.valueOf(this.f47547f));
        interfaceC7263p1.mo30639l("is_continuous_profiling_enabled").mo30647u(iLogger, Boolean.valueOf(this.f47548g));
        interfaceC7263p1.mo30639l("profile_lifecycle").mo30647u(iLogger, this.f47554m.name());
        interfaceC7263p1.mo30639l("profiling_traces_hz").mo30647u(iLogger, Integer.valueOf(this.f47549h));
        interfaceC7263p1.mo30639l("is_enable_app_start_profiling").mo30647u(iLogger, Boolean.valueOf(this.f47551j));
        interfaceC7263p1.mo30639l("is_start_profiler_on_app_start").mo30647u(iLogger, Boolean.valueOf(this.f47552k));
        interfaceC7263p1.mo30639l("enable_legacy_profiling").mo30647u(iLogger, Boolean.valueOf(this.f47553l));
        ConcurrentHashMap concurrentHashMap = this.f47555n;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f47555n, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
