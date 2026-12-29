package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Bk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0114Bk implements ObjectEncoder {

    /* renamed from: a */
    public static final C0114Bk f1257a = new C0114Bk();

    /* renamed from: b */
    public static final FieldDescriptor f1258b = AbstractC8323vk.m35195f(1, FieldDescriptor.builder("currentCacheSizeBytes"));

    /* renamed from: c */
    public static final FieldDescriptor f1259c = AbstractC8323vk.m35195f(2, FieldDescriptor.builder("maxCacheSizeBytes"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        W02 w02 = (W02) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f1258b, w02.f16641a);
        objectEncoderContext2.add(f1259c, w02.f16642b);
    }
}
