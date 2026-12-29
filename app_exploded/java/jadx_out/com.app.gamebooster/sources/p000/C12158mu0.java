package p000;

import android.database.Cursor;
import com.google.firebase.messaging.Constants;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* renamed from: mu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12158mu0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ Set f52811i;

    /* renamed from: j */
    public final /* synthetic */ Set f52812j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12158mu0(Set<String> set, Set<String> set2) {
        super(1);
        this.f52811i = set;
        this.f52812j = set2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        Cursor cursor = c0689kk.f7861a;
        if (cursor.getCount() == 0) {
            PS0.m5634a("Attempted to clean 6 month old IAM data, but none exists!", null);
        } else if (cursor.moveToFirst()) {
            do {
                String m4107c = c0689kk.m4107c(Constants.MessagePayloadKeys.MSGID_SERVER);
                String m4107c2 = c0689kk.m4107c("click_ids");
                this.f52811i.add(m4107c);
                C9406Nz0 c9406Nz0 = C9406Nz0.f10562a;
                JSONArray jSONArray = new JSONArray(m4107c2);
                c9406Nz0.getClass();
                this.f52812j.addAll(C9406Nz0.m5083e(jSONArray));
            } while (cursor.moveToNext());
        }
        return Ti2.f14964a;
    }
}
