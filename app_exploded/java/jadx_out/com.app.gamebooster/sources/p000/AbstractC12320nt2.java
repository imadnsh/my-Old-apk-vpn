package p000;

import java.util.List;

/* renamed from: nt2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12320nt2 {
    public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
    public static final int DISPATCH_MODE_STOP = 0;
    Qt2 mDispachedInsets;
    private final int mDispatchMode;

    public AbstractC12320nt2(int i) {
        this.mDispatchMode = i;
    }

    public final int getDispatchMode() {
        return this.mDispatchMode;
    }

    public void onEnd(C13464ut2 c13464ut2) {
    }

    public void onPrepare(C13464ut2 c13464ut2) {
    }

    public abstract Qt2 onProgress(Qt2 qt2, List list);

    public C12157mt2 onStart(C13464ut2 c13464ut2, C12157mt2 c12157mt2) {
        return c12157mt2;
    }
}
