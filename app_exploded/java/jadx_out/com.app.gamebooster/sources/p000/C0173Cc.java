package p000;

import com.facebook.animated.gif.GifImage;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Cc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0173Cc {

    /* renamed from: a */
    public final GifImage f2084a;

    /* renamed from: b */
    public C0025AN f2085b;

    /* renamed from: c */
    public ArrayList f2086c;

    /* renamed from: d */
    public String f2087d;

    public C0173Cc(GifImage gifImage) {
        this.f2084a = gifImage;
    }

    public C0173Cc(C0173Cc c0173Cc) {
        ArrayList arrayList;
        this.f2084a = c0173Cc.f2084a;
        this.f2085b = C0025AN.m163g(c0173Cc.f2085b);
        ArrayList arrayList2 = c0173Cc.f2086c;
        if (arrayList2 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(C0025AN.m163g((C0025AN) it.next()));
            }
            arrayList = arrayList3;
        }
        this.f2086c = arrayList;
        this.f2087d = c0173Cc.f2087d;
    }
}
