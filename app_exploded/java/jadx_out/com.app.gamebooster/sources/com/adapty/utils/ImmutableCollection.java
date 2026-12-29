package com.adapty.utils;

import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.InterfaceC13687wE0;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u001c\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0002\u0010\u0006J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0013\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u000bH\u0016J\u0013\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u000eJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0016\u0010\u0005\u001a\u00028\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/utils/ImmutableCollection;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "C", "", "", "collection", "(Ljava/util/Collection;)V", "getCollection$adapty_release", "()Ljava/util/Collection;", "Ljava/util/Collection;", "size", "", "()I", "contains", "", "element", "(Ljava/lang/Object;)Z", "containsAll", "elements", "equals", C5266r2.f37146d, "", "hashCode", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class ImmutableCollection<T, C extends Collection<? extends T>> implements Iterable<T>, InterfaceC13687wE0 {
    private final C collection;

    public ImmutableCollection(C c) {
        AbstractC10379bz0.m10865q(c, "collection");
        this.collection = c;
    }

    public final boolean contains(T element) {
        return this.collection.contains(element);
    }

    public final boolean containsAll(Collection<? extends T> elements) {
        AbstractC10379bz0.m10865q(elements, "elements");
        return this.collection.containsAll(elements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ImmutableCollection) && AbstractC10379bz0.m10859k(this.collection, ((ImmutableCollection) other).collection);
    }

    /* renamed from: getCollection$adapty_release, reason: from getter */
    public final /* synthetic */ Collection getCollection() {
        return this.collection;
    }

    public int hashCode() {
        return this.collection.hashCode();
    }

    public final int indexOf(T element) {
        return AbstractC8207tz.m34799U0(this.collection, element);
    }

    public final boolean isEmpty() {
        return this.collection.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this.collection.iterator();
    }

    public final int size() {
        return this.collection.size();
    }

    public String toString() {
        return this.collection.toString();
    }
}
