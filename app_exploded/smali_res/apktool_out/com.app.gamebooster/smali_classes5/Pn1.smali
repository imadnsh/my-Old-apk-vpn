.class public final LPn1;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ADVERTISING_ID_FIELD_NUMBER:I = 0x1

.field public static final APPSET_ID_FIELD_NUMBER:I = 0x5

.field private static final DEFAULT_INSTANCE:LPn1;

.field public static final FID_FIELD_NUMBER:I = 0x4

.field public static final OPEN_ADVERTISING_TRACKING_ID_FIELD_NUMBER:I = 0x3

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final VENDOR_ID_FIELD_NUMBER:I = 0x2


# instance fields
.field private advertisingId_:Lus;

.field private appsetId_:Ljava/lang/String;

.field private bitField0_:I

.field private fid_:Ljava/lang/String;

.field private openAdvertisingTrackingId_:Lus;

.field private vendorId_:Lus;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LPn1;

    invoke-direct {v0}, LPn1;-><init>()V

    sput-object v0, LPn1;->DEFAULT_INSTANCE:LPn1;

    const-class v1, LPn1;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, LPn1;->advertisingId_:Lus;

    iput-object v0, p0, LPn1;->vendorId_:Lus;

    iput-object v0, p0, LPn1;->openAdvertisingTrackingId_:Lus;

    const-string v0, ""

    iput-object v0, p0, LPn1;->fid_:Ljava/lang/String;

    iput-object v0, p0, LPn1;->appsetId_:Ljava/lang/String;

    return-void
.end method

.method public static e(LPn1;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LPn1;->advertisingId_:Lus;

    return-void
.end method

.method public static f(LPn1;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LPn1;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, LPn1;->bitField0_:I

    iput-object p1, p0, LPn1;->appsetId_:Ljava/lang/String;

    return-void
.end method

.method public static g(LPn1;Lus;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LPn1;->openAdvertisingTrackingId_:Lus;

    return-void
.end method

.method public static h(LPn1;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LPn1;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LPn1;->bitField0_:I

    iput-object p1, p0, LPn1;->fid_:Ljava/lang/String;

    return-void
.end method

.method public static k()LOn1;
    .locals 1

    sget-object v0, LPn1;->DEFAULT_INSTANCE:LPn1;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LOn1;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LPn1;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LPn1;

    monitor-enter p2

    :try_start_0
    sget-object p1, LPn1;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LPn1;->PARSER:LWl1;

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
    sget-object p1, LPn1;->DEFAULT_INSTANCE:LPn1;

    return-object p1

    :pswitch_2
    new-instance p1, LOn1;

    sget-object p2, LPn1;->DEFAULT_INSTANCE:LPn1;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LPn1;

    invoke-direct {p1}, LPn1;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "advertisingId_"

    const-string v2, "vendorId_"

    const-string v3, "openAdvertisingTrackingId_"

    const-string v4, "fid_"

    const-string v5, "appsetId_"

    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\n\u0002\n\u0003\n\u0004\u1208\u0000\u0005\u1208\u0001"

    sget-object p3, LPn1;->DEFAULT_INSTANCE:LPn1;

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

.method public final i()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LPn1;->appsetId_:Ljava/lang/String;

    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LPn1;->fid_:Ljava/lang/String;

    return-object v0
.end method
