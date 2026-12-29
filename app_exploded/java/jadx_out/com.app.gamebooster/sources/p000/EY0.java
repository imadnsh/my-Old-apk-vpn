package p000;

import androidx.media3.common.Timeline;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EY0 implements InterfaceC14052yY0 {

    /* renamed from: a */
    public final C12253nW0 f3457a;

    /* renamed from: d */
    public int f3460d;

    /* renamed from: e */
    public boolean f3461e;

    /* renamed from: c */
    public final ArrayList f3459c = new ArrayList();

    /* renamed from: b */
    public final Object f3458b = new Object();

    public EY0(InterfaceC13238tY0 interfaceC13238tY0, boolean z) {
        this.f3457a = new C12253nW0(interfaceC13238tY0, z);
    }

    @Override // p000.InterfaceC14052yY0
    public final Timeline getTimeline() {
        return this.f3457a.f53272o;
    }

    @Override // p000.InterfaceC14052yY0
    public final Object getUid() {
        return this.f3458b;
    }
}
