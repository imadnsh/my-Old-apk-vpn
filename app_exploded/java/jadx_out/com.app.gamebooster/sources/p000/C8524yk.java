package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: yk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8524yk implements ObjectEncoder {

    /* renamed from: a */
    public static final C8524yk f61349a = new C8524yk();

    /* renamed from: b */
    public static final FieldDescriptor f61350b = AbstractC8323vk.m35195f(1, FieldDescriptor.builder("eventsDroppedCount"));

    /* renamed from: c */
    public static final FieldDescriptor f61351c = AbstractC8323vk.m35195f(3, FieldDescriptor.builder("reason"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        WR0 wr0 = (WR0) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f61350b, wr0.f16944a);
        objectEncoderContext2.add(f61351c, wr0.f16945b);
    }
}
