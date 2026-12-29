package p000;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnsupportedClass;
import expo.modules.kotlin.jni.ExpectedType;

/* renamed from: ng2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12281ng2 extends AbstractC8031rY {

    /* renamed from: a */
    public final /* synthetic */ int f53379a;

    /* renamed from: b */
    public final /* synthetic */ ExpectedType f53380b;

    public /* synthetic */ C12281ng2(ExpectedType expectedType, int i) {
        this.f53379a = i;
        this.f53380b = expectedType;
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        switch (this.f53379a) {
        }
        return this.f53380b;
    }

    @Override // p000.AbstractC8031rY
    /* renamed from: e */
    public final Object mo59e(Object obj, C6709hg c6709hg, boolean z) {
        switch (this.f53379a) {
            case 0:
                return (Integer) obj;
            case 1:
                return (Long) obj;
            case 2:
                return (Double) obj;
            case 3:
                return (Float) obj;
            case 4:
                return (Boolean) obj;
            case 5:
                return (String) obj;
            case 6:
                return (ReadableArray) obj;
            case 7:
                return (ReadableMap) obj;
            case 8:
            case 9:
                return obj;
            case 10:
                return (int[]) obj;
            case 11:
                return (long[]) obj;
            case 12:
                return (double[]) obj;
            case 13:
                return (float[]) obj;
            default:
                return (boolean[]) obj;
        }
    }

    @Override // p000.AbstractC8031rY
    /* renamed from: f */
    public final Object mo60f(Dynamic dynamic, C6709hg c6709hg, boolean z) {
        switch (this.f53379a) {
            case 0:
                return Integer.valueOf((int) dynamic.asDouble());
            case 1:
                return Long.valueOf((long) dynamic.asDouble());
            case 2:
                return Double.valueOf(dynamic.asDouble());
            case 3:
                return Float.valueOf((float) dynamic.asDouble());
            case 4:
                return Boolean.valueOf(dynamic.asBoolean());
            case 5:
                String asString = dynamic.asString();
                if (asString != null) {
                    return asString;
                }
                throw new DynamicCastException(IF1.f6249a.mo3768b(String.class));
            case 6:
                ReadableArray asArray = dynamic.asArray();
                if (asArray != null) {
                    return asArray;
                }
                throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
            case 7:
                ReadableMap asMap = dynamic.asMap();
                if (asMap != null) {
                    return asMap;
                }
                throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableMap.class));
            case 8:
                throw new UnsupportedClass(IF1.f6249a.mo3768b(Object.class));
            case 9:
                throw new UnsupportedClass(IF1.f6249a.mo3768b(Object.class));
            case 10:
                ReadableArray asArray2 = dynamic.asArray();
                if (asArray2 == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
                }
                int size = asArray2.size();
                int[] iArr = new int[size];
                for (int i = 0; i < size; i++) {
                    iArr[i] = asArray2.getInt(i);
                }
                return iArr;
            case 11:
                ReadableArray asArray3 = dynamic.asArray();
                if (asArray3 == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
                }
                int size2 = asArray3.size();
                long[] jArr = new long[size2];
                for (int i2 = 0; i2 < size2; i2++) {
                    jArr[i2] = (long) asArray3.getDouble(i2);
                }
                return jArr;
            case 12:
                ReadableArray asArray4 = dynamic.asArray();
                if (asArray4 == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
                }
                int size3 = asArray4.size();
                double[] dArr = new double[size3];
                for (int i3 = 0; i3 < size3; i3++) {
                    dArr[i3] = asArray4.getDouble(i3);
                }
                return dArr;
            case 13:
                ReadableArray asArray5 = dynamic.asArray();
                if (asArray5 == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
                }
                int size4 = asArray5.size();
                float[] fArr = new float[size4];
                for (int i4 = 0; i4 < size4; i4++) {
                    fArr[i4] = (float) asArray5.getDouble(i4);
                }
                return fArr;
            default:
                ReadableArray asArray6 = dynamic.asArray();
                if (asArray6 == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
                }
                int size5 = asArray6.size();
                boolean[] zArr = new boolean[size5];
                for (int i5 = 0; i5 < size5; i5++) {
                    zArr[i5] = asArray6.getBoolean(i5);
                }
                return zArr;
        }
    }
}
