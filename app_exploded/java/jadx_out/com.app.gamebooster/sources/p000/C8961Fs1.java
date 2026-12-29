package p000;

import io.sentry.config.AbstractC7152a;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Objects;

/* renamed from: Fs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8961Fs1 {

    /* renamed from: a */
    public final int f4591a;

    /* renamed from: b */
    public final int f4592b;

    /* renamed from: c */
    public final long f4593c;

    /* renamed from: d */
    public final long f4594d;

    public C8961Fs1(int i, int i2, long j, long j2) {
        this.f4591a = i;
        this.f4592b = i2;
        this.f4593c = j;
        this.f4594d = j2;
    }

    /* renamed from: a */
    public static C8961Fs1 m2433a(File file) {
        DataInputStream dataInputStream = new DataInputStream(AbstractC9327Mm1.m4802i(file, file));
        try {
            C8961Fs1 c8961Fs1 = new C8961Fs1(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return c8961Fs1;
        } finally {
        }
    }

    /* renamed from: b */
    public final void m2434b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(AbstractC7152a.m31041k(new FileOutputStream(file), file));
        try {
            dataOutputStream.writeInt(this.f4591a);
            dataOutputStream.writeInt(this.f4592b);
            dataOutputStream.writeLong(this.f4593c);
            dataOutputStream.writeLong(this.f4594d);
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C8961Fs1)) {
            C8961Fs1 c8961Fs1 = (C8961Fs1) obj;
            if (this.f4592b == c8961Fs1.f4592b && this.f4593c == c8961Fs1.f4593c && this.f4591a == c8961Fs1.f4591a && this.f4594d == c8961Fs1.f4594d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f4592b), Long.valueOf(this.f4593c), Integer.valueOf(this.f4591a), Long.valueOf(this.f4594d));
    }
}
