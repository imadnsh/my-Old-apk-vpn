package p000;

import androidx.work.impl.WorkDatabase;

/* renamed from: Gq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9010Gq0 {

    /* renamed from: a */
    public final WorkDatabase f5298a;

    public C9010Gq0(WorkDatabase workDatabase, int i) {
        switch (i) {
            case 1:
                this.f5298a = workDatabase;
                break;
            default:
                AbstractC10379bz0.m10865q(workDatabase, "workDatabase");
                this.f5298a = workDatabase;
                break;
        }
    }
}
