.class public final Lz02;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final BROWSER_FIELD_NUMBER:I = 0x1

.field public static final BROWSER_VERSION_FIELD_NUMBER:I = 0x2

.field private static final DEFAULT_INSTANCE:Lz02;

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final USER_AGENT_DATA_MOBILE_FIELD_NUMBER:I = 0x4

.field public static final USER_AGENT_DATA_PLATFORM_FIELD_NUMBER:I = 0x3

.field public static final WEBGL_RENDERER_FIELD_NUMBER:I = 0x6

.field public static final WEBGL_VENDOR_FIELD_NUMBER:I = 0x5


# instance fields
.field private bitField0_:I

.field private browserVersion_:Ljava/lang/String;

.field private browser_:Ljava/lang/String;

.field private userAgentDataMobile_:Z

.field private userAgentDataPlatform_:Ljava/lang/String;

.field private webglRenderer_:Ljava/lang/String;

.field private webglVendor_:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lz02;

    invoke-direct {v0}, Lz02;-><init>()V

    sput-object v0, Lz02;->DEFAULT_INSTANCE:Lz02;

    const-class v1, Lz02;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lz02;->browser_:Ljava/lang/String;

    iput-object v0, p0, Lz02;->browserVersion_:Ljava/lang/String;

    iput-object v0, p0, Lz02;->userAgentDataPlatform_:Ljava/lang/String;

    iput-object v0, p0, Lz02;->webglVendor_:Ljava/lang/String;

    iput-object v0, p0, Lz02;->webglRenderer_:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lz02;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lz02;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lz02;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lz02;->PARSER:LWl1;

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
    sget-object p1, Lz02;->DEFAULT_INSTANCE:Lz02;

    return-object p1

    :pswitch_2
    new-instance p1, Lb5;

    sget-object p2, Lz02;->DEFAULT_INSTANCE:Lz02;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lz02;

    invoke-direct {p1}, Lz02;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "browser_"

    const-string v2, "browserVersion_"

    const-string v3, "userAgentDataPlatform_"

    const-string v4, "userAgentDataMobile_"

    const-string v5, "webglVendor_"

    const-string v6, "webglRenderer_"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u1208\u0000\u0002\u1208\u0001\u0003\u1208\u0002\u0004\u1007\u0003\u0005\u1208\u0004\u0006\u1208\u0005"

    sget-object p3, Lz02;->DEFAULT_INSTANCE:Lz02;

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
