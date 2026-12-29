package p000;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: IK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0550IK implements InterfaceC8493yJ {

    /* renamed from: a */
    public final /* synthetic */ int f6306a;

    /* renamed from: b */
    public final Comparable f6307b;

    /* renamed from: c */
    public final Object f6308c;

    /* renamed from: d */
    public Object f6309d;

    public /* synthetic */ C0550IK(Comparable comparable, Object obj, int i) {
        this.f6306a = i;
        this.f6307b = comparable;
        this.f6308c = obj;
    }

    /* renamed from: c */
    public static C0550IK m3454c(Context context, Uri uri, InterfaceC8762Ca2 interfaceC8762Ca2) {
        return new C0550IK(uri, new C1320Ts(ComponentCallbacks2C2920a.m16008a(context).f26587c.m35184a().m29411e(), interfaceC8762Ca2, ComponentCallbacks2C2920a.m16008a(context).f26588d, context.getContentResolver()), 2);
    }

    /* renamed from: f */
    private final void m3455f() {
    }

    /* renamed from: g */
    private final void m3456g() {
    }

    /* renamed from: h */
    private final void m3457h() {
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: a */
    public final Class mo2370a() {
        switch (this.f6306a) {
            case 0:
                ((C8364wN) this.f6308c).getClass();
                return InputStream.class;
            case 1:
                return ((InterfaceC10240b70) this.f6308c).mo10554a();
            default:
                return InputStream.class;
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: b */
    public final void mo2371b() {
        switch (this.f6306a) {
            case 0:
                try {
                    ((ByteArrayInputStream) this.f6309d).close();
                    break;
                } catch (IOException unused) {
                    return;
                }
            case 1:
                Object obj = this.f6309d;
                if (obj != null) {
                    try {
                        ((InterfaceC10240b70) this.f6308c).mo10555b(obj);
                        break;
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
            default:
                InputStream inputStream = (InputStream) this.f6309d;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        break;
                    } catch (IOException unused3) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // p000.InterfaceC8493yJ
    public final void cancel() {
        int i = this.f6306a;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: d */
    public final void mo2372d(EnumC10359bs1 enumC10359bs1, InterfaceC8429xJ interfaceC8429xJ) {
        switch (this.f6306a) {
            case 0:
                try {
                    ByteArrayInputStream m35378z = C8364wN.m35378z((String) this.f6307b);
                    this.f6309d = m35378z;
                    interfaceC8429xJ.mo4095f(m35378z);
                    break;
                } catch (IllegalArgumentException e) {
                    interfaceC8429xJ.mo4094c(e);
                }
            case 1:
                try {
                    Object mo10556p = ((InterfaceC10240b70) this.f6308c).mo10556p((File) this.f6307b);
                    this.f6309d = mo10556p;
                    interfaceC8429xJ.mo4095f(mo10556p);
                    break;
                } catch (FileNotFoundException e2) {
                    if (Log.isLoggable("FileLoader", 3)) {
                        Log.d("FileLoader", "Failed to open file", e2);
                    }
                    interfaceC8429xJ.mo4094c(e2);
                    return;
                }
            default:
                try {
                    InputStream m3458i = m3458i();
                    this.f6309d = m3458i;
                    interfaceC8429xJ.mo4095f(m3458i);
                    break;
                } catch (FileNotFoundException e3) {
                    if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                        Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e3);
                    }
                    interfaceC8429xJ.mo4094c(e3);
                    return;
                }
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: e */
    public final int mo2373e() {
        switch (this.f6306a) {
        }
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0056, code lost:
    
        if (r7 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        if (r7 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        r7.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x002c: MOVE (r6 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:80:0x002c */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0047 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #8 {all -> 0x002b, blocks: (B:59:0x001c, B:61:0x0022, B:65:0x0041, B:67:0x0047), top: B:2:0x0012 }] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.NullPointerException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.io.InputStream m3458i() {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0550IK.m3458i():java.io.InputStream");
    }
}
