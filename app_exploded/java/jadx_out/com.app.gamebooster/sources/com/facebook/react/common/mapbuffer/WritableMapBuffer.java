package com.facebook.react.common.mapbuffer;

import android.util.SparseArray;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;
import p000.C6732i1;
import p000.CV0;
import p000.InterfaceC7539kV;

@InterfaceC7539kV
@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m32050d2 = {"Lcom/facebook/react/common/mapbuffer/WritableMapBuffer;", "LCV0;", "<init>", "()V", "", "getKeys", "()[I", "", "", "getValues", "()[Ljava/lang/Object;", "Pv2", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WritableMapBuffer implements CV0 {

    /* renamed from: a */
    public final SparseArray f26764a = new SparseArray();

    @InterfaceC7539kV
    private final int[] getKeys() {
        SparseArray sparseArray = this.f26764a;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = sparseArray.keyAt(i);
        }
        return iArr;
    }

    @InterfaceC7539kV
    private final Object[] getValues() {
        SparseArray sparseArray = this.f26764a;
        int size = sparseArray.size();
        Object[] objArr = new Object[size];
        for (int i = 0; i < size; i++) {
            Object valueAt = sparseArray.valueAt(i);
            AbstractC10379bz0.m10864p(valueAt, "valueAt(...)");
            objArr[i] = valueAt;
        }
        return objArr;
    }

    @Override // p000.CV0
    /* renamed from: A */
    public final CV0 mo1214A(int i) {
        Object obj = this.f26764a.get(i);
        if (obj == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (obj instanceof CV0) {
            return (CV0) obj;
        }
        throw new IllegalStateException(("Expected " + CV0.class + " for key: " + i + ", found " + obj.getClass() + " instead.").toString());
    }

    @Override // p000.CV0
    public final boolean getBoolean(int i) {
        Object obj = this.f26764a.get(i);
        if (obj == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        throw new IllegalStateException(("Expected " + Boolean.class + " for key: " + i + ", found " + obj.getClass() + " instead.").toString());
    }

    @Override // p000.CV0
    /* renamed from: getCount */
    public final int getF26763c() {
        return this.f26764a.size();
    }

    @Override // p000.CV0
    public final double getDouble(int i) {
        Object obj = this.f26764a.get(i);
        if (obj == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (obj instanceof Double) {
            return ((Number) obj).doubleValue();
        }
        throw new IllegalStateException(("Expected " + Double.class + " for key: " + i + ", found " + obj.getClass() + " instead.").toString());
    }

    @Override // p000.CV0
    public final int getInt(int i) {
        Object obj = this.f26764a.get(i);
        if (obj == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        throw new IllegalStateException(("Expected " + Integer.class + " for key: " + i + ", found " + obj.getClass() + " instead.").toString());
    }

    @Override // p000.CV0
    public final String getString(int i) {
        Object obj = this.f26764a.get(i);
        if (obj == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new IllegalStateException(("Expected " + String.class + " for key: " + i + ", found " + obj.getClass() + " instead.").toString());
    }

    @Override // p000.CV0
    /* renamed from: h */
    public final boolean mo1215h(int i) {
        return this.f26764a.get(i) != null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C6732i1(this, 11);
    }
}
