.class public final Lbu;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lb01;


# static fields
.field private static final DEFAULT_INSTANCE:Lbu;

.field public static final LOADED_CAMPAIGNS_FIELD_NUMBER:I = 0x1

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final SHOWN_CAMPAIGNS_FIELD_NUMBER:I = 0x2


# instance fields
.field private loadedCampaigns_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field

.field private shownCampaigns_:Lky0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lky0;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lbu;

    invoke-direct {v0}, Lbu;-><init>()V

    sput-object v0, Lbu;->DEFAULT_INSTANCE:Lbu;

    const-class v1, Lbu;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, Lbu;->loadedCampaigns_:Lky0;

    invoke-static {}, Lcom/google/protobuf/e;->emptyProtobufList()Lky0;

    move-result-object v0

    iput-object v0, p0, Lbu;->shownCampaigns_:Lky0;

    return-void
.end method

.method public static e(Lbu;Ljava/util/ArrayList;)V
    .locals 2

    iget-object v0, p0, Lbu;->loadedCampaigns_:Lky0;

    move-object v1, v0

    check-cast v1, LO1;

    iget-boolean v1, v1, LO1;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/protobuf/e;->mutableCopy(Lky0;)Lky0;

    move-result-object v0

    iput-object v0, p0, Lbu;->loadedCampaigns_:Lky0;

    :cond_0
    iget-object p0, p0, Lbu;->loadedCampaigns_:Lky0;

    invoke-static {p1, p0}, LE1;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static f(Lbu;Ljava/util/ArrayList;)V
    .locals 2

    iget-object v0, p0, Lbu;->shownCampaigns_:Lky0;

    move-object v1, v0

    check-cast v1, LO1;

    iget-boolean v1, v1, LO1;->a:Z

    if-nez v1, :cond_0

    invoke-static {v0}, Lcom/google/protobuf/e;->mutableCopy(Lky0;)Lky0;

    move-result-object v0

    iput-object v0, p0, Lbu;->shownCampaigns_:Lky0;

    :cond_0
    iget-object p0, p0, Lbu;->shownCampaigns_:Lky0;

    invoke-static {p1, p0}, LE1;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method

.method public static i()Lau;
    .locals 1

    sget-object v0, Lbu;->DEFAULT_INSTANCE:Lbu;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lau;

    return-object v0
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lbu;->PARSER:LWl1;

    if-nez p1, :cond_1

    const-class p2, Lbu;

    monitor-enter p2

    :try_start_0
    sget-object p1, Lbu;->PARSER:LWl1;

    if-nez p1, :cond_0

    new-instance p1, LLf0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sput-object p1, Lbu;->PARSER:LWl1;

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
    sget-object p1, Lbu;->DEFAULT_INSTANCE:Lbu;

    return-object p1

    :pswitch_2
    new-instance p1, Lau;

    sget-object p2, Lbu;->DEFAULT_INSTANCE:Lbu;

    invoke-direct {p1, p2}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-object p1

    :pswitch_3
    new-instance p1, Lbu;

    invoke-direct {p1}, Lbu;-><init>()V

    return-object p1

    :pswitch_4
    const-string p1, "loadedCampaigns_"

    const-class p2, LZt;

    const-string p3, "shownCampaigns_"

    const-class v0, LZt;

    filled-new-array {p1, p2, p3, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b"

    sget-object p3, Lbu;->DEFAULT_INSTANCE:Lbu;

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

.method public final g()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lbu;->loadedCampaigns_:Lky0;

    return-object v0
.end method

.method public final h()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lbu;->shownCampaigns_:Lky0;

    return-object v0
.end method
