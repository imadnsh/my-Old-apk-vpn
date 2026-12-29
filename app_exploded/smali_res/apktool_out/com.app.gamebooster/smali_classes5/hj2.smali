.class public final Lhj2;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final CUSTOM_MEDIATION_NAME_FIELD_NUMBER:I = 0xb

.field private static final DEFAULT_INSTANCE:Lhj2;

.field public static final DEVICE_MAKE_FIELD_NUMBER:I = 0x1

.field public static final DEVICE_MODEL_FIELD_NUMBER:I = 0x2

.field public static final GAME_ID_FIELD_NUMBER:I = 0x8

.field public static final IDFI_FIELD_NUMBER:I = 0x4

.field public static final MEDIATION_PROVIDER_FIELD_NUMBER:I = 0xa

.field public static final MEDIATION_VERSION_FIELD_NUMBER:I = 0xc

.field public static final OS_VERSION_FIELD_NUMBER:I = 0x3

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PLATFORM_FIELD_NUMBER:I = 0x9

.field public static final SDK_VERSION_FIELD_NUMBER:I = 0x5

.field public static final SDK_VERSION_NAME_FIELD_NUMBER:I = 0x7

.field public static final SESSION_ID_FIELD_NUMBER:I = 0xd


# instance fields
.field private bitField0_:I

.field private customMediationName_:Ljava/lang/String;

.field private deviceMake_:Ljava/lang/String;

.field private deviceModel_:Ljava/lang/String;

.field private gameId_:Ljava/lang/String;

.field private idfi_:Ljava/lang/String;

.field private mediationProvider_:I

.field private mediationVersion_:Ljava/lang/String;

.field private osVersion_:Ljava/lang/String;

.field private platform_:I

.field private sdkVersionName_:Ljava/lang/String;

.field private sdkVersion_:I

.field private sessionId_:Lus;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lhj2;

    invoke-direct {v0}, Lhj2;-><init>()V

    sput-object v0, Lhj2;->DEFAULT_INSTANCE:Lhj2;

    const-class v1, Lhj2;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lhj2;->deviceMake_:Ljava/lang/String;

    iput-object v0, p0, Lhj2;->deviceModel_:Ljava/lang/String;

    iput-object v0, p0, Lhj2;->osVersion_:Ljava/lang/String;

    iput-object v0, p0, Lhj2;->idfi_:Ljava/lang/String;

    iput-object v0, p0, Lhj2;->sdkVersionName_:Ljava/lang/String;

    iput-object v0, p0, Lhj2;->gameId_:Ljava/lang/String;

    iput-object v0, p0, Lhj2;->customMediationName_:Ljava/lang/String;

    iput-object v0, p0, Lhj2;->mediationVersion_:Ljava/lang/String;

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Lhj2;->sessionId_:Lus;

    return-void
.end method

.method public static e(Lhj2;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lhj2;->deviceMake_:Ljava/lang/String;

    return-void
.end method

.method public static f(Lhj2;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lhj2;->idfi_:Ljava/lang/String;

    return-void
.end method

.method public static g(Lhj2;)V
    .locals 1

    const v0, 0xa4d8

    iput v0, p0, Lhj2;->sdkVersion_:I

    return-void
.end method

.method public static h(Lhj2;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "4.22.0"

    iput-object v0, p0, Lhj2;->sdkVersionName_:Ljava/lang/String;

    return-void
.end method

.method public static i(Lhj2;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lhj2;->gameId_:Ljava/lang/String;

    return-void
.end method

.method public static j(Lhj2;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LVx;->b:LVx;

    invoke-virtual {v0}, LVx;->getNumber()I

    move-result v0

    iput v0, p0, Lhj2;->platform_:I

    return-void
.end method

.method public static k(Lhj2;LUx;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LUx;->getNumber()I

    move-result p1

    iput p1, p0, Lhj2;->mediationProvider_:I

    return-void
.end method

.method public static l(Lhj2;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lhj2;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lhj2;->bitField0_:I

    iput-object p1, p0, Lhj2;->customMediationName_:Ljava/lang/String;

    return-void
.end method

.method public static m(Lhj2;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lhj2;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lhj2;->bitField0_:I

    iput-object p1, p0, Lhj2;->mediationVersion_:Ljava/lang/String;

    return-void
.end method

.method public static n(Lhj2;Lus;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lhj2;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lhj2;->bitField0_:I

    iput-object p1, p0, Lhj2;->sessionId_:Lus;

    return-void
.end method

.method public static o(Lhj2;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lhj2;->deviceModel_:Ljava/lang/String;

    return-void
.end method

.method public static p(Lhj2;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lhj2;->osVersion_:Ljava/lang/String;

    return-void
.end method

.method public static r()Lgj2;
    .locals 1

    sget-object v0, Lhj2;->DEFAULT_INSTANCE:Lhj2;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lgj2;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lhj2;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class v1, Lhj2;

    monitor-enter v1

    :try_start_0
    sget-object p1, Lhj2;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lhj2;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    return-object p1

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    return-object p1

    :pswitch_1
    sget-object p1, Lhj2;->DEFAULT_INSTANCE:Lhj2;

    return-object p1

    :pswitch_2
    new-instance p1, Lgj2;

    sget-object v0, Lhj2;->DEFAULT_INSTANCE:Lhj2;

    invoke-direct {p1, v0}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lhj2;

    invoke-direct {p1}, Lhj2;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "deviceMake_"

    const-string v2, "deviceModel_"

    const-string v3, "osVersion_"

    const-string v4, "idfi_"

    const-string v5, "sdkVersion_"

    const-string v6, "sdkVersionName_"

    const-string v7, "gameId_"

    const-string v8, "platform_"

    const-string v9, "mediationProvider_"

    const-string v10, "customMediationName_"

    const-string v11, "mediationVersion_"

    const-string v12, "sessionId_"

    filled-new-array/range {v0 .. v12}, [Ljava/lang/Object;

    move-result-object p1

    const-string v0, "\u0000\u000c\u0000\u0001\u0001\r\u000c\u0000\u0000\u0000\u0001\u0208\u0002\u0208\u0003\u0208\u0004\u0208\u0005\u000b\u0007\u0208\u0008\u0208\t\u000c\n\u000c\u000b\u1208\u0000\u000c\u1208\u0001\r\u100a\u0002"

    sget-object v1, Lhj2;->DEFAULT_INSTANCE:Lhj2;

    invoke-static {v1, v0, p1}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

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

.method public final q()LUx;
    .locals 1

    iget v0, p0, Lhj2;->mediationProvider_:I

    invoke-static {v0}, LUx;->a(I)LUx;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, LUx;->g:LUx;

    :cond_0
    return-object v0
.end method
