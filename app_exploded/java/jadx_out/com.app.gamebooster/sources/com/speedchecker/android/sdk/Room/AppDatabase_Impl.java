package com.speedchecker.android.sdk.Room;

import android.content.Context;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.AbstractC10379bz0;
import p000.AbstractC12506p01;
import p000.C0614JK;
import p000.C11197gz2;
import p000.C12336nz0;
import p000.C7550kg;
import p000.CK0;
import p000.InterfaceC13820x32;
import p000.Xx2;
import p000.ZT1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AppDatabase_Impl extends AppDatabase {

    /* renamed from: b */
    public volatile Xx2 f41271b;

    /* renamed from: c */
    public volatile C11197gz2 f41272c;

    @Override // com.speedchecker.android.sdk.Room.AppDatabase
    /* renamed from: c */
    public final Xx2 mo27047c() {
        Xx2 xx2;
        if (this.f41271b != null) {
            return this.f41271b;
        }
        synchronized (this) {
            try {
                if (this.f41271b == null) {
                    this.f41271b = new Xx2(this);
                }
                xx2 = this.f41271b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xx2;
    }

    @Override // p000.AbstractC13372uJ1
    public final C12336nz0 createInvalidationTracker() {
        return new C12336nz0(this, new HashMap(0), new HashMap(0), "BackupData", "MLSData");
    }

    @Override // p000.AbstractC13372uJ1
    public final InterfaceC13820x32 createOpenHelper(C0614JK c0614jk) {
        CK0 ck0 = new CK0(c0614jk, new C7550kg(this), "4c2a18065399a83b24d31fcc5875bf51", "6bfba9daafa3c9fe7dad37a3c4ddcdb9");
        Context context = c0614jk.f7034a;
        AbstractC10379bz0.m10865q(context, "context");
        return c0614jk.f7036c.mo495f(new ZT1(context, c0614jk.f7035b, ck0, false, false));
    }

    @Override // com.speedchecker.android.sdk.Room.AppDatabase
    /* renamed from: e */
    public final C11197gz2 mo27048e() {
        C11197gz2 c11197gz2;
        if (this.f41272c != null) {
            return this.f41272c;
        }
        synchronized (this) {
            try {
                if (this.f41272c == null) {
                    this.f41272c = new C11197gz2(this);
                }
                c11197gz2 = this.f41272c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c11197gz2;
    }

    @Override // p000.AbstractC13372uJ1
    public final List getAutoMigrations(Map map) {
        return Arrays.asList(new AbstractC12506p01[0]);
    }

    @Override // p000.AbstractC13372uJ1
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // p000.AbstractC13372uJ1
    public final Map getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        List list = Collections.EMPTY_LIST;
        hashMap.put(Xx2.class, list);
        hashMap.put(C11197gz2.class, list);
        return hashMap;
    }
}
