package androidx.media3.common.util;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC12315ns0;
import p000.AbstractC12970rs0;
import p000.C11500is0;
import p000.C11896lG1;
import p000.C9487Pl1;
import p000.InterfaceC8824De0;

@UnstableApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BundleCollectionUtil {
    private BundleCollectionUtil() {
    }

    public static HashMap<String, String> bundleToStringHashMap(Bundle bundle) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (bundle != Bundle.EMPTY) {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (string != null) {
                    hashMap.put(str, string);
                }
            }
        }
        return hashMap;
    }

    public static AbstractC12970rs0 bundleToStringImmutableMap(Bundle bundle) {
        return bundle == Bundle.EMPTY ? C11896lG1.f51448g : AbstractC12970rs0.m33976b(bundleToStringHashMap(bundle));
    }

    public static void ensureClassLoader(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) Util.castNonNull(BundleCollectionUtil.class.getClassLoader()));
        }
    }

    public static <T> AbstractC12315ns0 fromBundleList(InterfaceC8824De0 interfaceC8824De0, List<Bundle> list) {
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        for (int i = 0; i < list.size(); i++) {
            m32841n.m29208a(interfaceC8824De0.apply((Bundle) Assertions.checkNotNull(list.get(i))));
        }
        return m32841n.m31341g();
    }

    public static <T> SparseArray<T> fromBundleSparseArray(InterfaceC8824De0 interfaceC8824De0, SparseArray<Bundle> sparseArray) {
        C9487Pl1 c9487Pl1 = (SparseArray<T>) new SparseArray(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            c9487Pl1.put(sparseArray.keyAt(i), interfaceC8824De0.apply(sparseArray.valueAt(i)));
        }
        return c9487Pl1;
    }

    public static Bundle getBundleWithDefault(Bundle bundle, String str, Bundle bundle2) {
        Bundle bundle3 = bundle.getBundle(str);
        return bundle3 != null ? bundle3 : bundle2;
    }

    public static ArrayList<Integer> getIntegerArrayListWithDefault(Bundle bundle, String str, ArrayList<Integer> arrayList) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str);
        return integerArrayList != null ? integerArrayList : arrayList;
    }

    public static Bundle stringMapToBundle(Map<String, String> map) {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    public static <T> ArrayList<Bundle> toBundleArrayList(Collection<T> collection, InterfaceC8824De0 interfaceC8824De0) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) interfaceC8824De0.apply(it.next()));
        }
        return arrayList;
    }

    public static <T> AbstractC12315ns0 toBundleList(List<T> list, InterfaceC8824De0 interfaceC8824De0) {
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        for (int i = 0; i < list.size(); i++) {
            m32841n.m29208a((Bundle) interfaceC8824De0.apply(list.get(i)));
        }
        return m32841n.m31341g();
    }

    public static <T> SparseArray<Bundle> toBundleSparseArray(SparseArray<T> sparseArray, InterfaceC8824De0 interfaceC8824De0) {
        SparseArray<Bundle> sparseArray2 = new SparseArray<>(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), (Bundle) interfaceC8824De0.apply(sparseArray.valueAt(i)));
        }
        return sparseArray2;
    }
}
