package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: pk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7909pk implements ObjectEncoder {

    /* renamed from: a */
    public static final C7909pk f55008a = new C7909pk();

    /* renamed from: b */
    public static final FieldDescriptor f55009b = FieldDescriptor.m16548of("eventTimeMs");

    /* renamed from: c */
    public static final FieldDescriptor f55010c = FieldDescriptor.m16548of("eventCode");

    /* renamed from: d */
    public static final FieldDescriptor f55011d = FieldDescriptor.m16548of("eventUptimeMs");

    /* renamed from: e */
    public static final FieldDescriptor f55012e = FieldDescriptor.m16548of("sourceExtension");

    /* renamed from: f */
    public static final FieldDescriptor f55013f = FieldDescriptor.m16548of("sourceExtensionJsonProto3");

    /* renamed from: g */
    public static final FieldDescriptor f55014g = FieldDescriptor.m16548of("timezoneOffsetSeconds");

    /* renamed from: h */
    public static final FieldDescriptor f55015h = FieldDescriptor.m16548of("networkConnectionInfo");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        C1050Pk c1050Pk = (C1050Pk) ((UR0) obj);
        objectEncoderContext2.add(f55009b, c1050Pk.f11815a);
        objectEncoderContext2.add(f55010c, c1050Pk.f11816b);
        objectEncoderContext2.add(f55011d, c1050Pk.f11817c);
        objectEncoderContext2.add(f55012e, c1050Pk.f11818d);
        objectEncoderContext2.add(f55013f, c1050Pk.f11819e);
        objectEncoderContext2.add(f55014g, c1050Pk.f11820f);
        objectEncoderContext2.add(f55015h, c1050Pk.f11821g);
    }
}
