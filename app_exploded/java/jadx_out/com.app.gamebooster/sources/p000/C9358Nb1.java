package p000;

import android.database.Cursor;
import com.ironsource.C5126m4;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: Nb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9358Nb1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ List f10278i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9358Nb1(List<C9436On0> list) {
        super(1);
        this.f10278i = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        while (c0689kk.f7861a.moveToNext()) {
            String m4106b = c0689kk.m4106b(C5126m4.i.f35925G0);
            String m4106b2 = c0689kk.m4106b("message");
            String m4107c = c0689kk.m4107c("notification_id");
            int m4105a = c0689kk.m4105a("android_notification_id");
            String m4107c2 = c0689kk.m4107c("full_data");
            Cursor cursor = c0689kk.f7861a;
            this.f10278i.add(new C9436On0(m4105a, m4107c, m4107c2, cursor.getLong(cursor.getColumnIndex("created_time")), m4106b, m4106b2));
        }
        return Ti2.f14964a;
    }
}
