package com.adapty.utils;

import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;

@Metadata(m32049d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001.B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00028\u0001¢\u0006\u0004\b\u000f\u0010\rJ\u001a\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00152\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00130\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u001a8G¢\u0006\u0006\u001a\u0004\b#\u0010\u001cR#\u0010(\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%0$8G¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00010)8G¢\u0006\u0006\u001a\u0004\b*\u0010+R;\u0010-\u001a,\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00130%0$8G¢\u0006\u0006\u001a\u0004\b,\u0010'¨\u0006/"}, m32050d2 = {"Lcom/adapty/utils/ImmutableMap;", "K", "V", "", "", AdaptyImmutableMapTypeAdapterFactory.MAP, "<init>", "(Ljava/util/Map;)V", "", "isEmpty", "()Z", "key", "containsKey", "(Ljava/lang/Object;)Z", "value", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lcom/adapty/utils/Callback;", "Lcom/adapty/utils/ImmutableMap$Entry;", "action", "LTi2;", "forEach", "(Lcom/adapty/utils/Callback;)V", C5266r2.f37146d, "equals", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "getMap$adapty_release", "()Ljava/util/Map;", "size", "Lcom/adapty/utils/ImmutableCollection;", "", "keySet", "()Lcom/adapty/utils/ImmutableCollection;", "keys", "Lcom/adapty/utils/ImmutableList;", AdaptyCustomAssetTypeAdapterFactory.VALUES, "()Lcom/adapty/utils/ImmutableList;", "entrySet", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "Entry", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ImmutableMap<K, V> {
    private final Map<K, V> map;

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010&\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u0013*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003:\u0001\u0013B\u001b\b\u0002\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0007\u001a\u00028\u00028F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00028\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/utils/ImmutableMap$Entry;", "K", "V", "", "mapEntry", "", "(Ljava/util/Map$Entry;)V", "key", "getKey", "()Ljava/lang/Object;", "value", "getValue", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Entry<K, V> {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Map.Entry<K, V> mapEntry;

        @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010&\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0004\b\u0004\u0010\u0005\"\u0004\b\u0005\u0010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/utils/ImmutableMap$Entry$Companion;", "", "()V", Constants.MessagePayloadKeys.FROM, "Lcom/adapty/utils/ImmutableMap$Entry;", "K", "V", "mapEntry", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final <K, V> Entry<K, V> from(Map.Entry<? extends K, ? extends V> mapEntry) {
                AbstractC10379bz0.m10865q(mapEntry, "mapEntry");
                return new Entry<>(mapEntry, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Entry(Map.Entry entry, DefaultConstructorMarker defaultConstructorMarker) {
            this(entry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Entry.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.utils.ImmutableMap.Entry<*, *>");
            return AbstractC10379bz0.m10859k(this.mapEntry, ((Entry) other).mapEntry);
        }

        public final K getKey() {
            return this.mapEntry.getKey();
        }

        public final V getValue() {
            return this.mapEntry.getValue();
        }

        public int hashCode() {
            return this.mapEntry.hashCode();
        }

        public String toString() {
            return this.mapEntry.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Entry(Map.Entry<? extends K, ? extends V> entry) {
            this.mapEntry = entry;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableMap(Map<K, ? extends V> map) {
        AbstractC10379bz0.m10865q(map, AdaptyImmutableMapTypeAdapterFactory.MAP);
        this.map = map;
    }

    public final boolean containsKey(K key) {
        return this.map.containsKey(key);
    }

    public final boolean containsValue(V value) {
        return this.map.containsValue(value);
    }

    public final ImmutableCollection<Entry<K, V>, Set<Entry<K, V>>> entrySet() {
        Set<Map.Entry<K, V>> entrySet = this.map.entrySet();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Entry.Companion companion = Entry.INSTANCE;
        Iterator<T> it = entrySet.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(companion.from((Map.Entry) it.next()));
        }
        return new ImmutableCollection<>(linkedHashSet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ImmutableMap.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.utils.ImmutableMap<*, *>");
        return AbstractC10379bz0.m10859k(this.map, ((ImmutableMap) other).map);
    }

    public final void forEach(Callback<Entry<K, V>> action) {
        AbstractC10379bz0.m10865q(action, "action");
        Iterator<T> it = this.map.entrySet().iterator();
        while (it.hasNext()) {
            action.onResult(Entry.INSTANCE.from((Map.Entry) it.next()));
        }
    }

    public final V get(K key) {
        return this.map.get(key);
    }

    /* renamed from: getMap$adapty_release, reason: from getter */
    public final /* synthetic */ Map getMap() {
        return this.map;
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public final boolean isEmpty() {
        return this.map.isEmpty();
    }

    public final ImmutableCollection<K, Set<K>> keySet() {
        return new ImmutableCollection<>(this.map.keySet());
    }

    public final int size() {
        return this.map.size();
    }

    public String toString() {
        return this.map.toString();
    }

    public final ImmutableList<V> values() {
        return new ImmutableList<>(AbstractC8207tz.m34825u1(this.map.values()));
    }
}
