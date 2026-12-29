package p000;

import androidx.work.impl.WorkDatabase;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Su2 {

    /* renamed from: a */
    public final InterfaceC13503v62 f14226a;

    /* renamed from: b */
    public final InterfaceC13900xc0 f14227b;

    /* renamed from: c */
    public final InterfaceC12818qv2 f14228c;

    static {
        C13996y80.m35990l("WMFgUpdater");
    }

    public Su2(WorkDatabase workDatabase, C12971rs1 c12971rs1, C10859ev2 c10859ev2) {
        this.f14227b = c12971rs1;
        this.f14226a = c10859ev2;
        this.f14228c = workDatabase.workSpecDao();
    }
}
