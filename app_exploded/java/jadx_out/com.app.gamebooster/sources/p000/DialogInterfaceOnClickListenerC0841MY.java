package p000;

import android.app.Activity;
import android.content.DialogInterface;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.File;
import java.util.ArrayList;

/* renamed from: MY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class DialogInterfaceOnClickListenerC0841MY implements DialogInterface.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C6646gi f9391a;

    /* renamed from: b */
    public final /* synthetic */ File[] f9392b;

    /* renamed from: c */
    public final /* synthetic */ Activity f9393c;

    public DialogInterfaceOnClickListenerC0841MY(C6646gi c6646gi, File[] fileArr, Activity activity) {
        this.f9391a = c6646gi;
        this.f9392b = fileArr;
        this.f9393c = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ArrayList arrayList = new ArrayList();
        C1505Wh c1505Wh = new C1505Wh(this.f9391a);
        while (c1505Wh.hasNext()) {
            arrayList.add(this.f9392b[((Integer) c1505Wh.next()).intValue()]);
        }
        EDebug._sendLogFiles(this.f9393c, arrayList);
    }
}
