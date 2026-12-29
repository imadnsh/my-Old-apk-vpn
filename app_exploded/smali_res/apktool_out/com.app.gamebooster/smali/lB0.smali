.class public final synthetic LlB0;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements LHe0;


# static fields
.field public static final b:LlB0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LlB0;

    const-string v4, "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V"

    const/4 v5, 0x0

    const/4 v1, 0x3

    const-class v2, LnB0;

    const-string v3, "onAwaitInternalRegFunc"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LlB0;->b:LlB0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LnB0;

    check-cast p2, LiP1;

    sget-object p3, LnB0;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_0
    sget-object p3, LnB0;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {p3, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    instance-of v0, p3, Lwu0;

    if-nez v0, :cond_2

    instance-of p1, p3, LUA;

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p3}, LK8;->C0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    :goto_0
    check-cast p2, LhP1;

    iput-object p3, p2, LhP1;->e:Ljava/lang/Object;

    goto :goto_1

    :cond_2
    invoke-virtual {p1, p3}, LnB0;->c0(Ljava/lang/Object;)I

    move-result p3

    if-ltz p3, :cond_0

    new-instance p3, LkB0;

    invoke-direct {p3, p1, p2}, LkB0;-><init>(LnB0;LiP1;)V

    const/4 v0, 0x1

    invoke-static {p1, v0, p3}, Luh0;->B(LZA0;ZLdB0;)LRU;

    move-result-object p1

    check-cast p2, LhP1;

    iput-object p1, p2, LhP1;->c:Ljava/lang/Object;

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
