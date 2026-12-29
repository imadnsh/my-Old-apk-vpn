.class public abstract Lcom/ironsource/jh;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/jh$a;
    }
.end annotation


# static fields
.field public static final c:Lcom/ironsource/jh$a;


# instance fields
.field private final a:Lcom/ironsource/x0;

.field private final b:Lcom/ironsource/rd;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/jh$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/jh$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/jh;->c:Lcom/ironsource/jh$a;

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/x0;Lcom/ironsource/rd;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "outcomeReporter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/jh;->a:Lcom/ironsource/x0;

    iput-object p2, p0, Lcom/ironsource/jh;->b:Lcom/ironsource/rd;

    return-void
.end method

.method private final b(Lcom/ironsource/A;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/A;",
            "Ljava/util/List<",
            "+",
            "Lcom/ironsource/A;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/A;

    if-ne v0, p1, :cond_0

    const/4 p2, 0x1

    .line 2
    invoke-virtual {p1, p2}, Lcom/ironsource/A;->a(Z)V

    return-void

    :cond_0
    const/4 v1, 0x0

    .line 3
    invoke-virtual {v0, v1}, Lcom/ironsource/A;->a(Z)V

    .line 4
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 5
    iget-object v2, p0, Lcom/ironsource/jh;->a:Lcom/ironsource/x0;

    invoke-virtual {v0}, Lcom/ironsource/A;->q()Ljava/lang/String;

    move-result-object v0

    const-string v3, " - not ready to show"

    .line 6
    invoke-static {v0, v3}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x2

    const/4 v4, 0x0

    .line 7
    invoke-static {v2, v0, v4, v3, v4}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 8
    invoke-virtual {v1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    return-void
.end method


# virtual methods
.method public abstract a()V
.end method

.method public abstract a(Lcom/ironsource/A;)V
.end method

.method public final a(Lcom/ironsource/A;Ljava/lang/String;Lcom/ironsource/Fa;)V
    .locals 1

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "publisherDataHolder"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/jh;->b:Lcom/ironsource/rd;

    invoke-interface {v0, p1, p2, p3}, Lcom/ironsource/rd;->a(Lcom/ironsource/A;Ljava/lang/String;Lcom/ironsource/Fa;)V

    return-void
.end method

.method public final a(Lcom/ironsource/A;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/A;",
            "Ljava/util/List<",
            "+",
            "Lcom/ironsource/A;",
            ">;)V"
        }
    .end annotation

    const-string v0, "instanceToShow"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "orderedInstances"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ironsource/jh;->b(Lcom/ironsource/A;Ljava/util/List;)V

    .line 2
    invoke-virtual {p0, p1}, Lcom/ironsource/jh;->c(Lcom/ironsource/A;)V

    return-void
.end method

.method public abstract b(Lcom/ironsource/A;)V
.end method

.method public abstract c(Lcom/ironsource/A;)V
.end method
