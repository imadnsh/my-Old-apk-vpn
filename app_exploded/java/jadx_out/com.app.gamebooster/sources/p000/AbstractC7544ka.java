package p000;

import android.graphics.Path;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: ka */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7544ka {
    /* renamed from: a */
    public static final C6768ia m32011a() {
        return new C6768ia(new Path());
    }

    /* renamed from: b */
    public static final Path.Direction m32012b(EnumC11646jm1 enumC11646jm1) {
        int ordinal = enumC11646jm1.ordinal();
        if (ordinal == 0) {
            return Path.Direction.CCW;
        }
        if (ordinal == 1) {
            return Path.Direction.CW;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: c */
    public static final void m32013c(String str) {
        throw new IllegalStateException(str);
    }
}
