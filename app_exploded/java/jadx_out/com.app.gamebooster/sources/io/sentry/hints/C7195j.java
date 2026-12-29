package io.sentry.hints;

import io.sentry.C7201i2;
import io.sentry.EnumC7261p;
import io.sentry.android.core.anr.C6941f;
import io.sentry.cache.tape.InterfaceC7141e;
import io.sentry.clientreport.EnumC7149d;
import io.sentry.clientreport.InterfaceC7151f;
import io.sentry.internal.debugmeta.C7213c;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.OutputStream;

/* renamed from: io.sentry.hints.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7195j implements InterfaceC7141e, InterfaceC7151f {
    @Override // io.sentry.clientreport.InterfaceC7151f
    /* renamed from: a */
    public void mo31010a(EnumC7149d enumC7149d, EnumC7261p enumC7261p) {
    }

    @Override // io.sentry.cache.tape.InterfaceC7141e
    /* renamed from: d */
    public Object mo30633d(byte[] bArr) {
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        try {
            if (dataInputStream.readShort() == 1) {
                long readLong = dataInputStream.readLong();
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 1000) {
                    StackTraceElement[] stackTraceElementArr = new StackTraceElement[readInt];
                    for (int i = 0; i < readInt; i++) {
                        String readUTF = dataInputStream.readUTF();
                        String readUTF2 = dataInputStream.readUTF();
                        boolean readBoolean = dataInputStream.readBoolean();
                        String readUTF3 = dataInputStream.readUTF();
                        if (readBoolean) {
                            readUTF3 = null;
                        }
                        stackTraceElementArr[i] = new StackTraceElement(readUTF, readUTF2, readUTF3, dataInputStream.readInt());
                    }
                    return new C6941f(readLong, stackTraceElementArr);
                }
            }
        } catch (EOFException unused) {
        }
        return null;
    }

    @Override // io.sentry.cache.tape.InterfaceC7141e
    /* renamed from: f */
    public void mo30635f(Comparable comparable, OutputStream outputStream) {
        C6941f c6941f = (C6941f) comparable;
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        try {
            c6941f.m30803a(dataOutputStream);
            dataOutputStream.flush();
            outputStream.flush();
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.clientreport.InterfaceC7151f
    /* renamed from: g */
    public void mo31011g(EnumC7149d enumC7149d, EnumC7261p enumC7261p, long j) {
    }

    @Override // io.sentry.clientreport.InterfaceC7151f
    /* renamed from: j */
    public void mo31012j(EnumC7149d enumC7149d, C7201i2 c7201i2) {
    }

    @Override // io.sentry.clientreport.InterfaceC7151f
    /* renamed from: m */
    public C7213c mo31013m(C7213c c7213c) {
        return c7213c;
    }

    @Override // io.sentry.clientreport.InterfaceC7151f
    /* renamed from: r */
    public void mo31014r(EnumC7149d enumC7149d, C7213c c7213c) {
    }
}
