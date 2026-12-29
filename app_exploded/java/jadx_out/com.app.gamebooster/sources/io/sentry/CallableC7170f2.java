package io.sentry;

import io.sentry.config.AbstractC7152a;
import io.sentry.exception.SentryEnvelopeException;
import io.sentry.protocol.C7280J;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7388d;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.List;
import java.util.concurrent.Callable;
import p000.AbstractC8323vk;

/* renamed from: io.sentry.f2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class CallableC7170f2 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f48694a = 0;

    /* renamed from: b */
    public final /* synthetic */ long f48695b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC7251n0 f48696c;

    /* renamed from: d */
    public final /* synthetic */ Object f48697d;

    /* renamed from: e */
    public final /* synthetic */ Object f48698e;

    public /* synthetic */ CallableC7170f2(C6885a c6885a, long j, InterfaceC7251n0 interfaceC7251n0, ILogger iLogger) {
        this.f48697d = c6885a;
        this.f48695b = j;
        this.f48696c = interfaceC7251n0;
        this.f48698e = iLogger;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f48694a) {
            case 0:
                C6885a c6885a = (C6885a) this.f48697d;
                ILogger iLogger = (ILogger) this.f48698e;
                byte[] bArr = c6885a.f47620a;
                String str = c6885a.f47623d;
                long j = this.f48695b;
                if (bArr == null) {
                    C7280J c7280j = c6885a.f47621b;
                    if (c7280j != null) {
                        bArr = AbstractC7388d.m31289c(this.f48696c, iLogger, c7280j);
                        if (bArr != null) {
                            C7201i2.m31126a(bArr.length, j, str);
                        }
                        throw new SentryEnvelopeException(AbstractC8323vk.m35203n("Couldn't attach the attachment ", str, ".\nPlease check that either bytes, serializable, path or provider is set."));
                    }
                    Callable callable = c6885a.f47622c;
                    if (callable != null && (bArr = (byte[]) callable.call()) != null) {
                        C7201i2.m31126a(bArr.length, j, str);
                    }
                    throw new SentryEnvelopeException(AbstractC8323vk.m35203n("Couldn't attach the attachment ", str, ".\nPlease check that either bytes, serializable, path or provider is set."));
                }
                C7201i2.m31126a(bArr.length, j, str);
                return bArr;
            default:
                File file = (File) this.f48697d;
                C7420x1 c7420x1 = (C7420x1) this.f48698e;
                InterfaceC7251n0 interfaceC7251n0 = this.f48696c;
                if (!file.exists()) {
                    throw new SentryEnvelopeException(AbstractC8323vk.m35203n("Dropping profiling trace data, because the file '", file.getName(), "' doesn't exists"));
                }
                String m31046p = AbstractC7152a.m31046p(AbstractC7386b.m31277r(file.getPath(), this.f48695b));
                if (m31046p.isEmpty()) {
                    throw new SentryEnvelopeException("Profiling trace file is empty");
                }
                c7420x1.f49485B = m31046p;
                try {
                    c7420x1.f49498l = (List) c7420x1.f49488b.call();
                } catch (Throwable unused) {
                }
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, C7201i2.f48782d), 512);
                            try {
                                interfaceC7251n0.mo30580c(c7420x1, bufferedWriter);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                bufferedWriter.close();
                                byteArrayOutputStream.close();
                                return byteArray;
                            } finally {
                            }
                        } catch (Throwable th) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IOException e) {
                        throw new SentryEnvelopeException("Failed to serialize profiling trace data\n" + e.getMessage());
                    }
                } finally {
                    file.delete();
                }
        }
    }

    public /* synthetic */ CallableC7170f2(File file, long j, C7420x1 c7420x1, InterfaceC7251n0 interfaceC7251n0) {
        this.f48697d = file;
        this.f48695b = j;
        this.f48698e = c7420x1;
        this.f48696c = interfaceC7251n0;
    }
}
