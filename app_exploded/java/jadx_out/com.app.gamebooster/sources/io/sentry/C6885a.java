package io.sentry;

import com.ironsource.C3597R5;
import io.sentry.protocol.C7280J;
import java.util.concurrent.Callable;

/* renamed from: io.sentry.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6885a {

    /* renamed from: a */
    public final byte[] f47620a;

    /* renamed from: b */
    public final C7280J f47621b;

    /* renamed from: c */
    public final Callable f47622c;

    /* renamed from: d */
    public final String f47623d;

    /* renamed from: e */
    public final String f47624e;

    /* renamed from: f */
    public final String f47625f;

    public C6885a(byte[] bArr, String str, String str2) {
        this(bArr, str, str2, "event.attachment");
    }

    public C6885a(byte[] bArr, String str, String str2, String str3) {
        this.f47620a = bArr;
        this.f47621b = null;
        this.f47622c = null;
        this.f47623d = str;
        this.f47624e = str2;
        this.f47625f = str3;
    }

    public C6885a(C7280J c7280j) {
        this.f47620a = null;
        this.f47621b = c7280j;
        this.f47622c = null;
        this.f47623d = "view-hierarchy.json";
        this.f47624e = C3597R5.f29669M;
        this.f47625f = "event.view_hierarchy";
    }

    public C6885a(Callable callable, String str, String str2) {
        this.f47620a = null;
        this.f47621b = null;
        this.f47622c = callable;
        this.f47623d = str;
        this.f47624e = str2;
        this.f47625f = "event.attachment";
    }
}
