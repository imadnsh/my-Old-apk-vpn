package com.ironsource.environment;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.ironsource.C3632T4;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class CrashProvider extends ContentProvider {

    /* renamed from: a */
    Context f35000a;

    /* renamed from: b */
    C3632T4 f35001b;

    /* renamed from: c */
    String f35002c;

    /* renamed from: e */
    Uri f35004e;

    /* renamed from: h */
    String f35007h;

    /* renamed from: i */
    String f35008i;

    /* renamed from: d */
    UriMatcher f35003d = new UriMatcher(-1);

    /* renamed from: f */
    final int f35005f = 1;

    /* renamed from: g */
    final int f35006g = 2;

    /* renamed from: j */
    final String f35009j = "REPORTS";

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int match = this.f35003d.match(uri);
        if (match == 1) {
            return this.f35007h;
        }
        if (match == 2) {
            return this.f35008i;
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4807n(uri, "Invalid URI: "));
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f35000a = getContext();
        this.f35001b = new C3632T4(this.f35000a);
        this.f35002c = this.f35000a.getPackageName();
        this.f35004e = Uri.parse("content://" + this.f35002c + "/REPORTS");
        this.f35007h = "vnd.android.cursor.dir/CrashReporter.Reports";
        this.f35008i = "vnd.android.cursor.item/CrashReporter/Reports";
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int match = this.f35003d.match(uri);
        if (match == 1) {
            return C3632T4.m19660c();
        }
        if (match == 2) {
            return C3632T4.m19655a(Integer.parseInt(uri.getLastPathSegment()));
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4807n(uri, "Invalid URI: "));
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
