package p000;

import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.SerializationException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OV0 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public final InterfaceC14014yF0 f10916a;

    /* renamed from: b */
    public final InterfaceC14014yF0 f10917b;

    /* renamed from: c */
    public final /* synthetic */ int f10918c;

    /* renamed from: d */
    public final CQ1 f10919d;

    public OV0(InterfaceC14014yF0 interfaceC14014yF0, InterfaceC14014yF0 interfaceC14014yF02, byte b) {
        this.f10916a = interfaceC14014yF0;
        this.f10917b = interfaceC14014yF02;
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        Object nv0;
        Object obj = AbstractC12937rh0.f56337m;
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        AQ1 descriptor = getDescriptor();
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(descriptor);
        Object obj2 = obj;
        Object obj3 = obj2;
        while (true) {
            int mo4084x = mo2187c.mo4084x(getDescriptor());
            if (mo4084x == -1) {
                if (obj2 == obj) {
                    throw new SerializationException("Element 'key' is missing");
                }
                if (obj3 == obj) {
                    throw new SerializationException("Element 'value' is missing");
                }
                switch (this.f10918c) {
                    case 0:
                        nv0 = new NV0(obj2, obj3);
                        break;
                    default:
                        nv0 = new Pair(obj2, obj3);
                        break;
                }
                mo2187c.mo2186b(descriptor);
                return nv0;
            }
            if (mo4084x == 0) {
                obj2 = mo2187c.mo2209z(getDescriptor(), 0, this.f10916a, null);
            } else {
                if (mo4084x != 1) {
                    throw new SerializationException(AbstractC9327Mm1.m4805l(mo4084x, "Invalid index: "));
                }
                obj3 = mo2187c.mo2209z(getDescriptor(), 1, this.f10917b, null);
            }
        }
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        switch (this.f10918c) {
        }
        return this.f10919d;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        Object key;
        Object value;
        AbstractC10379bz0.m10865q(i00, "encoder");
        InterfaceC7592lC mo3397c = i00.mo3397c(getDescriptor());
        AQ1 descriptor = getDescriptor();
        switch (this.f10918c) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC10379bz0.m10865q(entry, "<this>");
                key = entry.getKey();
                break;
            default:
                Pair pair = (Pair) obj;
                AbstractC10379bz0.m10865q(pair, "<this>");
                key = pair.f51157a;
                break;
        }
        mo3397c.mo3512k(descriptor, 0, this.f10916a, key);
        AQ1 descriptor2 = getDescriptor();
        switch (this.f10918c) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                AbstractC10379bz0.m10865q(entry2, "<this>");
                value = entry2.getValue();
                break;
            default:
                Pair pair2 = (Pair) obj;
                AbstractC10379bz0.m10865q(pair2, "<this>");
                value = pair2.f51158b;
                break;
        }
        mo3397c.mo3512k(descriptor2, 1, this.f10917b, value);
        mo3397c.mo3508b(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OV0(final InterfaceC14014yF0 interfaceC14014yF0, final InterfaceC14014yF0 interfaceC14014yF02, int i) {
        this(interfaceC14014yF0, interfaceC14014yF02, (byte) 0);
        this.f10918c = i;
        switch (i) {
            case 1:
                this(interfaceC14014yF0, interfaceC14014yF02, (byte) 0);
                final int i2 = 1;
                this.f10919d = AbstractC9028Gz0.m2845C("kotlin.Pair", new AQ1[0], new Function1() { // from class: MV0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        C8070rx c8070rx = (C8070rx) obj;
                        switch (i2) {
                            case 0:
                                AbstractC10379bz0.m10865q(c8070rx, "$this$buildSerialDescriptor");
                                C8070rx.m34027a(c8070rx, "key", interfaceC14014yF0.getDescriptor());
                                C8070rx.m34027a(c8070rx, "value", interfaceC14014yF02.getDescriptor());
                                break;
                            default:
                                AbstractC10379bz0.m10865q(c8070rx, "$this$buildClassSerialDescriptor");
                                C8070rx.m34027a(c8070rx, "first", interfaceC14014yF0.getDescriptor());
                                C8070rx.m34027a(c8070rx, "second", interfaceC14014yF02.getDescriptor());
                                break;
                        }
                        return Ti2.f14964a;
                    }
                });
                break;
            default:
                final int i3 = 0;
                this.f10919d = AbstractC9028Gz0.m2846D("kotlin.collections.Map.Entry", H12.f5433h, new AQ1[0], new Function1() { // from class: MV0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        C8070rx c8070rx = (C8070rx) obj;
                        switch (i3) {
                            case 0:
                                AbstractC10379bz0.m10865q(c8070rx, "$this$buildSerialDescriptor");
                                C8070rx.m34027a(c8070rx, "key", interfaceC14014yF0.getDescriptor());
                                C8070rx.m34027a(c8070rx, "value", interfaceC14014yF02.getDescriptor());
                                break;
                            default:
                                AbstractC10379bz0.m10865q(c8070rx, "$this$buildClassSerialDescriptor");
                                C8070rx.m34027a(c8070rx, "first", interfaceC14014yF0.getDescriptor());
                                C8070rx.m34027a(c8070rx, "second", interfaceC14014yF02.getDescriptor());
                                break;
                        }
                        return Ti2.f14964a;
                    }
                });
                break;
        }
    }
}
