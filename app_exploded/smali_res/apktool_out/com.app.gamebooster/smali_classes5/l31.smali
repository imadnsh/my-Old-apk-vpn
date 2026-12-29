.class public final Ll31;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final ALLOWED_PII_FIELD_NUMBER:I = 0xd

.field public static final CACHE_FIELD_NUMBER:I = 0xe

.field public static final CURRENT_STATE_FIELD_NUMBER:I = 0x1

.field private static final DEFAULT_INSTANCE:Ll31;

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final PRIVACY_FIELD_NUMBER:I = 0xb

.field public static final PRIVACY_FSM_FIELD_NUMBER:I = 0xf

.field public static final SESSION_COUNTERS_FIELD_NUMBER:I = 0xc

.field public static final SESSION_TOKEN_FIELD_NUMBER:I = 0xa


# instance fields
.field private allowedPii_:LA7;

.field private bitField0_:I

.field private cache_:Lus;

.field private currentState_:Lus;

.field private privacyFsm_:Lus;

.field private privacy_:Lus;

.field private sessionCounters_:LkR1;

.field private sessionToken_:Lus;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ll31;

    invoke-direct {v0}, Ll31;-><init>()V

    sput-object v0, Ll31;->DEFAULT_INSTANCE:Ll31;

    const-class v1, Ll31;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, Ll31;->currentState_:Lus;

    iput-object v0, p0, Ll31;->sessionToken_:Lus;

    iput-object v0, p0, Ll31;->privacy_:Lus;

    iput-object v0, p0, Ll31;->cache_:Lus;

    iput-object v0, p0, Ll31;->privacyFsm_:Lus;

    return-void
.end method

.method public static h()Ll31;
    .locals 1

    sget-object v0, Ll31;->DEFAULT_INSTANCE:Ll31;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Ll31;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Ll31;

    monitor-enter p2

    :try_start_0
    sget-object p1, Ll31;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Ll31;->PARSER:LWl1;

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
    sget-object p1, Ll31;->DEFAULT_INSTANCE:Ll31;

    return-object p1

    :pswitch_2
    new-instance p1, Lb5;

    sget-object p2, Ll31;->DEFAULT_INSTANCE:Ll31;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Ll31;

    invoke-direct {p1}, Ll31;-><init>()V

    return-object p1

    :pswitch_4
    const-string v0, "bitField0_"

    const-string v1, "currentState_"

    const-string v2, "sessionToken_"

    const-string v3, "privacy_"

    const-string v4, "sessionCounters_"

    const-string v5, "allowedPii_"

    const-string v6, "cache_"

    const-string v7, "privacyFsm_"

    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0007\u0000\u0001\u0001\u000f\u0007\u0000\u0000\u0000\u0001\u100a\u0000\n\u100a\u0001\u000b\u100a\u0002\u000c\u1009\u0003\r\u1009\u0004\u000e\u100a\u0005\u000f\u100a\u0006"

    sget-object p3, Ll31;->DEFAULT_INSTANCE:Ll31;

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

.method public final e()LA7;
    .locals 1

    iget-object v0, p0, Ll31;->allowedPii_:LA7;

    if-nez v0, :cond_0

    invoke-static {}, LA7;->i()LA7;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final f()Lus;
    .locals 1

    iget-object v0, p0, Ll31;->cache_:Lus;

    return-object v0
.end method

.method public final g()Lus;
    .locals 1

    iget-object v0, p0, Ll31;->currentState_:Lus;

    return-object v0
.end method

.method public final i()Lus;
    .locals 1

    iget-object v0, p0, Ll31;->privacy_:Lus;

    return-object v0
.end method

.method public final j()Lus;
    .locals 1

    iget-object v0, p0, Ll31;->privacyFsm_:Lus;

    return-object v0
.end method

.method public final k()LkR1;
    .locals 1

    iget-object v0, p0, Ll31;->sessionCounters_:LkR1;

    if-nez v0, :cond_0

    invoke-static {}, LkR1;->w()LkR1;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public final l()Lus;
    .locals 1

    iget-object v0, p0, Ll31;->sessionToken_:Lus;

    return-object v0
.end method

.method public final m()Z
    .locals 1

    iget v0, p0, Ll31;->bitField0_:I

    and-int/lit8 v0, v0, 0x20

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final n()Z
    .locals 1

    iget v0, p0, Ll31;->bitField0_:I

    and-int/lit8 v0, v0, 0x4

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final o()Z
    .locals 1

    iget v0, p0, Ll31;->bitField0_:I

    and-int/lit8 v0, v0, 0x40

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final p()Z
    .locals 1

    iget v0, p0, Ll31;->bitField0_:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final q()Z
    .locals 1

    iget v0, p0, Ll31;->bitField0_:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
