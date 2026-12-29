.class public final Lcom/ironsource/Nf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/F7;
.implements Lcom/ironsource/F7$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Nf$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/E4;

.field private final b:Lcom/ironsource/g9;

.field private final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/Kf;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ironsource/E4;Lcom/ironsource/g9;)V
    .locals 1

    const-string v0, "currentTimeProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serviceDataRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Nf;->a:Lcom/ironsource/E4;

    iput-object p2, p0, Lcom/ironsource/Nf;->b:Lcom/ironsource/g9;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Nf;->c:Ljava/util/Map;

    return-void
.end method

.method private final a(Lcom/ironsource/Kf;Ljava/lang/String;)Z
    .locals 4

    .line 6
    invoke-direct {p0, p2}, Lcom/ironsource/Nf;->c(Ljava/lang/String;)Lcom/ironsource/Nf$a;

    move-result-object p2

    .line 7
    invoke-virtual {p2}, Lcom/ironsource/Nf$a;->f()Ljava/lang/Long;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    .line 8
    invoke-virtual {p2}, Lcom/ironsource/Nf$a;->d()I

    move-result p2

    invoke-virtual {p1}, Lcom/ironsource/Kf;->a()I

    move-result p1

    if-lt p2, p1, :cond_0

    .line 9
    iget-object p1, p0, Lcom/ironsource/Nf;->a:Lcom/ironsource/E4;

    invoke-interface {p1}, Lcom/ironsource/E4;->a()J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-gez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v1
.end method

.method private final c(Ljava/lang/String;)Lcom/ironsource/Nf$a;
    .locals 4

    iget-object v0, p0, Lcom/ironsource/Nf;->a:Lcom/ironsource/E4;

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    iget-object v2, p0, Lcom/ironsource/Nf;->b:Lcom/ironsource/g9;

    invoke-interface {v2, p1}, Lcom/ironsource/g9;->a(Ljava/lang/String;)I

    move-result v2

    iget-object v3, p0, Lcom/ironsource/Nf;->b:Lcom/ironsource/g9;

    invoke-interface {v3, p1}, Lcom/ironsource/g9;->b(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p1

    new-instance v3, Lcom/ironsource/Nf$a;

    invoke-direct {v3, v2, v0, v1, p1}, Lcom/ironsource/Nf$a;-><init>(IJLjava/lang/Long;)V

    return-object v3
.end method


# virtual methods
.method public a(Ljava/lang/String;)Lcom/ironsource/V3;
    .locals 4

    const-string v0, "identifier"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/Nf;->c:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/Kf;

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-nez v0, :cond_0

    new-instance p1, Lcom/ironsource/V3;

    invoke-direct {p1, v2, v3, v1, v3}, Lcom/ironsource/V3;-><init>(ZLcom/ironsource/X3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object p1

    .line 3
    :cond_0
    invoke-direct {p0, v0, p1}, Lcom/ironsource/Nf;->a(Lcom/ironsource/Kf;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 4
    new-instance p1, Lcom/ironsource/V3;

    sget-object v0, Lcom/ironsource/X3;->b:Lcom/ironsource/X3;

    const/4 v1, 0x1

    invoke-direct {p1, v1, v0}, Lcom/ironsource/V3;-><init>(ZLcom/ironsource/X3;)V

    return-object p1

    .line 5
    :cond_1
    new-instance p1, Lcom/ironsource/V3;

    invoke-direct {p1, v2, v3, v1, v3}, Lcom/ironsource/V3;-><init>(ZLcom/ironsource/X3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object p1
.end method

.method public a(Ljava/lang/String;Lcom/ironsource/X3;Lcom/ironsource/D7;)Ljava/lang/Object;
    .locals 1

    const-string v0, "identifier"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cappingType"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "cappingConfig"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-interface {p3}, Lcom/ironsource/D7;->c()Ljava/lang/Object;

    move-result-object p2

    .line 11
    instance-of p3, p2, LiI1;

    .line 12
    sget-object v0, LTi2;->a:LTi2;

    if-nez p3, :cond_0

    check-cast p2, Lcom/ironsource/Kf;

    if-eqz p2, :cond_1

    .line 13
    iget-object p3, p0, Lcom/ironsource/Nf;->c:Ljava/util/Map;

    invoke-interface {p3, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0

    .line 14
    :cond_0
    invoke-static {p2}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 15
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    return-object p1

    :cond_1
    return-object v0
.end method

.method public final a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/Kf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ironsource/Nf;->c:Ljava/util/Map;

    return-object v0
.end method

.method public b(Ljava/lang/String;)V
    .locals 8

    const-string v0, "identifier"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/Nf;->c:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/Kf;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0, p1}, Lcom/ironsource/Nf;->c(Ljava/lang/String;)Lcom/ironsource/Nf$a;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/Nf$a;->d()I

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    invoke-virtual {v1}, Lcom/ironsource/Nf$a;->e()J

    move-result-wide v4

    invoke-virtual {v1}, Lcom/ironsource/Nf$a;->f()Ljava/lang/Long;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    goto :goto_0

    :cond_1
    const-wide/16 v6, 0x0

    :goto_0
    cmp-long v2, v4, v6

    if-ltz v2, :cond_3

    :cond_2
    invoke-virtual {v1}, Lcom/ironsource/Nf$a;->e()J

    move-result-wide v4

    invoke-virtual {v0}, Lcom/ironsource/Kf;->b()Lcom/ironsource/W3;

    move-result-object v0

    const/4 v2, 0x0

    invoke-static {v0, v2, v3, v2}, Lcom/ironsource/W3;->a(Lcom/ironsource/W3;Ljava/lang/Integer;ILjava/lang/Object;)J

    move-result-wide v6

    add-long/2addr v6, v4

    iget-object v0, p0, Lcom/ironsource/Nf;->b:Lcom/ironsource/g9;

    invoke-interface {v0, v6, v7, p1}, Lcom/ironsource/g9;->a(JLjava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Lcom/ironsource/Nf$a;->a(I)V

    :cond_3
    invoke-virtual {v1}, Lcom/ironsource/Nf$a;->d()I

    move-result v0

    add-int/2addr v0, v3

    invoke-virtual {v1, v0}, Lcom/ironsource/Nf$a;->a(I)V

    iget-object v0, p0, Lcom/ironsource/Nf;->b:Lcom/ironsource/g9;

    invoke-virtual {v1}, Lcom/ironsource/Nf$a;->d()I

    move-result v1

    invoke-interface {v0, v1, p1}, Lcom/ironsource/g9;->a(ILjava/lang/String;)V

    return-void
.end method
