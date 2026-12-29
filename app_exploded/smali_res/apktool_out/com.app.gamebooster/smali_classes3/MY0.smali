.class public final LMY0;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ADAPTER_VERSION_FIELD_NUMBER:I = 0x4

.field public static final CUSTOM_NAME_FIELD_NUMBER:I = 0x2

.field private static final DEFAULT_INSTANCE:LMY0;

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PROVIDER_FIELD_NUMBER:I = 0x1

.field public static final VERSION_FIELD_NUMBER:I = 0x3


# instance fields
.field private adapterVersion_:Ljava/lang/String;

.field private bitField0_:I

.field private customName_:Ljava/lang/String;

.field private provider_:I

.field private version_:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LMY0;

    invoke-direct {v0}, LMY0;-><init>()V

    sput-object v0, LMY0;->DEFAULT_INSTANCE:LMY0;

    const-class v1, LMY0;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, LMY0;->customName_:Ljava/lang/String;

    iput-object v0, p0, LMY0;->version_:Ljava/lang/String;

    iput-object v0, p0, LMY0;->adapterVersion_:Ljava/lang/String;

    return-void
.end method

.method public static e(LMY0;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LMY0;->bitField0_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, LMY0;->bitField0_:I

    iput-object p1, p0, LMY0;->adapterVersion_:Ljava/lang/String;

    return-void
.end method

.method public static f(LMY0;LUx;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LUx;->getNumber()I

    move-result p1

    iput p1, p0, LMY0;->provider_:I

    return-void
.end method

.method public static g(LMY0;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LMY0;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, LMY0;->bitField0_:I

    iput-object p1, p0, LMY0;->customName_:Ljava/lang/String;

    return-void
.end method

.method public static h(LMY0;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, LMY0;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, LMY0;->bitField0_:I

    iput-object p1, p0, LMY0;->version_:Ljava/lang/String;

    return-void
.end method

.method public static i()LLY0;
    .locals 1

    sget-object v0, LMY0;->DEFAULT_INSTANCE:LMY0;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, LLY0;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LMY0;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LMY0;

    monitor-enter p2

    :try_start_0
    sget-object p1, LMY0;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LMY0;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception p1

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
    sget-object p1, LMY0;->DEFAULT_INSTANCE:LMY0;

    return-object p1

    :pswitch_2
    new-instance p1, LLY0;

    sget-object p2, LMY0;->DEFAULT_INSTANCE:LMY0;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LMY0;

    invoke-direct {p1}, LMY0;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "bitField0_"

    const-string p2, "provider_"

    const-string p3, "customName_"

    const-string v0, "version_"

    const-string v1, "adapterVersion_"

    filled-new-array {p1, p2, p3, v0, v1}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000c\u0002\u1208\u0000\u0003\u1208\u0001\u0004\u1208\u0002"

    sget-object p3, LMY0;->DEFAULT_INSTANCE:LMY0;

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

    nop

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
