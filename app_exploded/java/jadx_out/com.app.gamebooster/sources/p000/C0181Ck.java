package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Ck */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0181Ck implements ObjectEncoder {

    /* renamed from: a */
    public static final C0181Ck f2176a = new C0181Ck();

    /* renamed from: b */
    public static final FieldDescriptor f2177b = AbstractC8323vk.m35195f(1, FieldDescriptor.builder("startMs"));

    /* renamed from: c */
    public static final FieldDescriptor f2178c = AbstractC8323vk.m35195f(2, FieldDescriptor.builder("endMs"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C8981Gb2 c8981Gb2 = (C8981Gb2) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f2177b, c8981Gb2.f5127a);
        objectEncoderContext2.add(f2178c, c8981Gb2.f5128b);
    }
}
