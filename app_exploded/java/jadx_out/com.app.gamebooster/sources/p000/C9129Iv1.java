package p000;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* renamed from: Iv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9129Iv1 implements InterfaceC8493yJ {

    /* renamed from: k */
    public static final String[] f6705k = {"_data"};

    /* renamed from: a */
    public final Context f6706a;

    /* renamed from: b */
    public final V01 f6707b;

    /* renamed from: c */
    public final V01 f6708c;

    /* renamed from: d */
    public final Uri f6709d;

    /* renamed from: e */
    public final int f6710e;

    /* renamed from: f */
    public final int f6711f;

    /* renamed from: g */
    public final C8721Bg1 f6712g;

    /* renamed from: h */
    public final Class f6713h;

    /* renamed from: i */
    public volatile boolean f6714i;

    /* renamed from: j */
    public volatile InterfaceC8493yJ f6715j;

    public C9129Iv1(Context context, V01 v01, V01 v012, Uri uri, int i, int i2, C8721Bg1 c8721Bg1, Class cls) {
        this.f6706a = context.getApplicationContext();
        this.f6707b = v01;
        this.f6708c = v012;
        this.f6709d = uri;
        this.f6710e = i;
        this.f6711f = i2;
        this.f6712g = c8721Bg1;
        this.f6713h = cls;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: a */
    public final Class mo2370a() {
        return this.f6713h;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: b */
    public final void mo2371b() {
        InterfaceC8493yJ interfaceC8493yJ = this.f6715j;
        if (interfaceC8493yJ != null) {
            interfaceC8493yJ.mo2371b();
        }
    }

    /* renamed from: c */
    public final InterfaceC8493yJ m3699c() {
        boolean isExternalStorageLegacy;
        U01 mo297b;
        isExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        Context context = this.f6706a;
        C8721Bg1 c8721Bg1 = this.f6712g;
        int i = this.f6711f;
        int i2 = this.f6710e;
        if (isExternalStorageLegacy) {
            Uri uri = this.f6709d;
            try {
                Cursor query = context.getContentResolver().query(uri, f6705k, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            String string = query.getString(query.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            query.close();
                            mo297b = this.f6707b.mo297b(file, i2, i, c8721Bg1);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            Uri uri2 = this.f6709d;
            boolean m10527w = AbstractC10216az0.m10527w(uri2);
            V01 v01 = this.f6708c;
            if (m10527w && uri2.getPathSegments().contains("picker")) {
                mo297b = v01.mo297b(uri2, i2, i, c8721Bg1);
            } else {
                if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                    uri2 = MediaStore.setRequireOriginal(uri2);
                }
                mo297b = v01.mo297b(uri2, i2, i, c8721Bg1);
            }
        }
        if (mo297b != null) {
            return mo297b.f15134c;
        }
        return null;
    }

    @Override // p000.InterfaceC8493yJ
    public final void cancel() {
        this.f6714i = true;
        InterfaceC8493yJ interfaceC8493yJ = this.f6715j;
        if (interfaceC8493yJ != null) {
            interfaceC8493yJ.cancel();
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: d */
    public final void mo2372d(EnumC10359bs1 enumC10359bs1, InterfaceC8429xJ interfaceC8429xJ) {
        try {
            InterfaceC8493yJ m3699c = m3699c();
            if (m3699c == null) {
                interfaceC8429xJ.mo4094c(new IllegalArgumentException("Failed to build fetcher for: " + this.f6709d));
            } else {
                this.f6715j = m3699c;
                if (this.f6714i) {
                    cancel();
                } else {
                    m3699c.mo2372d(enumC10359bs1, interfaceC8429xJ);
                }
            }
        } catch (FileNotFoundException e) {
            interfaceC8429xJ.mo4094c(e);
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: e */
    public final int mo2373e() {
        return 1;
    }
}
