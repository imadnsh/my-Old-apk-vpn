package p000;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: wk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8387wk implements ObjectEncoder {

    /* renamed from: a */
    public static final C8387wk f59912a = new C8387wk();

    /* renamed from: b */
    public static final FieldDescriptor f59913b = AbstractC8323vk.m35195f(1, FieldDescriptor.builder("window"));

    /* renamed from: c */
    public static final FieldDescriptor f59914c = AbstractC8323vk.m35195f(2, FieldDescriptor.builder("logSourceMetrics"));

    /* renamed from: d */
    public static final FieldDescriptor f59915d = AbstractC8323vk.m35195f(3, FieldDescriptor.builder("globalMetrics"));

    /* renamed from: e */
    public static final FieldDescriptor f59916e = AbstractC8323vk.m35195f(4, FieldDescriptor.builder("appNamespace"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C1522Wx c1522Wx = (C1522Wx) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f59913b, c1522Wx.f17315a);
        objectEncoderContext2.add(f59914c, c1522Wx.f17316b);
        objectEncoderContext2.add(f59915d, c1522Wx.f17317c);
        objectEncoderContext2.add(f59916e, c1522Wx.f17318d);
    }
}
