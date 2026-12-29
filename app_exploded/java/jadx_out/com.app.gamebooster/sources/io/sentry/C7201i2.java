package io.sentry;

import com.adjust.sdk.Constants;
import com.ironsource.C3597R5;
import io.sentry.clientreport.C7147b;
import io.sentry.exception.SentryEnvelopeException;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.protocol.C7276F;
import io.sentry.util.AbstractC7386b;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC8323vk;
import p000.CallableC6414d9;
import p000.CallableC7767nr;

/* renamed from: io.sentry.i2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7201i2 {

    /* renamed from: d */
    public static final Charset f48782d = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final C7225j2 f48783a;

    /* renamed from: b */
    public final Callable f48784b;

    /* renamed from: c */
    public byte[] f48785c;

    public C7201i2(C7225j2 c7225j2, byte[] bArr) {
        this.f48783a = c7225j2;
        this.f48785c = bArr;
        this.f48784b = null;
    }

    /* renamed from: a */
    public static void m31126a(long j, long j2, String str) {
        if (j > j2) {
            throw new SentryEnvelopeException(String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", str, Long.valueOf(j), Long.valueOf(j2)));
        }
    }

    /* renamed from: b */
    public static C7201i2 m31127b(InterfaceC7251n0 interfaceC7251n0, C7147b c7147b) {
        AbstractC7386b.m31279t(interfaceC7251n0, "ISerializer is required.");
        C7213c c7213c = new C7213c(new CallableC6414d9(17, interfaceC7251n0, c7147b));
        return new C7201i2(new C7225j2(EnumC7356s2.resolve(c7147b), new CallableC7165e2(c7213c, 11), C3597R5.f29669M, null, null), new CallableC7165e2(c7213c, 12));
    }

    /* renamed from: c */
    public static C7201i2 m31128c(C7383u1 c7383u1, InterfaceC7251n0 interfaceC7251n0) {
        File file = c7383u1.f49402l;
        if (file == null || !file.exists()) {
            throw new SentryEnvelopeException(AbstractC8323vk.m35203n("Dropping perfetto profile chunk, because the trace file '", file != null ? file.getName() : "null", "' doesn't exist"));
        }
        AtomicReference atomicReference = new AtomicReference(null);
        C7213c c7213c = new C7213c(new CallableC7184h2(interfaceC7251n0, c7383u1, atomicReference, file));
        return new C7201i2(new C7225j2(EnumC7356s2.ProfileChunk, -1, new CallableC7165e2(c7213c, 0), c7383u1.f49401k, file.getName(), null, c7383u1.f49396f, null, new CallableC7767nr(atomicReference, 11)), new CallableC7165e2(c7213c, 1));
    }

    /* renamed from: d */
    public static C7201i2 m31129d(C7383u1 c7383u1, InterfaceC7251n0 interfaceC7251n0, InterfaceC7163e0 interfaceC7163e0) {
        File file = c7383u1.f49402l;
        C7213c c7213c = new C7213c(new CallableC7184h2(file, c7383u1, interfaceC7163e0, interfaceC7251n0));
        return new C7201i2(new C7225j2(EnumC7356s2.ProfileChunk, new CallableC7165e2(c7213c, 18), "application-json", file != null ? file.getName() : null, null, c7383u1.f49396f, null), new CallableC7165e2(c7213c, 19));
    }

    /* renamed from: e */
    public static C7201i2 m31130e(InterfaceC7251n0 interfaceC7251n0, C7171f3 c7171f3) {
        AbstractC7386b.m31279t(interfaceC7251n0, "ISerializer is required.");
        AbstractC7386b.m31279t(c7171f3, "Session is required.");
        C7213c c7213c = new C7213c(new CallableC6414d9(14, interfaceC7251n0, c7171f3));
        return new C7201i2(new C7225j2(EnumC7356s2.Session, new CallableC7165e2(c7213c, 6), C3597R5.f29669M, null, null), new CallableC7165e2(c7213c, 14));
    }

    /* renamed from: i */
    public static byte[] m31131i(LinkedHashMap linkedHashMap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) (linkedHashMap.size() | 128));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                byte[] bytes = ((String) entry.getKey()).getBytes(f48782d);
                int length = bytes.length;
                byteArrayOutputStream.write(-39);
                byteArrayOutputStream.write((byte) length);
                byteArrayOutputStream.write(bytes);
                byte[] bArr = (byte[]) entry.getValue();
                int length2 = bArr.length;
                byteArrayOutputStream.write(-58);
                byteArrayOutputStream.write(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(length2).array());
                byteArrayOutputStream.write(bArr);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: f */
    public final C7147b m31132f(InterfaceC7251n0 interfaceC7251n0) {
        C7225j2 c7225j2 = this.f48783a;
        if (c7225j2 == null || c7225j2.f48833e != EnumC7356s2.ClientReport) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m31133g()), f48782d));
        try {
            C7147b c7147b = (C7147b) interfaceC7251n0.mo30581d(bufferedReader, C7147b.class);
            bufferedReader.close();
            return c7147b;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: g */
    public final byte[] m31133g() {
        Callable callable;
        if (this.f48785c == null && (callable = this.f48784b) != null) {
            this.f48785c = (byte[]) callable.call();
        }
        return this.f48785c;
    }

    /* renamed from: h */
    public final C7276F m31134h(InterfaceC7251n0 interfaceC7251n0) {
        C7225j2 c7225j2 = this.f48783a;
        if (c7225j2 == null || c7225j2.f48833e != EnumC7356s2.Transaction) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m31133g()), f48782d));
        try {
            C7276F c7276f = (C7276F) interfaceC7251n0.mo30581d(bufferedReader, C7276F.class);
            bufferedReader.close();
            return c7276f;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public C7201i2(C7225j2 c7225j2, Callable callable) {
        this.f48783a = c7225j2;
        this.f48784b = callable;
        this.f48785c = null;
    }
}
