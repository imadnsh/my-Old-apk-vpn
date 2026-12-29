package p000;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Bj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8726Bj0 extends AbstractC7648m0 {

    /* renamed from: a */
    public final InterfaceC14014yF0 f1250a;

    /* renamed from: b */
    public final InterfaceC14014yF0 f1251b;

    /* renamed from: c */
    public final /* synthetic */ int f1252c;

    /* renamed from: d */
    public final C8672Aj0 f1253d;

    public C8726Bj0(InterfaceC14014yF0 interfaceC14014yF0, InterfaceC14014yF0 interfaceC14014yF02, byte b) {
        this.f1250a = interfaceC14014yF0;
        this.f1251b = interfaceC14014yF02;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: a */
    public final Object mo760a() {
        switch (this.f1252c) {
            case 0:
                return new HashMap();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: b */
    public final int mo761b(Object obj) {
        int size;
        switch (this.f1252c) {
            case 0:
                HashMap hashMap = (HashMap) obj;
                AbstractC10379bz0.m10865q(hashMap, "<this>");
                size = hashMap.size();
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                AbstractC10379bz0.m10865q(linkedHashMap, "<this>");
                size = linkedHashMap.size();
                break;
        }
        return size * 2;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: c */
    public final Iterator mo762c(Object obj) {
        switch (this.f1252c) {
            case 0:
                Map map = (Map) obj;
                AbstractC10379bz0.m10865q(map, "<this>");
                return map.entrySet().iterator();
            default:
                Map map2 = (Map) obj;
                AbstractC10379bz0.m10865q(map2, "<this>");
                return map2.entrySet().iterator();
        }
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        switch (this.f1252c) {
            case 0:
                Map map = (Map) obj;
                AbstractC10379bz0.m10865q(map, "<this>");
                return map.size();
            default:
                Map map2 = (Map) obj;
                AbstractC10379bz0.m10865q(map2, "<this>");
                return map2.size();
        }
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: f */
    public final void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        Map map = (Map) obj;
        AbstractC10379bz0.m10865q(map, "builder");
        Object mo2209z = interfaceC7519kC.mo2209z(getDescriptor(), i, this.f1250a, null);
        int mo4084x = interfaceC7519kC.mo4084x(getDescriptor());
        if (mo4084x != i + 1) {
            throw new IllegalArgumentException(GD0.m2524f(i, "Value must follow key in a map, index for key: ", mo4084x, ", returned index for value: ").toString());
        }
        boolean containsKey = map.containsKey(mo2209z);
        InterfaceC14014yF0 interfaceC14014yF0 = this.f1251b;
        map.put(mo2209z, (!containsKey || (interfaceC14014yF0.getDescriptor().mo106b() instanceof AbstractC9607Rr1)) ? interfaceC7519kC.mo2209z(getDescriptor(), mo4084x, interfaceC14014yF0, null) : interfaceC7519kC.mo2209z(getDescriptor(), mo4084x, interfaceC14014yF0, AbstractC10949fW0.m29435h0(mo2209z, map)));
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        switch (this.f1252c) {
            case 0:
                AbstractC10379bz0.m10865q(null, "<this>");
                return new HashMap((Map) null);
            default:
                AbstractC10379bz0.m10865q(null, "<this>");
                return new LinkedHashMap((Map) null);
        }
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        switch (this.f1252c) {
        }
        return this.f1253d;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: h */
    public final Object mo766h(Object obj) {
        switch (this.f1252c) {
            case 0:
                HashMap hashMap = (HashMap) obj;
                AbstractC10379bz0.m10865q(hashMap, "<this>");
                return hashMap;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                AbstractC10379bz0.m10865q(linkedHashMap, "<this>");
                return linkedHashMap;
        }
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        int mo763d = mo763d(obj);
        AQ1 descriptor = getDescriptor();
        InterfaceC7592lC mo3403t = i00.mo3403t(descriptor, mo763d);
        Iterator mo762c = mo762c(obj);
        int i = 0;
        while (mo762c.hasNext()) {
            Map.Entry entry = (Map.Entry) mo762c.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            mo3403t.mo3512k(getDescriptor(), i, this.f1250a, key);
            i += 2;
            mo3403t.mo3512k(getDescriptor(), i2, this.f1251b, value);
        }
        mo3403t.mo3508b(descriptor);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8726Bj0(InterfaceC14014yF0 interfaceC14014yF0, InterfaceC14014yF0 interfaceC14014yF02, int i) {
        this(interfaceC14014yF0, interfaceC14014yF02, (byte) 0);
        this.f1252c = i;
        switch (i) {
            case 1:
                AbstractC10379bz0.m10865q(interfaceC14014yF0, "kSerializer");
                AbstractC10379bz0.m10865q(interfaceC14014yF02, "vSerializer");
                this(interfaceC14014yF0, interfaceC14014yF02, (byte) 0);
                AQ1 descriptor = interfaceC14014yF0.getDescriptor();
                AQ1 descriptor2 = interfaceC14014yF02.getDescriptor();
                AbstractC10379bz0.m10865q(descriptor, "keyDesc");
                AbstractC10379bz0.m10865q(descriptor2, "valueDesc");
                this.f1253d = new C8672Aj0("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
                break;
            default:
                AbstractC10379bz0.m10865q(interfaceC14014yF0, "kSerializer");
                AbstractC10379bz0.m10865q(interfaceC14014yF02, "vSerializer");
                AQ1 descriptor3 = interfaceC14014yF0.getDescriptor();
                AQ1 descriptor4 = interfaceC14014yF02.getDescriptor();
                AbstractC10379bz0.m10865q(descriptor3, "keyDesc");
                AbstractC10379bz0.m10865q(descriptor4, "valueDesc");
                this.f1253d = new C8672Aj0("kotlin.collections.HashMap", descriptor3, descriptor4);
                break;
        }
    }
}
