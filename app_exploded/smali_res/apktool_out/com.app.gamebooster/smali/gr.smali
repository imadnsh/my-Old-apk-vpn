.class public final synthetic Lgr;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements LHe0;


# static fields
.field public static final b:Lgr;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lgr;

    const-string v4, "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"

    const/4 v5, 0x0

    const/4 v1, 0x3

    const-class v2, Ljr;

    const-string v3, "processResultSelectReceiveCatching"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, Lgr;->b:Lgr;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljr;

    sget-object p2, Ljr;->b:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p2, Llr;->l:LpV;

    if-ne p3, p2, :cond_0

    invoke-virtual {p1}, Ljr;->r()Ljava/lang/Throwable;

    move-result-object p1

    new-instance p3, LLv;

    invoke-direct {p3, p1}, LLv;-><init>(Ljava/lang/Throwable;)V

    :cond_0
    new-instance p1, LNv;

    invoke-direct {p1, p3}, LNv;-><init>(Ljava/lang/Object;)V

    return-object p1
.end method
