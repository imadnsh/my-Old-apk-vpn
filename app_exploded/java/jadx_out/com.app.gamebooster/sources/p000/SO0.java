package p000;

import android.content.Intent;
import android.net.Uri;
import com.app.gamebooster.MainActivity;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SO0 implements InterfaceC9567Qy1 {
    @Override // p000.InterfaceC9567Qy1
    /* renamed from: a */
    public final void mo6125a(MainActivity mainActivity) {
        Intent intent;
        Uri data = (mainActivity == null || (intent = mainActivity.getIntent()) == null) ? null : intent.getData();
        if (data == null) {
            return;
        }
        B40.f803d = data;
        Iterator it = B40.f804e.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(data);
        }
    }

    @Override // p000.InterfaceC9567Qy1
    public final boolean onNewIntent(Intent intent) {
        Uri data = intent != null ? intent.getData() : null;
        if (data == null) {
            return true;
        }
        B40.f803d = data;
        Iterator it = B40.f804e.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(data);
        }
        return true;
    }
}
