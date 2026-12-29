package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.internal.C7210a;
import io.sentry.util.C7385a;
import java.io.IOException;
import java.net.URL;
import java.util.Enumeration;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

/* renamed from: io.sentry.w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7414w implements InterfaceC7382u0 {

    /* renamed from: a */
    public final /* synthetic */ int f49477a;

    /* renamed from: b */
    public final SentryAndroidOptions f49478b;

    public /* synthetic */ C7414w(SentryAndroidOptions sentryAndroidOptions, int i) {
        this.f49477a = i;
        this.f49478b = sentryAndroidOptions;
    }

    @Override // io.sentry.InterfaceC7382u0
    /* renamed from: a */
    public final boolean mo31190a() {
        switch (this.f49477a) {
            case 0:
                return C7319r2.m31227d().m31230c(this.f49478b.getFatalLogger());
            default:
                if (C7210a.f48799c == null) {
                    C7385a c7385a = C7210a.f48800d;
                    c7385a.m31259c();
                    try {
                        if (C7210a.f48799c == null) {
                            C7210a.f48799c = new C7210a();
                        }
                        c7385a.close();
                    } catch (Throwable th) {
                        try {
                            c7385a.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                C7210a c7210a = C7210a.f48799c;
                if (!c7210a.f48801a) {
                    try {
                        C7385a c7385a2 = c7210a.f48802b;
                        c7385a2.m31259c();
                        try {
                            if (!c7210a.f48801a) {
                                Enumeration<URL> resources = ClassLoader.getSystemClassLoader().getResources("META-INF/MANIFEST.MF");
                                while (resources.hasMoreElements()) {
                                    try {
                                        Attributes mainAttributes = new Manifest(resources.nextElement().openStream()).getMainAttributes();
                                        if (mainAttributes != null) {
                                            String value = mainAttributes.getValue("Sentry-Opentelemetry-SDK-Name");
                                            String value2 = mainAttributes.getValue("Implementation-Version");
                                            String value3 = mainAttributes.getValue("Sentry-SDK-Name");
                                            String value4 = mainAttributes.getValue("Sentry-SDK-Package-Name");
                                            if (value != null && value2 != null) {
                                                String value5 = mainAttributes.getValue("Sentry-Opentelemetry-Version-Name");
                                                if (value5 != null) {
                                                    C7319r2.m31227d().m31229b("maven:io.opentelemetry:opentelemetry-sdk", value5);
                                                    C7319r2.m31227d().m31228a("OpenTelemetry");
                                                }
                                                String value6 = mainAttributes.getValue("Sentry-Opentelemetry-Javaagent-Version-Name");
                                                if (value6 != null) {
                                                    C7319r2.m31227d().m31229b("maven:io.opentelemetry.javaagent:opentelemetry-javaagent", value6);
                                                    C7319r2.m31227d().m31228a("OpenTelemetry-Agent");
                                                }
                                                if (value.equals("sentry.java.opentelemetry.agentless")) {
                                                    C7319r2.m31227d().m31228a("OpenTelemetry-Agentless");
                                                }
                                                if (value.equals("sentry.java.opentelemetry.agentless-spring")) {
                                                    C7319r2.m31227d().m31228a("OpenTelemetry-Agentless-Spring");
                                                }
                                            }
                                            if (value3 != null && value2 != null && value4 != null && value3.startsWith("sentry.java")) {
                                                C7319r2.m31227d().m31229b(value4, value2);
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            c7385a2.close();
                        } catch (Throwable th3) {
                            try {
                                c7385a2.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (IOException unused2) {
                    } catch (Throwable th5) {
                        c7210a.f48801a = true;
                        throw th5;
                    }
                    c7210a.f48801a = true;
                }
                return C7319r2.m31227d().m31230c(this.f49478b.getFatalLogger());
        }
    }
}
