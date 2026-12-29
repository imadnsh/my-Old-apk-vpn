.class public final Lkj2;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_DATA_REFRESH_REQUEST_FIELD_NUMBER:I = 0x9

.field public static final AD_PLAYER_CONFIG_REQUEST_FIELD_NUMBER:I = 0x6

.field public static final AD_REQUEST_FIELD_NUMBER:I = 0x3

.field public static final AD_REVENUE_EVENT_REQUEST_FIELD_NUMBER:I = 0xd

.field public static final AD_VIEWER_REQUEST_FIELD_NUMBER:I = 0x11

.field public static final AUDIENCE_MANAGEMENT_REQUEST_FIELD_NUMBER:I = 0xc

.field private static final DEFAULT_INSTANCE:Lkj2;

.field public static final DIAGNOSTIC_EVENT_REQUEST_FIELD_NUMBER:I = 0x5

.field public static final GET_TOKEN_EVENT_REQUEST_FIELD_NUMBER:I = 0x7

.field public static final INITIALIZATION_COMPLETED_EVENT_REQUEST_FIELD_NUMBER:I = 0xa

.field public static final INITIALIZATION_REQUEST_FIELD_NUMBER:I = 0x2

.field public static final LIFECYCLE_EVENT_REQUEST_FIELD_NUMBER:I = 0xf

.field public static final MONITORING_EVENT_REQUEST_FIELD_NUMBER:I = 0xe

.field public static final OPERATIVE_EVENT_FIELD_NUMBER:I = 0x4

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PRIVACY_UPDATE_REQUEST_FIELD_NUMBER:I = 0x8

.field public static final REWARDED_OFFERS_REQUEST_FIELD_NUMBER:I = 0x10

.field public static final TRANSACTION_EVENT_REQUEST_FIELD_NUMBER:I = 0xb


# instance fields
.field private valueCase_:I

.field private value_:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lkj2;

    invoke-direct {v0}, Lkj2;-><init>()V

    sput-object v0, Lkj2;->DEFAULT_INSTANCE:Lkj2;

    const-class v1, Lkj2;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static e(Lkj2;Ly5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/16 p1, 0xd

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static f(Lkj2;LSN0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/16 p1, 0xf

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static g(Lkj2;LM5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/16 p1, 0x11

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static h(Lkj2;LYv0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/4 p1, 0x2

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static i(Lkj2;Lo5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/4 p1, 0x3

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static j(Lkj2;Lsg1;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/4 p1, 0x4

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static k(Lkj2;LpT;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/4 p1, 0x5

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static l(Lkj2;Li5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/4 p1, 0x6

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static m(Lkj2;Lhs1;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/16 p1, 0x8

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static n(Lkj2;La5;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/16 p1, 0x9

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static o(Lkj2;LPv0;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/16 p1, 0xa

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static p(Lkj2;Lqd2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lkj2;->value_:Ljava/lang/Object;

    const/16 p1, 0xb

    iput p1, p0, Lkj2;->valueCase_:I

    return-void
.end method

.method public static q()Lkj2;
    .locals 1

    sget-object v0, Lkj2;->DEFAULT_INSTANCE:Lkj2;

    return-object v0
.end method

.method public static u()Ljj2;
    .locals 1

    sget-object v0, Lkj2;->DEFAULT_INSTANCE:Lkj2;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Ljj2;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, Lkj2;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, Lkj2;

    monitor-enter v1

    :try_start_0
    sget-object v0, Lkj2;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lkj2;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    return-object v0

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    return-object v0

    :pswitch_1
    sget-object v0, Lkj2;->DEFAULT_INSTANCE:Lkj2;

    return-object v0

    :pswitch_2
    new-instance v0, Ljj2;

    sget-object v1, Lkj2;->DEFAULT_INSTANCE:Lkj2;

    invoke-direct {v0, v1}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object v0

    :pswitch_3
    new-instance v0, Lkj2;

    invoke-direct {v0}, Lkj2;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "value_"

    const-string v3, "valueCase_"

    const-class v4, LYv0;

    const-class v5, Lo5;

    const-class v6, Lsg1;

    const-class v7, LpT;

    const-class v8, Li5;

    const-class v9, Log0;

    const-class v10, Lhs1;

    const-class v11, La5;

    const-class v12, LPv0;

    const-class v13, Lqd2;

    const-class v14, Lvj;

    const-class v15, Ly5;

    const-class v16, LK11;

    const-class v17, LSN0;

    const-class v18, LRI1;

    const-class v19, LM5;

    filled-new-array/range {v2 .. v19}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "\u0000\u0010\u0001\u0000\u0002\u0011\u0010\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\u0008<\u0000\t<\u0000\n<\u0000\u000b<\u0000\u000c<\u0000\r<\u0000\u000e<\u0000\u000f<\u0000\u0010<\u0000\u0011<\u0000"

    sget-object v2, Lkj2;->DEFAULT_INSTANCE:Lkj2;

    invoke-static {v2, v1, v0}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_5
    const/4 v0, 0x0

    return-object v0

    :pswitch_6
    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    return-object v0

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

.method public final r()LpT;
    .locals 2

    iget v0, p0, Lkj2;->valueCase_:I

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lkj2;->value_:Ljava/lang/Object;

    check-cast v0, LpT;

    return-object v0

    :cond_0
    invoke-static {}, LpT;->h()LpT;

    move-result-object v0

    return-object v0
.end method

.method public final s()Z
    .locals 2

    iget v0, p0, Lkj2;->valueCase_:I

    const/4 v1, 0x5

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final t()Z
    .locals 2

    iget v0, p0, Lkj2;->valueCase_:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
