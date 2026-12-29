.class public abstract LV71;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lr81;->a:[Lr81;

    const-string v0, "Unknown"

    sput-object v0, LV71;->a:Ljava/lang/String;

    return-void
.end method

.method public static a(I)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x1

    if-eq p0, v0, :cond_3

    const/4 v0, 0x2

    if-eq p0, v0, :cond_3

    const/16 v0, 0xd

    if-eq p0, v0, :cond_2

    const/16 v0, 0xf

    if-eq p0, v0, :cond_1

    const/16 v0, 0x14

    if-eq p0, v0, :cond_0

    packed-switch p0, :pswitch_data_0

    sget-object p0, Lr81;->a:[Lr81;

    const-string p0, "Unknown"

    return-object p0

    :cond_0
    sget-object p0, Lr81;->a:[Lr81;

    const-string p0, "5G"

    return-object p0

    :cond_1
    :pswitch_0
    sget-object p0, Lr81;->a:[Lr81;

    const-string p0, "3G"

    return-object p0

    :cond_2
    sget-object p0, Lr81;->a:[Lr81;

    const-string p0, "4G"

    return-object p0

    :cond_3
    sget-object p0, Lr81;->a:[Lr81;

    const-string p0, "2G"

    return-object p0

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
