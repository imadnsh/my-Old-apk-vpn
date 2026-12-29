package p000;

import android.app.Notification;

/* renamed from: Na1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9355Na1 {

    /* renamed from: a */
    public final String f10269a;

    /* renamed from: b */
    public final int f10270b;

    /* renamed from: c */
    public final Notification f10271c;

    public C9355Na1(String str, int i, Notification notification) {
        this.f10269a = str;
        this.f10270b = i;
        this.f10271c = notification;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f10269a);
        sb.append(", id:");
        return AbstractC0804Lz.m4590g(this.f10270b, ", tag:null]", sb);
    }
}
