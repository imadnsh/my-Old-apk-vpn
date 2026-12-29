package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: qk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7977qk implements ObjectEncoder {

    /* renamed from: a */
    public static final C7977qk f55733a = new C7977qk();

    /* renamed from: b */
    public static final FieldDescriptor f55734b = FieldDescriptor.m16548of("requestTimeMs");

    /* renamed from: c */
    public static final FieldDescriptor f55735c = FieldDescriptor.m16548of("requestUptimeMs");

    /* renamed from: d */
    public static final FieldDescriptor f55736d = FieldDescriptor.m16548of("clientInfo");

    /* renamed from: e */
    public static final FieldDescriptor f55737e = FieldDescriptor.m16548of("logSource");

    /* renamed from: f */
    public static final FieldDescriptor f55738f = FieldDescriptor.m16548of("logSourceName");

    /* renamed from: g */
    public static final FieldDescriptor f55739g = FieldDescriptor.m16548of("logEvent");

    /* renamed from: h */
    public static final FieldDescriptor f55740h = FieldDescriptor.m16548of("qosTier");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        C1121Qk c1121Qk = (C1121Qk) ((AbstractC11593jS0) obj);
        objectEncoderContext2.add(f55734b, c1121Qk.f12636a);
        objectEncoderContext2.add(f55735c, c1121Qk.f12637b);
        objectEncoderContext2.add(f55736d, c1121Qk.f12638c);
        objectEncoderContext2.add(f55737e, c1121Qk.f12639d);
        objectEncoderContext2.add(f55738f, c1121Qk.f12640e);
        objectEncoderContext2.add(f55739g, c1121Qk.f12641f);
        objectEncoderContext2.add(f55740h, EnumC9237Kv1.f8278a);
    }
}
