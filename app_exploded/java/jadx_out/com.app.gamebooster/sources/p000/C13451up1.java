package p000;

import android.media.metrics.LogSessionId;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Objects;

/* renamed from: up1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13451up1 {

    /* renamed from: a */
    public final String f58667a;

    /* renamed from: b */
    public final C13288tp1 f58668b;

    /* renamed from: c */
    public final Object f58669c;

    static {
        if (Util.SDK_INT < 31) {
            new C13451up1("");
        } else {
            new C13451up1(C13288tp1.f58012b, "");
        }
    }

    public C13451up1(String str) {
        Assertions.checkState(Util.SDK_INT < 31);
        this.f58667a = str;
        this.f58668b = null;
        this.f58669c = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13451up1)) {
            return false;
        }
        C13451up1 c13451up1 = (C13451up1) obj;
        return Objects.equals(this.f58667a, c13451up1.f58667a) && Objects.equals(this.f58668b, c13451up1.f58668b) && Objects.equals(this.f58669c, c13451up1.f58669c);
    }

    public final int hashCode() {
        return Objects.hash(this.f58667a, this.f58668b, this.f58669c);
    }

    public C13451up1(LogSessionId logSessionId, String str) {
        this(new C13288tp1(logSessionId), str);
    }

    public C13451up1(C13288tp1 c13288tp1, String str) {
        this.f58668b = c13288tp1;
        this.f58667a = str;
        this.f58669c = new Object();
    }
}
