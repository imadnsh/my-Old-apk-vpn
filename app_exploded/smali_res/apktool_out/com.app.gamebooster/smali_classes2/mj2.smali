.class public final Lmj2;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final APP_START_TIME_FIELD_NUMBER:I = 0x8

.field public static final CURRENT_STATE_FIELD_NUMBER:I = 0x6

.field private static final DEFAULT_INSTANCE:Lmj2;

.field public static final DEVELOPER_CONSENT_FIELD_NUMBER:I = 0x4

.field public static final LIMITED_SESSION_TOKEN_FIELD_NUMBER:I = 0xa

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PII_FIELD_NUMBER:I = 0x3

.field public static final SDK_START_TIME_FIELD_NUMBER:I = 0x9

.field public static final SESSION_TOKEN_FIELD_NUMBER:I = 0x1

.field public static final TEST_DATA_FIELD_NUMBER:I = 0x7

.field public static final TIMESTAMPS_FIELD_NUMBER:I = 0x2

.field public static final WEBVIEW_VERSION_FIELD_NUMBER:I = 0x5


# instance fields
.field private appStartTime_:Lcom/google/protobuf/j;

.field private bitField0_:I

.field private currentState_:Lus;

.field private developerConsent_:LMS;

.field private limitedSessionToken_:Lhj2;

.field private pii_:LPn1;

.field private sdkStartTime_:Lcom/google/protobuf/j;

.field private sessionToken_:Lus;

.field private testData_:LF62;

.field private timestamps_:LUb2;

.field private webviewVersion_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lmj2;

    invoke-direct {v0}, Lmj2;-><init>()V

    sput-object v0, Lmj2;->DEFAULT_INSTANCE:Lmj2;

    const-class v1, Lmj2;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Lmj2;->sessionToken_:Lus;

    iput-object v0, p0, Lmj2;->currentState_:Lus;

    return-void
.end method

.method public static e(Lmj2;Lus;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, p0, Lmj2;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lmj2;->bitField0_:I

    iput-object p1, p0, Lmj2;->sessionToken_:Lus;

    return-void
.end method

.method public static f(Lmj2;LUb2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lmj2;->timestamps_:LUb2;

    iget p1, p0, Lmj2;->bitField0_:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lmj2;->bitField0_:I

    return-void
.end method

.method public static g(Lmj2;LPn1;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lmj2;->pii_:LPn1;

    iget p1, p0, Lmj2;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lmj2;->bitField0_:I

    return-void
.end method

.method public static h(Lmj2;LMS;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lmj2;->developerConsent_:LMS;

    iget p1, p0, Lmj2;->bitField0_:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, Lmj2;->bitField0_:I

    return-void
.end method

.method public static i(Lmj2;Lcom/google/protobuf/j;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lmj2;->appStartTime_:Lcom/google/protobuf/j;

    iget p1, p0, Lmj2;->bitField0_:I

    or-int/lit16 p1, p1, 0x80

    iput p1, p0, Lmj2;->bitField0_:I

    return-void
.end method

.method public static j(Lmj2;Lcom/google/protobuf/j;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lmj2;->sdkStartTime_:Lcom/google/protobuf/j;

    iget p1, p0, Lmj2;->bitField0_:I

    or-int/lit16 p1, p1, 0x100

    iput p1, p0, Lmj2;->bitField0_:I

    return-void
.end method

.method public static k(Lmj2;Lhj2;)V
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lmj2;->limitedSessionToken_:Lhj2;

    iget p1, p0, Lmj2;->bitField0_:I

    or-int/lit16 p1, p1, 0x200

    iput p1, p0, Lmj2;->bitField0_:I

    return-void
.end method

.method public static l()Lmj2;
    .locals 1

    sget-object v0, Lmj2;->DEFAULT_INSTANCE:Lmj2;

    return-object v0
.end method

.method public static o()Llj2;
    .locals 1

    sget-object v0, Lmj2;->DEFAULT_INSTANCE:Lmj2;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Llj2;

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
    sget-object p1, Lmj2;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lmj2;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lmj2;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lmj2;->PARSER:LWl1;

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
    sget-object p1, Lmj2;->DEFAULT_INSTANCE:Lmj2;

    return-object p1

    :pswitch_2
    new-instance p1, Llj2;

    sget-object p2, Lmj2;->DEFAULT_INSTANCE:Lmj2;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lmj2;

    invoke-direct {p1}, Lmj2;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "sessionToken_"

    const-string v2, "timestamps_"

    const-string v3, "pii_"

    const-string v4, "developerConsent_"

    const-string v5, "webviewVersion_"

    const-string v6, "currentState_"

    const-string v7, "testData_"

    const-string v8, "appStartTime_"

    const-string v9, "sdkStartTime_"

    const-string v10, "limitedSessionToken_"

    filled-new-array/range {v0 .. v10}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001\u100a\u0000\u0002\u1009\u0001\u0003\u1009\u0002\u0004\u1009\u0003\u0005\u1004\u0004\u0006\u100a\u0005\u0007\u1009\u0006\u0008\u1009\u0007\t\u1009\u0008\n\u1009\t"

    sget-object p3, Lmj2;->DEFAULT_INSTANCE:Lmj2;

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

.method public final m()Lus;
    .locals 1

    iget-object v0, p0, Lmj2;->sessionToken_:Lus;

    return-object v0
.end method

.method public final n()LUb2;
    .locals 1

    iget-object v0, p0, Lmj2;->timestamps_:LUb2;

    if-nez v0, :cond_0

    invoke-static {}, LUb2;->h()LUb2;

    move-result-object v0

    :cond_0
    return-object v0
.end method
