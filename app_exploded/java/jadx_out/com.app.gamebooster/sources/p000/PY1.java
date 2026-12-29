package p000;

import java.sql.Timestamp;
import java.util.Date;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class PY1 implements InterfaceC12770qf2 {
    @Override // p000.InterfaceC12770qf2
    public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
        if (rg2.getRawType() == Timestamp.class) {
            return new QY1(c9696Ti0.m7077g(Date.class));
        }
        return null;
    }
}
