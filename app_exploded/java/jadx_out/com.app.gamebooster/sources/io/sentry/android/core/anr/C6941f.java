package io.sentry.android.core.anr;

import io.sentry.util.AbstractC7401q;
import java.io.DataOutputStream;
import java.nio.charset.Charset;

/* renamed from: io.sentry.android.core.anr.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6941f implements Comparable {

    /* renamed from: a */
    public final StackTraceElement[] f47902a;

    /* renamed from: b */
    public final long f47903b;

    public C6941f(long j, StackTraceElement[] stackTraceElementArr) {
        this.f47903b = j;
        this.f47902a = stackTraceElementArr;
    }

    /* renamed from: a */
    public final void m30803a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeShort(1);
        dataOutputStream.writeLong(this.f47903b);
        StackTraceElement[] stackTraceElementArr = this.f47902a;
        dataOutputStream.writeInt(stackTraceElementArr.length);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            Charset charset = AbstractC7401q.f49434a;
            String str = "";
            if (className == null) {
                className = "";
            }
            dataOutputStream.writeUTF(className);
            String methodName = stackTraceElement.getMethodName();
            if (methodName == null) {
                methodName = "";
            }
            dataOutputStream.writeUTF(methodName);
            String fileName = stackTraceElement.getFileName();
            dataOutputStream.writeBoolean(fileName == null);
            if (fileName != null) {
                str = fileName;
            }
            dataOutputStream.writeUTF(str);
            dataOutputStream.writeInt(stackTraceElement.getLineNumber());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f47903b, ((C6941f) obj).f47903b);
    }
}
