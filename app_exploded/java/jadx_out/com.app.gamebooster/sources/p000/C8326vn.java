package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;
import kotlin.Pair;

/* renamed from: vn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8326vn extends BroadcastReceiver {

    /* renamed from: a */
    public final C11637jj1 f59337a;

    /* renamed from: b */
    public boolean f59338b;

    public C8326vn(C11637jj1 c11637jj1) {
        this.f59337a = c11637jj1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object value;
        C9911Xh1 c9911Xh1;
        Pair pair;
        int i;
        if (intent != null) {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = (intExtra * 100) / intent.getIntExtra("scale", -1);
            if (intent.getIntExtra("status", -1) != 2) {
            }
            float intExtra3 = intent.getIntExtra("temperature", -1) / 10.0f;
            C11637jj1 c11637jj1 = this.f59337a;
            c11637jj1.getClass();
            WeakReference weakReference = c11637jj1.f50283a;
            Context context2 = weakReference != null ? (Context) weakReference.get() : null;
            if (context2 == null) {
                return;
            }
            C11037g02 c11037g02 = c11637jj1.f50284b;
            do {
                value = c11037g02.getValue();
                c9911Xh1 = (C9911Xh1) value;
                pair = intExtra <= 10 ? new Pair(2131100777, 2131231112) : intExtra <= 80 ? new Pair(2131100843, 2131231130) : new Pair(2131099882, 2131231116);
                i = (int) intExtra3;
            } while (!c11037g02.m29680i(value, C9911Xh1.m8234a(c9911Xh1, null, new C13596vj1(null, null, null, context2.getString(2131952246), AbstractC8323vk.m35198i(i, "°C"), null, Integer.valueOf(i > 32 ? i <= 40 ? 2131100843 : 2131100777 : 2131099882), 39), new C13596vj1(Integer.valueOf(((Number) pair.f51158b).intValue()), null, null, context2.getString(2131951703), AbstractC8323vk.m35198i(intExtra, "%"), null, Integer.valueOf(((Number) pair.f51157a).intValue()), 38), null, null, null, null, false, null, null, c11637jj1.m31742d(), 0, 0, null, null, null, 0, 260089)));
        }
    }
}
