.class public final LDj0;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field public static final AD_DATA_FIELD_NUMBER:I = 0x1

.field public static final AD_DATA_VERSION_FIELD_NUMBER:I = 0x2

.field public static final CONFIGURATION_TOKEN_FIELD_NUMBER:I = 0x3

.field private static final DEFAULT_INSTANCE:LDj0;

.field private static volatile PARSER:LWl1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field


# instance fields
.field private adDataVersion_:I

.field private adData_:Lus;

.field private configurationToken_:Lus;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LDj0;

    invoke-direct {v0}, LDj0;-><init>()V

    sput-object v0, LDj0;->DEFAULT_INSTANCE:LDj0;

    const-class v1, LDj0;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    sget-object v0, Lus;->b:Lrs;

    iput-object v0, p0, LDj0;->adData_:Lus;

    iput-object v0, p0, LDj0;->configurationToken_:Lus;

    return-void
.end method

.method public static h()LDj0;
    .locals 1

    sget-object v0, LDj0;->DEFAULT_INSTANCE:LDj0;

    return-object v0
.end method

.method public static i([B)LDj0;
    .locals 1

    sget-object v0, LDj0;->DEFAULT_INSTANCE:LDj0;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;[B)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, LDj0;

    return-object p0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, LDj0;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, LDj0;

    monitor-enter p2

    :try_start_0
    sget-object p1, LDj0;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, LDj0;->PARSER:LWl1;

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
    sget-object p1, LDj0;->DEFAULT_INSTANCE:LDj0;

    return-object p1

    :pswitch_2
    new-instance p1, Lb5;

    sget-object p2, LDj0;->DEFAULT_INSTANCE:LDj0;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, LDj0;

    invoke-direct {p1}, LDj0;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "adData_"

    const-string p2, "adDataVersion_"

    const-string p3, "configurationToken_"

    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\u0004\u0003\n"

    sget-object p3, LDj0;->DEFAULT_INSTANCE:LDj0;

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

.method public final e()Lus;
    .locals 1

    iget-object v0, p0, LDj0;->adData_:Lus;

    return-object v0
.end method

.method public final f()I
    .locals 1

    iget v0, p0, LDj0;->adDataVersion_:I

    return v0
.end method

.method public final g()Lus;
    .locals 1

    iget-object v0, p0, LDj0;->configurationToken_:Lus;

    return-object v0
.end method
