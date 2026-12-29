package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: zk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8589zk implements ObjectEncoder {

    /* renamed from: a */
    public static final C8589zk f61982a = new C8589zk();

    /* renamed from: b */
    public static final FieldDescriptor f61983b = AbstractC8323vk.m35195f(1, FieldDescriptor.builder("logSource"));

    /* renamed from: c */
    public static final FieldDescriptor f61984c = AbstractC8323vk.m35195f(2, FieldDescriptor.builder("logEventDropped"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C11919lS0 c11919lS0 = (C11919lS0) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f61983b, c11919lS0.f51580a);
        objectEncoderContext2.add(f61984c, c11919lS0.f51581b);
    }
}
