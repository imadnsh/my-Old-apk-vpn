package p000;

import android.content.UriMatcher;
import java.io.InputStream;

/* renamed from: d12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10551d12 extends GQ0 {

    /* renamed from: e */
    public static final UriMatcher f42985e;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f42985e = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: a */
    public final Class mo2370a() {
        return InputStream.class;
    }

    @Override // p000.GQ0
    /* renamed from: c */
    public final void mo2597c(Object obj) {
        ((InputStream) obj).close();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    @Override // p000.GQ0
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo2598f(android.content.ContentResolver r4, android.net.Uri r5) {
        /*
            r3 = this;
            android.content.UriMatcher r0 = p000.C10551d12.f42985e
            int r0 = r0.match(r5)
            r1 = 1
            if (r0 == r1) goto L5a
            r2 = 3
            if (r0 == r2) goto L55
            r2 = 5
            if (r0 == r2) goto L5a
            boolean r0 = r3.f4969a
            if (r0 == 0) goto L50
            boolean r0 = p000.AbstractC10216az0.m10527w(r5)
            if (r0 == 0) goto L50
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L50
            int r0 = p000.AbstractC1204S2.m6577a()
            r1 = 17
            if (r0 < r1) goto L50
            android.content.res.AssetFileDescriptor r4 = p000.JY0.m3823c(r4, r5)
            if (r4 == 0) goto L44
            java.io.FileInputStream r4 = r4.createInputStream()     // Catch: java.io.IOException -> L32
            goto L64
        L32:
            r5 = move-exception
            r4.close()     // Catch: java.lang.Exception -> L36
        L36:
            java.io.FileNotFoundException r4 = new java.io.FileNotFoundException
            java.lang.String r0 = "Unable to create stream"
            r4.<init>(r0)
            java.lang.Throwable r4 = r4.initCause(r5)
            java.io.FileNotFoundException r4 = (java.io.FileNotFoundException) r4
            throw r4
        L44:
            java.io.FileNotFoundException r4 = new java.io.FileNotFoundException
            java.lang.String r0 = "FileDescriptor is null for: "
            java.lang.String r5 = p000.AbstractC9327Mm1.m4807n(r5, r0)
            r4.<init>(r5)
            throw r4
        L50:
            java.io.InputStream r4 = r4.openInputStream(r5)
            goto L64
        L55:
            java.io.InputStream r4 = android.provider.ContactsContract.Contacts.openContactPhotoInputStream(r4, r5, r1)
            goto L64
        L5a:
            android.net.Uri r0 = android.provider.ContactsContract.Contacts.lookupContact(r4, r5)
            if (r0 == 0) goto L73
            java.io.InputStream r4 = android.provider.ContactsContract.Contacts.openContactPhotoInputStream(r4, r0, r1)
        L64:
            if (r4 == 0) goto L67
            return r4
        L67:
            java.io.FileNotFoundException r4 = new java.io.FileNotFoundException
            java.lang.String r0 = "InputStream is null for "
            java.lang.String r5 = p000.AbstractC9327Mm1.m4807n(r5, r0)
            r4.<init>(r5)
            throw r4
        L73:
            java.io.FileNotFoundException r4 = new java.io.FileNotFoundException
            java.lang.String r5 = "Contact cannot be found"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10551d12.mo2598f(android.content.ContentResolver, android.net.Uri):java.lang.Object");
    }
}
