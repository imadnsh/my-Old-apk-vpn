package io.sentry;

import io.sentry.config.AbstractC7152a;
import io.sentry.exception.SentryEnvelopeException;
import io.sentry.protocol.profiling.C7298a;
import io.sentry.util.AbstractC7386b;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC8323vk;

/* renamed from: io.sentry.h2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class CallableC7184h2 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f48754a = 1;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC7251n0 f48755b;

    /* renamed from: c */
    public final /* synthetic */ C7383u1 f48756c;

    /* renamed from: d */
    public final /* synthetic */ File f48757d;

    /* renamed from: e */
    public final /* synthetic */ Object f48758e;

    public /* synthetic */ CallableC7184h2(InterfaceC7251n0 interfaceC7251n0, C7383u1 c7383u1, AtomicReference atomicReference, File file) {
        this.f48755b = interfaceC7251n0;
        this.f48756c = c7383u1;
        this.f48758e = atomicReference;
        this.f48757d = file;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        File file;
        switch (this.f48754a) {
            case 0:
                InterfaceC7163e0 interfaceC7163e0 = (InterfaceC7163e0) this.f48758e;
                InterfaceC7251n0 interfaceC7251n0 = this.f48755b;
                file = this.f48757d;
                C7383u1 c7383u1 = this.f48756c;
                if (file != null) {
                    if (!file.exists()) {
                        throw new SentryEnvelopeException(AbstractC8323vk.m35203n("Dropping profile chunk, because the file '", file.getName(), "' doesn't exists"));
                    }
                    if (!"java".equals(c7383u1.f49396f)) {
                        String m31046p = AbstractC7152a.m31046p(AbstractC7386b.m31277r(file.getPath(), 52428800L));
                        if (m31046p.isEmpty()) {
                            throw new SentryEnvelopeException("Profiling trace file is empty");
                        }
                        c7383u1.f49403m = m31046p;
                    } else {
                        if (C6882Z0.f47617a.equals(interfaceC7163e0)) {
                            throw new SentryEnvelopeException("No ProfileConverter available, dropping chunk.");
                        }
                        try {
                            file.getAbsolutePath();
                            ((C6882Z0) interfaceC7163e0).getClass();
                            c7383u1.f49404n = new C7298a();
                        } catch (Exception e) {
                            throw new SentryEnvelopeException("Profile conversion failed", e);
                        }
                    }
                }
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, C7201i2.f48782d), 512);
                            try {
                                interfaceC7251n0.mo30580c(c7383u1, bufferedWriter);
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
                    } catch (IOException e2) {
                        throw new SentryEnvelopeException("Failed to serialize profile chunk\n" + e2.getMessage());
                    }
                } finally {
                    if (file != null) {
                    }
                }
            default:
                InterfaceC7251n0 interfaceC7251n02 = this.f48755b;
                C7383u1 c7383u12 = this.f48756c;
                AtomicReference atomicReference = (AtomicReference) this.f48758e;
                file = this.f48757d;
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream2, C7201i2.f48782d));
                        try {
                            interfaceC7251n02.mo30580c(c7383u12, bufferedWriter2);
                            bufferedWriter2.flush();
                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                            atomicReference.set(Integer.valueOf(byteArray2.length));
                            bufferedWriter2.close();
                            byteArrayOutputStream2.close();
                            try {
                                try {
                                    byte[] m31277r = AbstractC7386b.m31277r(file.getPath(), 52428800L);
                                    file.delete();
                                    byte[] bArr = new byte[byteArray2.length + m31277r.length];
                                    System.arraycopy(byteArray2, 0, bArr, 0, byteArray2.length);
                                    System.arraycopy(m31277r, 0, bArr, byteArray2.length, m31277r.length);
                                    return bArr;
                                } catch (IOException e3) {
                                    throw new SentryEnvelopeException("Failed to read perfetto trace file\n" + e3.getMessage());
                                }
                            } finally {
                                file.delete();
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (IOException e4) {
                    throw new SentryEnvelopeException(AbstractC8323vk.m35202m("Failed to serialize perfetto profile chunk\n", e4.getMessage()));
                }
        }
    }

    public /* synthetic */ CallableC7184h2(File file, C7383u1 c7383u1, InterfaceC7163e0 interfaceC7163e0, InterfaceC7251n0 interfaceC7251n0) {
        this.f48757d = file;
        this.f48756c = c7383u1;
        this.f48758e = interfaceC7163e0;
        this.f48755b = interfaceC7251n0;
    }
}
