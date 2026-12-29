.class public final LM71;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final BLUETOOTH_FIELD_NUMBER:I = 0x1

.field public static final CELLULAR_FIELD_NUMBER:I = 0x2

.field private static final DEFAULT_INSTANCE:LM71;

.field public static final ETHERNET_FIELD_NUMBER:I = 0x3

.field public static final LOWPAN_FIELD_NUMBER:I = 0x4

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SATELLITE_FIELD_NUMBER:I = 0x5

.field public static final THREAD_FIELD_NUMBER:I = 0x6

.field public static final USB_FIELD_NUMBER:I = 0x7

.field public static final VPN_FIELD_NUMBER:I = 0x8

.field public static final WIFI_AWARE_FIELD_NUMBER:I = 0xa

.field public static final WIFI_FIELD_NUMBER:I = 0x9


# instance fields
.field private bitField0_:I

.field private bluetooth_:Z

.field private cellular_:Z

.field private ethernet_:Z

.field private lowpan_:Z

.field private satellite_:Z

.field private thread_:Z

.field private usb_:Z

.field private vpn_:Z

.field private wifiAware_:Z

.field private wifi_:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LM71;

    invoke-direct {v0}, Lcom/google/protobuf/e;-><init>()V

    sput-object v0, LM71;->DEFAULT_INSTANCE:LM71;

    const-class v1, LM71;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public static e(LM71;Z)V
    .locals 1

    iget v0, p0, LM71;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LM71;->bitField0_:I

    iput-boolean p1, p0, LM71;->bluetooth_:Z

    return-void
.end method

.method public static f(LM71;Z)V
    .locals 1

    iget v0, p0, LM71;->bitField0_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, LM71;->bitField0_:I

    iput-boolean p1, p0, LM71;->vpn_:Z

    return-void
.end method

.method public static g(LM71;Z)V
    .locals 1

    iget v0, p0, LM71;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, LM71;->bitField0_:I

    iput-boolean p1, p0, LM71;->wifi_:Z

    return-void
.end method

.method public static h(LM71;Z)V
    .locals 1

    iget v0, p0, LM71;->bitField0_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, LM71;->bitField0_:I

    iput-boolean p1, p0, LM71;->wifiAware_:Z

    return-void
.end method

.method public static i(LM71;Z)V
    .locals 1

    iget v0, p0, LM71;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, LM71;->bitField0_:I

    iput-boolean p1, p0, LM71;->cellular_:Z

    return-void
.end method

.method public static j(LM71;Z)V
    .locals 1

    iget v0, p0, LM71;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, LM71;->bitField0_:I

    iput-boolean p1, p0, LM71;->ethernet_:Z

    return-void
.end method

.method public static k(LM71;Z)V
    .locals 1

    iget v0, p0, LM71;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, LM71;->bitField0_:I

    iput-boolean p1, p0, LM71;->lowpan_:Z

    return-void
.end method

.method public static l()LL71;
    .locals 1

    sget-object v0, LM71;->DEFAULT_INSTANCE:LM71;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LL71;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LM71;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LM71;

    monitor-enter p2

    :try_start_0
    sget-object p1, LM71;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LM71;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p2

    return-object p1

    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, LM71;->DEFAULT_INSTANCE:LM71;

    return-object p1

    :pswitch_2
    new-instance p1, LL71;

    sget-object p2, LM71;->DEFAULT_INSTANCE:LM71;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LM71;

    invoke-direct {p1}, Lcom/google/protobuf/e;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "bluetooth_"

    const-string v2, "cellular_"

    const-string v3, "ethernet_"

    const-string v4, "lowpan_"

    const-string v5, "satellite_"

    const-string v6, "thread_"

    const-string v7, "usb_"

    const-string v8, "vpn_"

    const-string v9, "wifi_"

    const-string v10, "wifiAware_"

    filled-new-array/range {v0 .. v10}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001\u1007\u0000\u0002\u1007\u0001\u0003\u1007\u0002\u0004\u1007\u0003\u0005\u1007\u0004\u0006\u1007\u0005\u0007\u1007\u0006\u0008\u1007\u0007\t\u1007\u0008\n\u1007\t"

    sget-object p3, LM71;->DEFAULT_INSTANCE:LM71;

    invoke-static {p3, p2, p1}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_5
    const/4 p1, 0x0

    return-object p1

    :pswitch_6
    const/4 p1, 0x1

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
