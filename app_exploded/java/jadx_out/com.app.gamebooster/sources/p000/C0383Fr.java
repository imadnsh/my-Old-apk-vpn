package p000;

import androidx.javascriptengine.IsolateTerminatedException;
import androidx.javascriptengine.MemoryLimitExceededException;
import androidx.javascriptengine.SandboxDeadException;

/* renamed from: Fr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0383Fr {

    /* renamed from: a */
    public final /* synthetic */ int f4552a = 0;

    /* renamed from: b */
    public int f4553b;

    /* renamed from: c */
    public String f4554c;

    public /* synthetic */ C0383Fr() {
    }

    /* renamed from: a */
    public IsolateTerminatedException m2418a() {
        int i = this.f4553b;
        return i != 2 ? i != 3 ? new IsolateTerminatedException(toString()) : new MemoryLimitExceededException(toString()) : new SandboxDeadException(toString());
    }

    public String toString() {
        switch (this.f4552a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                int i = this.f4553b;
                sb.append(i != 1 ? i != 2 ? i != 3 ? AbstractC9327Mm1.m4805l(i, "unknown error code ") : "memory limit exceeded" : "sandbox dead" : "unknown error");
                sb.append(": ");
                sb.append(this.f4554c);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0383Fr(int i, String str) {
        this.f4553b = i;
        this.f4554c = str;
    }

    public C0383Fr(String str, int i) {
        this.f4554c = str;
        this.f4553b = i;
    }
}
