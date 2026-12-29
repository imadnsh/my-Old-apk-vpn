.class public final Lcom/ironsource/Fd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/Kb;

.field private final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LmN0;",
            "Lcom/ironsource/t;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ironsource/Kb;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/Kb;",
            "Ljava/util/Map<",
            "LmN0;",
            "Lcom/ironsource/t;",
            ">;)V"
        }
    .end annotation

    const-string v0, "tools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adFormatsConfigurations"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Fd;->a:Lcom/ironsource/Kb;

    iput-object p2, p0, Lcom/ironsource/Fd;->b:Ljava/util/Map;

    return-void
.end method

.method private final a(Lcom/ironsource/a8$a;Ljava/lang/String;LmN0;Lcom/ironsource/t$b;)V
    .locals 4

    .line 8
    invoke-virtual {p4}, Lcom/ironsource/t$b;->b()Lcom/ironsource/R3;

    move-result-object p4

    if-eqz p4, :cond_0

    .line 9
    sget-object v0, Lcom/ironsource/X3;->b:Lcom/ironsource/X3;

    .line 10
    new-instance v1, Lcom/ironsource/O3;

    invoke-virtual {p4}, Lcom/ironsource/R3;->a()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {p4}, Lcom/ironsource/R3;->b()Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {p4}, Lcom/ironsource/R3;->c()Lcom/ironsource/W3;

    move-result-object p4

    invoke-direct {v1, v2, v3, p4}, Lcom/ironsource/O3;-><init>(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/ironsource/W3;)V

    .line 11
    invoke-interface {p1, p2, p3, v0, v1}, Lcom/ironsource/a8$a;->a(Ljava/lang/String;LmN0;Lcom/ironsource/X3;Lcom/ironsource/D7;)Ljava/lang/Object;

    move-result-object p1

    .line 12
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/ironsource/Fd;->a(Ljava/lang/Object;Ljava/lang/String;LmN0;Lcom/ironsource/X3;)V

    :cond_0
    return-void
.end method

.method private final a(Ljava/lang/Object;Ljava/lang/String;LmN0;Lcom/ironsource/X3;)V
    .locals 1

    .line 13
    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 14
    new-instance v0, Lcom/ironsource/S3;

    invoke-direct {v0}, Lcom/ironsource/S3;-><init>()V

    invoke-virtual {v0, p4}, Lcom/ironsource/S3;->a(Lcom/ironsource/X3;)I

    move-result p4

    .line 15
    iget-object v0, p0, Lcom/ironsource/Fd;->a:Lcom/ironsource/Kb;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p2, p3, p4, p1}, Lcom/ironsource/Kb;->a(Ljava/lang/String;LmN0;ILjava/lang/String;)V

    :cond_0
    return-void
.end method

.method private final b(Lcom/ironsource/a8$a;Ljava/lang/String;LmN0;Lcom/ironsource/t$b;)V
    .locals 7

    sget-object v0, Lcom/ironsource/X3;->c:Lcom/ironsource/X3;

    new-instance v1, Lcom/ironsource/O3;

    invoke-virtual {p4}, Lcom/ironsource/t$b;->c()Lcom/ironsource/b5;

    move-result-object p4

    if-eqz p4, :cond_0

    invoke-virtual {p4}, Lcom/ironsource/b5;->a()Z

    move-result p4

    invoke-static {p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p4

    :goto_0
    move-object v2, p4

    goto :goto_1

    :cond_0
    const/4 p4, 0x0

    goto :goto_0

    :goto_1
    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v1 .. v6}, Lcom/ironsource/O3;-><init>(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/ironsource/W3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-interface {p1, p2, p3, v0, v1}, Lcom/ironsource/a8$a;->a(Ljava/lang/String;LmN0;Lcom/ironsource/X3;Lcom/ironsource/D7;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/ironsource/Fd;->a(Ljava/lang/Object;Ljava/lang/String;LmN0;Lcom/ironsource/X3;)V

    return-void
.end method

.method private final c(Lcom/ironsource/a8$a;Ljava/lang/String;LmN0;Lcom/ironsource/t$b;)V
    .locals 4

    invoke-virtual {p4}, Lcom/ironsource/t$b;->e()Lcom/ironsource/wd;

    move-result-object p4

    if-eqz p4, :cond_0

    sget-object v0, Lcom/ironsource/X3;->a:Lcom/ironsource/X3;

    new-instance v1, Lcom/ironsource/O3;

    invoke-virtual {p4}, Lcom/ironsource/wd;->a()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {p4}, Lcom/ironsource/wd;->b()Ljava/lang/Integer;

    move-result-object p4

    sget-object v3, Lcom/ironsource/W3;->f:Lcom/ironsource/W3;

    invoke-direct {v1, v2, p4, v3}, Lcom/ironsource/O3;-><init>(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/ironsource/W3;)V

    invoke-interface {p1, p2, p3, v0, v1}, Lcom/ironsource/a8$a;->a(Ljava/lang/String;LmN0;Lcom/ironsource/X3;Lcom/ironsource/D7;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/ironsource/Fd;->a(Ljava/lang/Object;Ljava/lang/String;LmN0;Lcom/ironsource/X3;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/a8$a;)V
    .locals 5

    const-string v0, "cappingService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/Fd;->b:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    .line 2
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LmN0;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ironsource/t;

    .line 3
    invoke-virtual {v1}, Lcom/ironsource/t;->c()Ljava/util/Map;

    move-result-object v1

    .line 4
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ironsource/t$b;

    .line 5
    invoke-direct {p0, p1, v4, v2, v3}, Lcom/ironsource/Fd;->b(Lcom/ironsource/a8$a;Ljava/lang/String;LmN0;Lcom/ironsource/t$b;)V

    .line 6
    invoke-direct {p0, p1, v4, v2, v3}, Lcom/ironsource/Fd;->a(Lcom/ironsource/a8$a;Ljava/lang/String;LmN0;Lcom/ironsource/t$b;)V

    .line 7
    invoke-direct {p0, p1, v4, v2, v3}, Lcom/ironsource/Fd;->c(Lcom/ironsource/a8$a;Ljava/lang/String;LmN0;Lcom/ironsource/t$b;)V

    goto :goto_0

    :cond_1
    return-void
.end method
