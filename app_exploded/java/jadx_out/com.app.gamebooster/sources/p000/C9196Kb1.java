package p000;

import android.database.Cursor;
import com.ironsource.C5126m4;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* renamed from: Kb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9196Kb1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ List f8064i;

    /* renamed from: j */
    public final /* synthetic */ String f8065j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9196Kb1(List<C9436On0> list, String str) {
        super(1);
        this.f8064i = list;
        this.f8065j = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        Cursor cursor = c0689kk.f7861a;
        if (cursor.moveToFirst()) {
            do {
                try {
                    String m4106b = c0689kk.m4106b(C5126m4.i.f35925G0);
                    String m4106b2 = c0689kk.m4106b("message");
                    this.f8064i.add(new C9436On0(cursor.getInt(cursor.getColumnIndex("android_notification_id")), c0689kk.m4107c("notification_id"), c0689kk.m4107c("full_data"), cursor.getLong(cursor.getColumnIndex("created_time")), m4106b, m4106b2));
                } catch (JSONException unused) {
                    PS0.m5635b("Could not parse JSON of sub notification in group: " + this.f8065j, null);
                }
            } while (cursor.moveToNext());
        }
        return Ti2.f14964a;
    }
}
