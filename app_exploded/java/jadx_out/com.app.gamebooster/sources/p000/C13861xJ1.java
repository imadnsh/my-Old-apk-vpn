package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: xJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13861xJ1 implements zzg {

    /* renamed from: a */
    public final Context f60274a;

    /* renamed from: b */
    public boolean f60275b;

    public /* synthetic */ C13861xJ1(Context context, boolean z) {
        this.f60274a = context;
        this.f60275b = z;
    }

    /* renamed from: a */
    public static boolean m35711a(String str) {
        boolean z = false;
        for (String str2 : AbstractC0677K8.m4017L()) {
            String m4593j = AbstractC0804Lz.m4593j(str2, str);
            if (new File(str2, str).exists()) {
                AbstractC13263th0.m34709b0(m4593j + " binary detected!");
                z = true;
            }
        }
        return z;
    }

    /* renamed from: b */
    public boolean m35712b(ArrayList arrayList) {
        PackageManager packageManager = this.f60274a.getPackageManager();
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                packageManager.getPackageInfo(str, 0);
                AbstractC13263th0.m34724p(str + " ROOT management app detected!");
                z = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return z;
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
    public Object zza() {
        return HsdpDeepLinkServiceFactory.lambda$createInternal$0(this.f60274a, this.f60275b);
    }

    public C13861xJ1(Context context) {
        this.f60275b = true;
        this.f60274a = context;
    }
}
