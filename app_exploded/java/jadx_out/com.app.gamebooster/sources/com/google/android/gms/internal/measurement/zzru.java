package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.text.TextUtils;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import p000.AbstractC12315ns0;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.C11081gG1;
import p000.C11500is0;
import p000.C1253Sp;
import p000.C13316ty2;
import p000.C1717Zv;
import p000.C1919aw;
import p000.GY1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzru {
    private final Map zza;
    private final Map zzb;
    private final List zzc;

    public zzru(List list) {
        List<zztc> list2 = Collections.EMPTY_LIST;
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzsx zzsxVar = (zzsx) it.next();
            if (TextUtils.isEmpty(zzsxVar.zzc())) {
                AbstractC6925S.m30769z("MobStore.FileStorage", "Cannot register backend, name empty");
            } else {
                zzsx zzsxVar2 = (zzsx) this.zza.put(zzsxVar.zzc(), zzsxVar);
                if (zzsxVar2 != null) {
                    String canonicalName = zzsxVar2.getClass().getCanonicalName();
                    String canonicalName2 = zzsxVar.getClass().getCanonicalName();
                    throw new IllegalArgumentException(AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(canonicalName).length() + 30 + String.valueOf(canonicalName2).length()), "Cannot override Backend ", canonicalName, " with ", canonicalName2));
                }
            }
        }
        for (zztc zztcVar : list2) {
            if (TextUtils.isEmpty(zztcVar.zza())) {
                AbstractC6925S.m30769z("MobStore.FileStorage", "Cannot register transform, name empty");
            } else {
                zztc zztcVar2 = (zztc) this.zzb.put(zztcVar.zza(), zztcVar);
                if (zztcVar2 != null) {
                    String canonicalName3 = zztcVar2.getClass().getCanonicalName();
                    String canonicalName4 = zztcVar.getClass().getCanonicalName();
                    throw new IllegalArgumentException(AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(canonicalName3).length() + 35 + String.valueOf(canonicalName4).length()), "Cannot to override Transform ", canonicalName3, " with ", canonicalName4));
                }
            }
        }
        this.zzc.addAll(list2);
    }

    private final zzrs zze(Uri uri) throws IOException {
        List list;
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        C11500is0 m32841n2 = AbstractC12315ns0.m32841n();
        String encodedFragment = uri.getEncodedFragment();
        if (TextUtils.isEmpty(encodedFragment) || !encodedFragment.startsWith("transform=")) {
            list = C11081gG1.f45491e;
        } else {
            String substring = encodedFragment.substring(10);
            C1253Sp c1253Sp = new C1253Sp(new C13316ty2(new C1717Zv("+".charAt(0))), true, C1919aw.f21581a, Integer.MAX_VALUE);
            substring.getClass();
            list = AbstractC12315ns0.m32842o(new GY1(c1253Sp, substring));
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m32841n2.m29208a(zzsp.zza((String) list.get(i)));
        }
        C11081gG1 m31341g = m32841n2.m31341g();
        int i2 = m31341g.f45493d;
        for (int i3 = 0; i3 < i2; i3++) {
            String str = (String) m31341g.get(i3);
            zztc zztcVar = (zztc) this.zzb.get(str);
            if (zztcVar == null) {
                String valueOf = String.valueOf(uri);
                throw new zzsk(AbstractC8432xM.m35722h(new StringBuilder(str.length() + 40 + valueOf.length()), "Requested transform isn't registered: ", str, ": ", valueOf));
            }
            m32841n.m29208a(zztcVar);
        }
        AbstractC12315ns0 mo32085x = m32841n.m31341g().mo32085x();
        zzrr zzrrVar = new zzrr(null);
        String scheme = uri.getScheme();
        zzsx zzsxVar = (zzsx) this.zza.get(scheme);
        if (zzsxVar == null) {
            throw new zzsk(AbstractC8323vk.m35202m("Requested backend isn't registered: ", scheme));
        }
        zzrrVar.zza(zzsxVar);
        zzrrVar.zzc(this.zzc);
        zzrrVar.zzb(mo32085x);
        zzrrVar.zze(uri);
        if (!mo32085x.isEmpty()) {
            ArrayList arrayList = new ArrayList(uri.getPathSegments());
            if (!arrayList.isEmpty() && !uri.getPath().endsWith("/")) {
                String str2 = (String) arrayList.get(arrayList.size() - 1);
                ListIterator listIterator = mo32085x.listIterator(mo32085x.size());
                while (listIterator.hasPrevious()) {
                }
                arrayList.set(arrayList.size() - 1, str2);
                uri = uri.buildUpon().path(TextUtils.join("/", arrayList)).encodedFragment(null).build();
            }
        }
        zzrrVar.zzd(uri);
        return new zzrs(zzrrVar);
    }

    public final Object zza(Uri uri, zzrt zzrtVar) throws IOException {
        return zzrtVar.zza(zze(uri));
    }

    public final void zzb(Uri uri) throws IOException {
        zzrs zze = zze(uri);
        zze.zza().zzk(zze.zzb());
    }

    public final boolean zzc(Uri uri) throws IOException {
        zzrs zze = zze(uri);
        return zze.zza().zze(zze.zzb());
    }

    public final void zzd(Uri uri, Uri uri2) throws IOException {
        zzrs zze = zze(uri);
        zzrs zze2 = zze(uri2);
        if (zze.zza() != zze2.zza()) {
            throw new zzsk("Cannot rename file across backends");
        }
        zze.zza().zzl(zze.zzb(), zze2.zzb());
    }
}
