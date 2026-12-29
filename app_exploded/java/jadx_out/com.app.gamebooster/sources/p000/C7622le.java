package p000;

import android.graphics.Color;
import android.net.Uri;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.Exceptions$IllegalArgument;
import expo.modules.kotlin.exception.NullArgumentException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: le */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7622le extends AbstractC8031rY {

    /* renamed from: a */
    public final /* synthetic */ int f51677a;

    public /* synthetic */ C7622le(int i) {
        this.f51677a = i;
    }

    /* renamed from: g */
    public static Color m32243g(double[] dArr) {
        Double valueOf = 3 < dArr.length ? Double.valueOf(dArr[3]) : null;
        Color valueOf2 = Color.valueOf((float) dArr[0], (float) dArr[1], (float) dArr[2], (float) (valueOf != null ? valueOf.doubleValue() : 1.0d));
        AbstractC10379bz0.m10864p(valueOf2, "valueOf(...)");
        return valueOf2;
    }

    /* renamed from: h */
    public static Color m32244h(String str) {
        List list = (List) AbstractC1390Uz.f15932a.get(str);
        if (list != null) {
            Color valueOf = Color.valueOf(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue(), ((Number) list.get(3)).floatValue());
            AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
            return valueOf;
        }
        Color valueOf2 = Color.valueOf(Color.parseColor(str));
        AbstractC10379bz0.m10864p(valueOf2, "valueOf(...)");
        return valueOf2;
    }

    @Override // p000.AbstractC13348u91, p000.InterfaceC11955lg2
    /* renamed from: b */
    public boolean mo57b() {
        switch (this.f51677a) {
            case 1:
                return false;
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                return false;
            case 5:
                return false;
            case 6:
                return false;
            case 7:
                return false;
            case 8:
                return false;
            case 9:
                return false;
            default:
                return super.mo57b();
        }
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        switch (this.f51677a) {
            case 0:
                return new ExpectedType(EnumC6422dH.f43292v);
            case 1:
                return new ExpectedType(new SingleType(EnumC6422dH.f43274d, null), new SingleType(EnumC6422dH.f43278h, null), new SingleType(EnumC6422dH.f43285o, new ExpectedType[]{new ExpectedType(EnumC6422dH.f43273c)}));
            case 2:
                return new ExpectedType(new SingleType(EnumC6422dH.f43274d, null), new SingleType(EnumC6422dH.f43278h, null));
            case 3:
                return new ExpectedType(EnumC6422dH.f43273c);
            case 4:
                return new ExpectedType(EnumC6422dH.f43278h);
            case 5:
                return new ExpectedType(EnumC6422dH.f43278h);
            case 6:
                return new ExpectedType(EnumC6422dH.f43278h);
            case 7:
                return new ExpectedType(EnumC6422dH.f43282l);
            case 8:
                return new ExpectedType(EnumC6422dH.f43278h);
            default:
                return new ExpectedType(EnumC6422dH.f43278h);
        }
    }

    @Override // p000.AbstractC8031rY
    /* renamed from: e */
    public final Object mo59e(Object obj, C6709hg c6709hg, boolean z) {
        switch (this.f51677a) {
            case 0:
                return obj;
            case 1:
                if (obj instanceof Integer) {
                    Color valueOf = Color.valueOf(((Number) obj).intValue());
                    AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
                    return valueOf;
                }
                if (obj instanceof String) {
                    return m32244h((String) obj);
                }
                if (obj instanceof double[]) {
                    return m32243g((double[]) obj);
                }
                throw new UnexpectedException("Unknown argument type: " + IF1.f6249a.mo3768b(obj.getClass()));
            case 2:
                if (obj instanceof String) {
                    LocalDate parse = LocalDate.parse((CharSequence) obj, DateTimeFormatter.ISO_DATE_TIME);
                    AbstractC10379bz0.m10864p(parse, "parse(...)");
                    return parse;
                }
                if (obj instanceof Long) {
                    LocalDate localDate = Instant.ofEpochMilli(((Number) obj).longValue()).atZone(ZoneId.systemDefault()).toLocalDate();
                    AbstractC10379bz0.m10864p(localDate, "toLocalDate(...)");
                    return localDate;
                }
                throw new UnexpectedException("Unknown argument type: " + IF1.f6249a.mo3768b(obj.getClass()));
            case 3:
                return new C1691ZX(Y51.m8412S(((Double) obj).doubleValue(), EnumC6439dY.f43422e));
            case 4:
                return new File((String) obj);
            case 5:
                URI create = URI.create((String) obj);
                AbstractC10379bz0.m10864p(create, "create(...)");
                return create;
            case 6:
                Path path = Paths.get((String) obj, new String[0]);
                AbstractC10379bz0.m10864p(path, "get(...)");
                return path;
            case 7:
                ((ReadableMap) obj).toHashMap();
                return new C14046yV0(0);
            case 8:
                return new URL((String) obj);
            default:
                return Uri.parse((String) obj);
        }
    }

    @Override // p000.AbstractC8031rY
    /* renamed from: f */
    public final Object mo60f(Dynamic dynamic, C6709hg c6709hg, boolean z) {
        Uri parse;
        switch (this.f51677a) {
            case 0:
                switch (AbstractC7548ke.f51037a[dynamic.getType().ordinal()]) {
                    case 1:
                        return Boolean.valueOf(dynamic.asBoolean());
                    case 2:
                        return Double.valueOf(dynamic.asDouble());
                    case 3:
                        String asString = dynamic.asString();
                        if (asString != null) {
                            return asString;
                        }
                        throw new DynamicCastException(IF1.f6249a.mo3768b(String.class));
                    case 4:
                        ReadableMap asMap = dynamic.asMap();
                        if (asMap != null) {
                            return asMap.toHashMap();
                        }
                        throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableMap.class));
                    case 5:
                        ReadableArray asArray = dynamic.asArray();
                        if (asArray != null) {
                            return asArray.toArrayList();
                        }
                        throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
                    case 6:
                        throw new NullArgumentException();
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 1:
                int i = AbstractC1327Tz.f15103a[dynamic.getType().ordinal()];
                if (i == 1) {
                    Color valueOf = Color.valueOf((int) dynamic.asDouble());
                    AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
                    return valueOf;
                }
                if (i == 2) {
                    String asString2 = dynamic.asString();
                    if (asString2 != null) {
                        return m32244h(asString2);
                    }
                    throw new DynamicCastException(IF1.f6249a.mo3768b(String.class));
                }
                if (i != 3) {
                    throw new UnexpectedException("Unknown argument type: " + dynamic.getType());
                }
                ReadableArray asArray2 = dynamic.asArray();
                if (asArray2 == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
                }
                ArrayList<Object> arrayList = asArray2.toArrayList();
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
                for (Object obj : arrayList) {
                    AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Double");
                    arrayList2.add((Double) obj);
                }
                double[] dArr = new double[arrayList2.size()];
                Iterator it = arrayList2.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    dArr[i2] = ((Number) it.next()).doubleValue();
                    i2++;
                }
                return m32243g(dArr);
            case 2:
                int i3 = AbstractC1158RL.f13054a[dynamic.getType().ordinal()];
                if (i3 == 1) {
                    LocalDate parse2 = LocalDate.parse(dynamic.asString(), DateTimeFormatter.ISO_DATE_TIME);
                    AbstractC10379bz0.m10864p(parse2, "parse(...)");
                    return parse2;
                }
                if (i3 == 2) {
                    LocalDate localDate = Instant.ofEpochMilli((long) dynamic.asDouble()).atZone(ZoneId.systemDefault()).toLocalDate();
                    AbstractC10379bz0.m10864p(localDate, "toLocalDate(...)");
                    return localDate;
                }
                throw new UnexpectedException("Unknown argument type: " + dynamic.getType());
            case 3:
                if (dynamic.getType() == ReadableType.Number) {
                    return new C1691ZX(Y51.m8412S(dynamic.asDouble(), EnumC6439dY.f43422e));
                }
                throw new IllegalArgumentException("Expected a number, but received " + dynamic.getType());
            case 4:
                String asString3 = dynamic.asString();
                if (asString3 != null) {
                    return new File(asString3);
                }
                String str = "Cannot convert " + dynamic.getType() + " to File";
                AbstractC10379bz0.m10865q(str, "message");
                throw new Exceptions$IllegalArgument(str, null);
            case 5:
                URI create = URI.create(dynamic.asString());
                AbstractC10379bz0.m10864p(create, "create(...)");
                return create;
            case 6:
                Path path = Paths.get(dynamic.asString(), new String[0]);
                AbstractC10379bz0.m10864p(path, "get(...)");
                return path;
            case 7:
                ReadableMap asMap2 = dynamic.asMap();
                if (asMap2 == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableMap.class));
                }
                asMap2.toHashMap();
                return new C14046yV0(0);
            case 8:
                return new URL(dynamic.asString());
            default:
                String asString4 = dynamic.asString();
                if (asString4 == null || (parse = Uri.parse(asString4)) == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(Uri.class));
                }
                return parse;
        }
    }
}
