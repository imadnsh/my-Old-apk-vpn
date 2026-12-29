package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.StrictMode;
import com.facebook.soloader.AbstractC2950e;
import com.facebook.soloader.C2948c;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Kl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0723Kl extends Hj2 implements InterfaceC10751eE1 {

    /* renamed from: e */
    public final ArrayList f8180e;

    /* renamed from: f */
    public boolean f8181f;

    public C0723Kl(Context context, String str, boolean z) {
        super(context, str, z);
        ArrayList arrayList = new ArrayList();
        this.f8180e = arrayList;
        this.f8181f = false;
        arrayList.add(new C12028m50(context, new File(context.getApplicationInfo().sourceDir), str));
        if (context.getApplicationInfo().splitSourceDirs == null) {
            return;
        }
        try {
            for (String str2 : context.getApplicationInfo().splitSourceDirs) {
                C12028m50 c12028m50 = new C12028m50(context, new File(str2), str);
                C2948c c2948c = new C2948c(c12028m50, c12028m50);
                try {
                    boolean z2 = c2948c.m16287h().length != 0;
                    c2948c.close();
                    if (z2) {
                        AbstractC6925S.m30769z("BackupSoSource", "adding backup source from split: " + c12028m50.toString());
                        this.f8180e.add(c12028m50);
                    }
                } catch (Throwable th) {
                    try {
                        c2948c.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException e) {
            AbstractC6925S.m30742A("BackupSoSource", "failed to read split apks", e);
        }
    }

    @Override // p000.InterfaceC10751eE1
    /* renamed from: a */
    public final AbstractC13237tX1 mo4173a(Context context) {
        C0723Kl c0723Kl = new C0723Kl(context, this.f22535a.getName(), true);
        try {
            c0723Kl.mo3307d(0);
            return c0723Kl;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p000.C2019cU, p000.AbstractC13237tX1
    /* renamed from: b */
    public final String mo4174b() {
        return "BackupSoSource";
    }

    @Override // p000.C2019cU, p000.AbstractC13237tX1
    /* renamed from: c */
    public final int mo4175c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        if (this.f8181f) {
            return super.mo4175c(str, i, threadPolicy);
        }
        return 0;
    }

    @Override // p000.Hj2, p000.AbstractC13237tX1
    /* renamed from: d */
    public final void mo3307d(int i) {
        if ((i & 8) != 0) {
            return;
        }
        super.mo3307d(i);
        this.f8181f = true;
    }

    @Override // p000.Hj2
    /* renamed from: e */
    public final byte[] mo3308e() {
        ArrayList arrayList = this.f8180e;
        Context context = this.f5952d;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeByte((byte) 3);
            PackageManager packageManager = context.getPackageManager();
            int i = 0;
            if (packageManager != null) {
                try {
                    i = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                }
            }
            obtain.writeInt(i);
            obtain.writeInt(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                obtain.writeByteArray(((C12028m50) it.next()).mo3308e());
            }
            String str = context.getApplicationInfo().sourceDir;
            if (str == null) {
                obtain.writeByte((byte) 1);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                return marshall;
            }
            File canonicalFile = new File(str).getCanonicalFile();
            if (!canonicalFile.exists()) {
                obtain.writeByte((byte) 1);
                byte[] marshall2 = obtain.marshall();
                obtain.recycle();
                return marshall2;
            }
            obtain.writeByte((byte) 2);
            obtain.writeString(canonicalFile.getPath());
            obtain.writeLong(canonicalFile.lastModified());
            byte[] marshall3 = obtain.marshall();
            obtain.recycle();
            return marshall3;
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // p000.Hj2
    /* renamed from: f */
    public final Gj2[] mo3309f() {
        C12028m50 c12028m50 = (C12028m50) this.f8180e.get(0);
        c12028m50.getClass();
        C2948c c2948c = new C2948c(c12028m50, c12028m50);
        try {
            C11865l50[] c11865l50Arr = c2948c.f26881a;
            if (c11865l50Arr == null) {
                c11865l50Arr = c2948c.m16287h();
                c2948c.f26881a = c11865l50Arr;
            }
            c2948c.close();
            return c11865l50Arr;
        } catch (Throwable th) {
            try {
                c2948c.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.Hj2
    /* renamed from: g */
    public final AbstractC2950e mo3310g() {
        return new C0652Jl(this);
    }

    /* renamed from: j */
    public final boolean m4176j(String str) {
        for (Gj2 gj2 : new C0652Jl(this).mo3885e()) {
            if (gj2.f5202a.equals(str)) {
                AbstractC6925S.m30751h("SoLoader", "Found " + str + " in BackupSoSource");
                AbstractC6925S.m30751h("SoLoader", "Preparing BackupSoSource");
                mo3307d(0);
                return true;
            }
        }
        return false;
    }

    @Override // p000.C2019cU, p000.AbstractC13237tX1
    public final String toString() {
        String name;
        File file = this.f22535a;
        try {
            name = String.valueOf(file.getCanonicalPath());
        } catch (IOException unused) {
            name = file.getName();
        }
        StringBuilder m4597n = AbstractC0804Lz.m4597n("BackupSoSource[root = ", name, " flags = ");
        m4597n.append(this.f22536b);
        m4597n.append(" apks = ");
        m4597n.append(this.f8180e.toString());
        m4597n.append(C5126m4.j.f36039e);
        return m4597n.toString();
    }
}
