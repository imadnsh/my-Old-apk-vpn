.class public final Lcom/ironsource/D0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/U3;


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

    iput-object p1, p0, Lcom/ironsource/D0;->a:Lcom/ironsource/Kb;

    iput-object p2, p0, Lcom/ironsource/D0;->b:Ljava/util/Map;

    return-void
.end method

.method private final a(Lcom/ironsource/F7$a;Ljava/lang/String;Lcom/ironsource/t$b;)V
    .locals 4

    .line 7
    invoke-virtual {p3}, Lcom/ironsource/t$b;->b()Lcom/ironsource/R3;

    move-result-object p3

    if-eqz p3, :cond_0

    .line 8
    sget-object v0, Lcom/ironsource/X3;->b:Lcom/ironsource/X3;

    .line 9
    new-instance v1, Lcom/ironsource/O3;

    invoke-virtual {p3}, Lcom/ironsource/R3;->a()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {p3}, Lcom/ironsource/R3;->b()Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {p3}, Lcom/ironsource/R3;->c()Lcom/ironsource/W3;

    move-result-object p3

    invoke-direct {v1, v2, v3, p3}, Lcom/ironsource/O3;-><init>(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/ironsource/W3;)V

    .line 10
    invoke-interface {p1, p2, v0, v1}, Lcom/ironsource/F7$a;->a(Ljava/lang/String;Lcom/ironsource/X3;Lcom/ironsource/D7;)Ljava/lang/Object;

    move-result-object p1

    .line 11
    invoke-direct {p0, p1, p2, v0}, Lcom/ironsource/D0;->a(Ljava/lang/Object;Ljava/lang/String;Lcom/ironsource/X3;)V

    :cond_0
    return-void
.end method

.method private final a(Ljava/lang/Object;Ljava/lang/String;Lcom/ironsource/X3;)V
    .locals 1

    .line 12
    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 13
    new-instance v0, Lcom/ironsource/S3;

    invoke-direct {v0}, Lcom/ironsource/S3;-><init>()V

    invoke-virtual {v0, p3}, Lcom/ironsource/S3;->a(Lcom/ironsource/X3;)I

    move-result p3

    .line 14
    iget-object v0, p0, Lcom/ironsource/D0;->a:Lcom/ironsource/Kb;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p2, p3, p1}, Lcom/ironsource/Kb;->a(Ljava/lang/String;ILjava/lang/String;)V

    :cond_0
    return-void
.end method

.method private final b(Lcom/ironsource/F7$a;Ljava/lang/String;Lcom/ironsource/t$b;)V
    .locals 4

    invoke-virtual {p3}, Lcom/ironsource/t$b;->e()Lcom/ironsource/wd;

    move-result-object p3

    if-eqz p3, :cond_0

    sget-object v0, Lcom/ironsource/X3;->a:Lcom/ironsource/X3;

    new-instance v1, Lcom/ironsource/O3;

    invoke-virtual {p3}, Lcom/ironsource/wd;->a()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {p3}, Lcom/ironsource/wd;->b()Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {p3}, Lcom/ironsource/wd;->c()Lcom/ironsource/W3;

    move-result-object p3

    invoke-direct {v1, v2, v3, p3}, Lcom/ironsource/O3;-><init>(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/ironsource/W3;)V

    invoke-interface {p1, p2, v0, v1}, Lcom/ironsource/F7$a;->a(Ljava/lang/String;Lcom/ironsource/X3;Lcom/ironsource/D7;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {p0, p1, p2, v0}, Lcom/ironsource/D0;->a(Ljava/lang/Object;Ljava/lang/String;Lcom/ironsource/X3;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/F7$a;)V
    .locals 4

    const-string v0, "cappingService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/D0;->b:Ljava/util/Map;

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

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ironsource/t;

    .line 3
    invoke-virtual {v1}, Lcom/ironsource/t;->a()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    .line 4
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/t$b;

    .line 5
    invoke-direct {p0, p1, v3, v2}, Lcom/ironsource/D0;->a(Lcom/ironsource/F7$a;Ljava/lang/String;Lcom/ironsource/t$b;)V

    .line 6
    invoke-direct {p0, p1, v3, v2}, Lcom/ironsource/D0;->b(Lcom/ironsource/F7$a;Ljava/lang/String;Lcom/ironsource/t$b;)V

    goto :goto_0

    :cond_1
    return-void
.end method
