package p000;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class HY0 implements InterfaceC8493yJ {

    /* renamed from: d */
    public static final String[] f5843d = {"_data"};

    /* renamed from: a */
    public final /* synthetic */ int f5844a;

    /* renamed from: b */
    public final Object f5845b;

    /* renamed from: c */
    public final Object f5846c;

    public /* synthetic */ HY0(int i, Object obj, Object obj2) {
        this.f5844a = i;
        this.f5845b = obj;
        this.f5846c = obj2;
    }

    /* renamed from: c */
    private final void m3224c() {
    }

    /* renamed from: f */
    private final void m3225f() {
    }

    /* renamed from: g */
    private final void m3226g() {
    }

    /* renamed from: h */
    private final void m3227h() {
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: a */
    public final Class mo2370a() {
        switch (this.f5844a) {
            case 0:
                return File.class;
            default:
                return ((InterfaceC1382Ur) this.f5846c).mo7430a();
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: b */
    public final void mo2371b() {
        int i = this.f5844a;
    }

    @Override // p000.InterfaceC8493yJ
    public final void cancel() {
        int i = this.f5844a;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: d */
    public final void mo2372d(EnumC10359bs1 enumC10359bs1, InterfaceC8429xJ interfaceC8429xJ) {
        switch (this.f5844a) {
            case 0:
                Cursor query = ((Context) this.f5845b).getContentResolver().query((Uri) this.f5846c, f5843d, null, null, null);
                if (query != null) {
                    try {
                        r0 = query.moveToFirst() ? query.getString(query.getColumnIndexOrThrow("_data")) : null;
                        query.close();
                    } catch (Throwable th) {
                        query.close();
                        throw th;
                    }
                }
                if (!TextUtils.isEmpty(r0)) {
                    interfaceC8429xJ.mo4095f(new File(r0));
                    return;
                }
                interfaceC8429xJ.mo4094c(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.f5846c)));
                return;
            default:
                interfaceC8429xJ.mo4095f(((InterfaceC1382Ur) this.f5846c).mo7431k((byte[]) this.f5845b));
                return;
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: e */
    public final int mo2373e() {
        switch (this.f5844a) {
        }
        return 1;
    }
}
