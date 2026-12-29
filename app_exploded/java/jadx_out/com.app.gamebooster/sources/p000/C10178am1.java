package p000;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Collections;
import java.util.Map;

/* renamed from: am1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10178am1 implements InterfaceC10774eQ0 {

    /* renamed from: a */
    public final long f20313a;

    /* renamed from: b */
    public final C1221SJ f20314b;

    /* renamed from: c */
    public final int f20315c;

    /* renamed from: d */
    public final I02 f20316d;

    /* renamed from: e */
    public final InterfaceC10027Zl1 f20317e;

    /* renamed from: f */
    public volatile Object f20318f;

    public C10178am1(InterfaceC0955OJ interfaceC0955OJ, Uri uri, InterfaceC10027Zl1 interfaceC10027Zl1) {
        Map map = Collections.EMPTY_MAP;
        Assertions.checkStateNotNull(uri, "The uri must be set.");
        C1221SJ c1221sj = new C1221SJ(uri, 0L, 1, null, map, 0L, -1L, null, 1);
        this.f20316d = new I02(interfaceC0955OJ);
        this.f20314b = c1221sj;
        this.f20315c = 4;
        this.f20317e = interfaceC10027Zl1;
        this.f20313a = YP0.f18562b.getAndIncrement();
    }

    @Override // p000.InterfaceC10774eQ0
    /* renamed from: a */
    public final void mo8282a() {
    }

    @Override // p000.InterfaceC10774eQ0
    public final void load() {
        this.f20316d.f6152b = 0L;
        C1021PJ c1021pj = new C1021PJ(this.f20316d, this.f20314b);
        try {
            c1021pj.m5591c();
            this.f20318f = this.f20317e.mo1967a((Uri) Assertions.checkNotNull(this.f20316d.f6151a.getUri()), c1021pj);
        } finally {
            Util.closeQuietly(c1021pj);
        }
    }
}
