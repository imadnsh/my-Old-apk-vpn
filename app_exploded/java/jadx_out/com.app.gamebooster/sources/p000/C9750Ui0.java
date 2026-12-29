package p000;

import android.net.Uri;
import com.adapty.internal.crossplatform.AndroidUriAdapter;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: Ui0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9750Ui0 {

    /* renamed from: a */
    public M20 f15661a = M20.f9139c;

    /* renamed from: b */
    public final int f15662b = 1;

    /* renamed from: c */
    public H60 f15663c = G60.f4777a;

    /* renamed from: d */
    public final HashMap f15664d = new HashMap();

    /* renamed from: e */
    public final ArrayList f15665e = new ArrayList();

    /* renamed from: f */
    public final ArrayList f15666f = new ArrayList();

    /* renamed from: g */
    public final int f15667g;

    /* renamed from: h */
    public final int f15668h;

    /* renamed from: i */
    public final boolean f15669i;

    /* renamed from: j */
    public C14224zc0 f15670j;

    /* renamed from: k */
    public final boolean f15671k;

    /* renamed from: l */
    public final C10312bc2 f15672l;

    /* renamed from: m */
    public final C10475cc2 f15673m;

    /* renamed from: n */
    public final ArrayDeque f15674n;

    public C9750Ui0() {
        C14224zc0 c14224zc0 = C9696Ti0.f14940k;
        this.f15667g = 2;
        this.f15668h = 2;
        this.f15669i = true;
        this.f15670j = C9696Ti0.f14940k;
        this.f15671k = true;
        this.f15672l = C9696Ti0.f14942m;
        this.f15673m = C9696Ti0.f14943n;
        this.f15674n = new ArrayDeque();
    }

    /* renamed from: a */
    public final C9696Ti0 m7402a() {
        Nf2 nf2;
        Nf2 nf22;
        ArrayList arrayList = this.f15665e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f15666f;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size + 3);
        arrayList3.addAll(arrayList);
        Collections.reverse(arrayList3);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        Collections.reverse(arrayList4);
        arrayList3.addAll(arrayList4);
        boolean z = SY1.f13969a;
        int i = this.f15667g;
        int i2 = this.f15668h;
        if (i != 2 || i2 != 2) {
            C0692KN c0692kn = new C0692KN(AbstractC0617JN.f7070b, i, i2);
            Nf2 nf23 = Xf2.f17840a;
            Nf2 nf24 = new Nf2(Date.class, c0692kn, 0);
            if (z) {
                RY1 ry1 = SY1.f13971c;
                ry1.getClass();
                nf2 = new Nf2(ry1.f7071a, new C0692KN(ry1, i, i2), 0);
                RY1 ry12 = SY1.f13970b;
                ry12.getClass();
                nf22 = new Nf2(ry12.f7071a, new C0692KN(ry12, i, i2), 0);
            } else {
                nf2 = null;
                nf22 = null;
            }
            arrayList3.add(nf24);
            if (z) {
                arrayList3.add(nf2);
                arrayList3.add(nf22);
            }
        }
        return new C9696Ti0(this.f15661a, this.f15663c, new HashMap(this.f15664d), this.f15669i, this.f15670j, this.f15671k, this.f15662b, new ArrayList(arrayList), new ArrayList(arrayList2), arrayList3, this.f15672l, this.f15673m, new ArrayList(this.f15674n));
    }

    /* renamed from: b */
    public final void m7403b(Type type, Object obj) {
        Objects.requireNonNull(type);
        boolean z = obj instanceof InterfaceC13030sC0;
        AbstractC10075a61.m9203u(z || (obj instanceof MB0) || (obj instanceof AbstractC12607pf2));
        if ((type instanceof Class) && (type == Object.class || PB0.class.isAssignableFrom((Class) type))) {
            throw new IllegalArgumentException("Cannot override built-in adapter for " + type);
        }
        ArrayList arrayList = this.f15665e;
        if (z || (obj instanceof MB0)) {
            Rg2<?> rg2 = Rg2.get(type);
            arrayList.add(new Ce2(obj, rg2, rg2.getType() == rg2.getRawType(), null));
        }
        if (obj instanceof AbstractC12607pf2) {
            Nf2 nf2 = Xf2.f17840a;
            arrayList.add(new Nf2(Rg2.get(type), (AbstractC12607pf2) obj, 2));
        }
    }

    /* renamed from: c */
    public final void m7404c(AndroidUriAdapter androidUriAdapter) {
        if (PB0.class.isAssignableFrom(Uri.class)) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4809p(Uri.class, "Cannot override built-in adapter for "));
        }
        this.f15666f.add(new Ce2(androidUriAdapter, null, false, Uri.class));
    }
}
