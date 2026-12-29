package p000;

import android.database.Cursor;
import com.google.firebase.messaging.Constants;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* renamed from: pu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12650pu0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ C11995lu0 f55174i;

    /* renamed from: j */
    public final /* synthetic */ List f55175j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12650pu0(C11995lu0 c11995lu0, List<C9986Ys0> list) {
        super(1);
        this.f55174i = c11995lu0;
        this.f55175j = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        Cursor cursor = c0689kk.f7861a;
        if (cursor.moveToFirst()) {
            do {
                String m4107c = c0689kk.m4107c(Constants.MessagePayloadKeys.MSGID_SERVER);
                String m4107c2 = c0689kk.m4107c("click_ids");
                int i = cursor.getInt(cursor.getColumnIndex("display_quantity"));
                long j = cursor.getLong(cursor.getColumnIndex("last_display"));
                boolean z = cursor.getInt(cursor.getColumnIndex("displayed_in_session")) == 1;
                C9406Nz0 c9406Nz0 = C9406Nz0.f10562a;
                JSONArray jSONArray = new JSONArray(m4107c2);
                c9406Nz0.getClass();
                LinkedHashSet m5083e = C9406Nz0.m5083e(jSONArray);
                C11995lu0 c11995lu0 = this.f55174i;
                this.f55175j.add(new C9986Ys0(m4107c, m5083e, z, new C12647pt0(i, j, c11995lu0.f51927b), c11995lu0.f51927b));
            } while (cursor.moveToNext());
        }
        return Ti2.f14964a;
    }
}
