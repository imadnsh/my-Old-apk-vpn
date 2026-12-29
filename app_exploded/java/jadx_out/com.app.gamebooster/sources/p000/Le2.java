package p000;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.ironsource.mediationsdk.C5166j;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Le2 {

    /* renamed from: a */
    public final String f8798a;

    /* renamed from: b */
    public final EnumC0781a f8799b;

    /* renamed from: c */
    public final String f8800c;

    /* renamed from: d */
    public final EnumC0782b f8801d;

    /* renamed from: e */
    public final Object f8802e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: Le2$a */
    public static final class EnumC0781a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC0781a[] $VALUES;
        public static final EnumC0781a CUSTOM;
        public static final a Companion;
        public static final EnumC0781a SESSION_TIME;
        public static final EnumC0781a TIME_SINCE_LAST_IN_APP;
        public static final EnumC0781a UNKNOWN;
        private final String value;

        /* renamed from: Le2$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        static {
            EnumC0781a enumC0781a = new EnumC0781a("TIME_SINCE_LAST_IN_APP", 0, "min_time_since");
            TIME_SINCE_LAST_IN_APP = enumC0781a;
            EnumC0781a enumC0781a2 = new EnumC0781a("SESSION_TIME", 1, "session_time");
            SESSION_TIME = enumC0781a2;
            EnumC0781a enumC0781a3 = new EnumC0781a(C5166j.f36417f, 2, AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM);
            CUSTOM = enumC0781a3;
            EnumC0781a enumC0781a4 = new EnumC0781a("UNKNOWN", 3, "unknown");
            UNKNOWN = enumC0781a4;
            EnumC0781a[] enumC0781aArr = {enumC0781a, enumC0781a2, enumC0781a3, enumC0781a4};
            $VALUES = enumC0781aArr;
            $ENTRIES = LV1.m4405s(enumC0781aArr);
            Companion = new a(null);
        }

        private EnumC0781a(String str, int i, String str2) {
            this.value = str2;
        }

        public static EnumC0781a valueOf(String str) {
            return (EnumC0781a) Enum.valueOf(EnumC0781a.class, str);
        }

        public static EnumC0781a[] values() {
            return (EnumC0781a[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: Le2$b */
    public static final class EnumC0782b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC0782b[] $VALUES;
        public static final EnumC0782b CONTAINS;
        public static final a Companion;
        public static final EnumC0782b EQUAL_TO;
        public static final EnumC0782b EXISTS;
        public static final EnumC0782b GREATER_THAN;
        public static final EnumC0782b GREATER_THAN_OR_EQUAL_TO;
        public static final EnumC0782b LESS_THAN;
        public static final EnumC0782b LESS_THAN_OR_EQUAL_TO;
        public static final EnumC0782b NOT_EQUAL_TO;
        public static final EnumC0782b NOT_EXISTS;
        private final String text;

        /* renamed from: Le2$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        static {
            EnumC0782b enumC0782b = new EnumC0782b("GREATER_THAN", 0, "greater");
            GREATER_THAN = enumC0782b;
            EnumC0782b enumC0782b2 = new EnumC0782b("LESS_THAN", 1, "less");
            LESS_THAN = enumC0782b2;
            EnumC0782b enumC0782b3 = new EnumC0782b("EQUAL_TO", 2, "equal");
            EQUAL_TO = enumC0782b3;
            EnumC0782b enumC0782b4 = new EnumC0782b("NOT_EQUAL_TO", 3, "not_equal");
            NOT_EQUAL_TO = enumC0782b4;
            EnumC0782b enumC0782b5 = new EnumC0782b("LESS_THAN_OR_EQUAL_TO", 4, "less_or_equal");
            LESS_THAN_OR_EQUAL_TO = enumC0782b5;
            EnumC0782b enumC0782b6 = new EnumC0782b("GREATER_THAN_OR_EQUAL_TO", 5, "greater_or_equal");
            GREATER_THAN_OR_EQUAL_TO = enumC0782b6;
            EnumC0782b enumC0782b7 = new EnumC0782b("EXISTS", 6, "exists");
            EXISTS = enumC0782b7;
            EnumC0782b enumC0782b8 = new EnumC0782b("NOT_EXISTS", 7, "not_exists");
            NOT_EXISTS = enumC0782b8;
            EnumC0782b enumC0782b9 = new EnumC0782b("CONTAINS", 8, "in");
            CONTAINS = enumC0782b9;
            EnumC0782b[] enumC0782bArr = {enumC0782b, enumC0782b2, enumC0782b3, enumC0782b4, enumC0782b5, enumC0782b6, enumC0782b7, enumC0782b8, enumC0782b9};
            $VALUES = enumC0782bArr;
            $ENTRIES = LV1.m4405s(enumC0782bArr);
            Companion = new a(null);
        }

        private EnumC0782b(String str, int i, String str2) {
            this.text = str2;
        }

        public static EnumC0782b valueOf(String str) {
            return (EnumC0782b) Enum.valueOf(EnumC0782b.class, str);
        }

        public static EnumC0782b[] values() {
            return (EnumC0782b[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.text;
        }
    }

    public Le2(JSONObject jSONObject) {
        EnumC0781a enumC0781a;
        EnumC0782b enumC0782b;
        AbstractC10379bz0.m10865q(jSONObject, "json");
        String string = jSONObject.getString("id");
        AbstractC10379bz0.m10864p(string, "getString(...)");
        this.f8798a = string;
        EnumC0781a.a aVar = EnumC0781a.Companion;
        String string2 = jSONObject.getString("kind");
        aVar.getClass();
        EnumC0781a[] values = EnumC0781a.values();
        int length = values.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                enumC0781a = EnumC0781a.UNKNOWN;
                break;
            }
            enumC0781a = values[i2];
            if (E12.m1726m0(enumC0781a.value, string2, true)) {
                break;
            } else {
                i2++;
            }
        }
        this.f8799b = enumC0781a;
        this.f8800c = jSONObject.optString("property", null);
        EnumC0782b.a aVar2 = EnumC0782b.Companion;
        String string3 = jSONObject.getString("operator");
        aVar2.getClass();
        EnumC0782b[] values2 = EnumC0782b.values();
        int length2 = values2.length;
        while (true) {
            if (i >= length2) {
                enumC0782b = EnumC0782b.EQUAL_TO;
                break;
            }
            enumC0782b = values2[i];
            if (E12.m1726m0(enumC0782b.text, string3, true)) {
                break;
            } else {
                i++;
            }
        }
        this.f8801d = enumC0782b;
        this.f8802e = jSONObject.opt("value");
    }

    public final String toString() {
        return "Trigger{triggerId='" + this.f8798a + "', kind=" + this.f8799b + ", property='" + this.f8800c + "', operatorType=" + this.f8801d + ", value=" + this.f8802e + '}';
    }
}
