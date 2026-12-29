package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Rr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9606Rr0 {

    /* renamed from: a */
    public final String f13388a;

    /* renamed from: b */
    public final float f13389b;

    /* renamed from: c */
    public final float f13390c;

    /* renamed from: d */
    public final float f13391d;

    /* renamed from: e */
    public final float f13392e;

    /* renamed from: f */
    public final float f13393f;

    /* renamed from: g */
    public final float f13394g;

    /* renamed from: h */
    public final float f13395h;

    /* renamed from: i */
    public final List f13396i;

    /* renamed from: j */
    public final ArrayList f13397j;

    public C9606Rr0(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, int i) {
        str = (i & 1) != 0 ? "" : str;
        f = (i & 2) != 0 ? 0.0f : f;
        f2 = (i & 4) != 0 ? 0.0f : f2;
        f3 = (i & 8) != 0 ? 0.0f : f3;
        f4 = (i & 16) != 0 ? 1.0f : f4;
        f5 = (i & 32) != 0 ? 1.0f : f5;
        f6 = (i & 64) != 0 ? 0.0f : f6;
        f7 = (i & 128) != 0 ? 0.0f : f7;
        if ((i & 256) != 0) {
            int i2 = AbstractC11647jm2.f50361a;
            list = C12994s00.f56619a;
        }
        ArrayList arrayList = new ArrayList();
        this.f13388a = str;
        this.f13389b = f;
        this.f13390c = f2;
        this.f13391d = f3;
        this.f13392e = f4;
        this.f13393f = f5;
        this.f13394g = f6;
        this.f13395h = f7;
        this.f13396i = list;
        this.f13397j = arrayList;
    }
}
