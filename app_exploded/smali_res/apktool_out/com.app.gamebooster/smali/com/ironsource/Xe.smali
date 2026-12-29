.class public final Lcom/ironsource/Xe;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Zc;


# static fields
.field public static final a:Lcom/ironsource/Xe;

.field private static final b:Lcom/ironsource/bf;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/ironsource/Xe;

    invoke-direct {v0}, Lcom/ironsource/Xe;-><init>()V

    sput-object v0, Lcom/ironsource/Xe;->a:Lcom/ironsource/Xe;

    new-instance v0, Lcom/ironsource/af;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v1}, Lcom/ironsource/af;-><init>(Lcom/ironsource/Xc;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/Xe;->b:Lcom/ironsource/bf;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic a()Lcom/ironsource/bf;
    .locals 1

    .line 1
    sget-object v0, Lcom/ironsource/Xe;->b:Lcom/ironsource/bf;

    return-object v0
.end method

.method private final a(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;Z)V
    .locals 6

    .line 4
    invoke-virtual {p2}, Lcom/ironsource/Qe;->f()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_0

    .line 5
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object v0

    invoke-virtual {p2}, Lcom/ironsource/Qe;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/p;->j(Ljava/lang/String;)V

    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Lcom/ironsource/Qe;

    .line 7
    invoke-virtual {p2}, Lcom/ironsource/Qe;->d()Ljava/lang/String;

    move-result-object v1

    .line 8
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/mediationsdk/p;->i()Ljava/lang/String;

    move-result-object v2

    .line 9
    invoke-virtual {p2}, Lcom/ironsource/Qe;->e()Ljava/util/List;

    move-result-object p2

    invoke-static {p2}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p2

    .line 10
    invoke-direct {v0, v1, v2, p2}, Lcom/ironsource/Qe;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    move-object p2, v0

    .line 11
    :goto_0
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object v0

    .line 12
    invoke-virtual {p2}, Lcom/ironsource/Qe;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2}, Lcom/ironsource/Qe;->e()Ljava/util/List;

    move-result-object v1

    const/4 v3, 0x0

    .line 13
    new-array v3, v3, [Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-interface {v1, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    .line 14
    check-cast v1, [Lcom/ironsource/mediationsdk/IronSource$a;

    array-length v3, v1

    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    move-object v5, v1

    check-cast v5, [Lcom/ironsource/mediationsdk/IronSource$a;

    move-object v4, p0

    move-object v1, p1

    move v3, p4

    .line 15
    invoke-virtual/range {v0 .. v5}, Lcom/ironsource/mediationsdk/p;->a(Landroid/content/Context;Ljava/lang/String;ZLcom/ironsource/Zc;[Lcom/ironsource/mediationsdk/IronSource$a;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object p1

    if-eqz p1, :cond_4

    .line 16
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorCode()I

    move-result p4

    const/16 v0, 0x7e4

    if-ne p4, v0, :cond_1

    goto :goto_1

    .line 17
    :cond_1
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorCode()I

    move-result p2

    const/16 p4, 0x7f8

    if-ne p2, p4, :cond_2

    .line 18
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ironsource/mediationsdk/p;->d()Lcom/ironsource/lf;

    move-result-object p2

    if-eqz p2, :cond_3

    .line 19
    sget-object p1, Lcom/ironsource/Xe;->b:Lcom/ironsource/bf;

    new-instance p4, Lhr2;

    const/4 v0, 0x7

    invoke-direct {p4, v0, p2, p3}, Lhr2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p1, p4}, Lcom/ironsource/bf;->c(Ljava/lang/Runnable;)V

    return-void

    .line 20
    :cond_2
    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorCode()I

    move-result p2

    const/16 p4, 0x7ee

    if-ne p2, p4, :cond_3

    .line 21
    sget-object p1, Lcom/ironsource/We;->m:Lcom/ironsource/We$a;

    invoke-virtual {p1}, Lcom/ironsource/We$a;->a()Lcom/ironsource/We;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/We;->g()V

    return-void

    .line 22
    :cond_3
    sget-object p2, Lcom/ironsource/Xe;->b:Lcom/ironsource/bf;

    new-instance p4, Lhr2;

    const/16 v0, 0x8

    invoke-direct {p4, v0, p3, p1}, Lhr2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p2, p4}, Lcom/ironsource/bf;->b(Ljava/lang/Runnable;)V

    return-void

    .line 23
    :cond_4
    :goto_1
    sget-object p1, Lcom/ironsource/We;->m:Lcom/ironsource/We$a;

    invoke-virtual {p1}, Lcom/ironsource/We$a;->a()Lcom/ironsource/We;

    move-result-object p1

    xor-int/lit8 p4, v3, 0x1

    .line 24
    new-instance v0, Lcom/ironsource/Xe$a;

    invoke-direct {v0, p3}, Lcom/ironsource/Xe$a;-><init>(Lcom/ironsource/Oe;)V

    .line 25
    invoke-virtual {p1, v1, p2, v0, p4}, Lcom/ironsource/We;->a(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;Z)V

    return-void
.end method

.method private final a(Lcom/ironsource/He;Lcom/ironsource/Oe;)V
    .locals 3
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    .line 28
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object v0

    .line 29
    sget-object v1, Lcom/ironsource/We;->m:Lcom/ironsource/We$a;

    invoke-virtual {v1}, Lcom/ironsource/We$a;->a()Lcom/ironsource/We;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/We;->e()Lcom/ironsource/je;

    move-result-object v1

    invoke-virtual {p1}, Lcom/ironsource/He;->d()Lcom/ironsource/lf;

    move-result-object v2

    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/ironsource/mediationsdk/p;->a(Lcom/ironsource/je;Lcom/ironsource/lf;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 31
    sget-object p1, Lcom/ironsource/Xe;->b:Lcom/ironsource/bf;

    new-instance v0, LZn2;

    const/4 v1, 0x6

    invoke-direct {v0, p2, v1}, LZn2;-><init>(Ljava/lang/Object;I)V

    invoke-interface {p1, v0}, Lcom/ironsource/bf;->b(Ljava/lang/Runnable;)V

    return-void

    .line 32
    :cond_0
    sget-object v0, Lcom/ironsource/Xe;->b:Lcom/ironsource/bf;

    new-instance v1, Lfr2;

    const/4 v2, 0x1

    invoke-direct {v1, p2, p1, v2}, Lfr2;-><init>(Lcom/ironsource/Oe;Lcom/ironsource/He;I)V

    invoke-interface {v0, v1}, Lcom/ironsource/bf;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Oe;)V
    .locals 3

    .line 33
    new-instance v0, Lcom/ironsource/Je;

    const/16 v1, 0x802

    const-string v2, "An unknown error has occurred"

    invoke-direct {v0, v1, v2}, Lcom/ironsource/Je;-><init>(ILjava/lang/String;)V

    .line 34
    invoke-interface {p0, v0}, Lcom/ironsource/Oe;->a(Lcom/ironsource/Je;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Oe;Lcom/ironsource/He;)V
    .locals 0

    .line 35
    invoke-interface {p0, p1}, Lcom/ironsource/Oe;->a(Lcom/ironsource/He;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Oe;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    .line 27
    new-instance v0, Lcom/ironsource/Je;

    invoke-direct {v0, p1}, Lcom/ironsource/Je;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    invoke-interface {p0, v0}, Lcom/ironsource/Oe;->a(Lcom/ironsource/Je;)V

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/Xe;Lcom/ironsource/He;Lcom/ironsource/Oe;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ironsource/Xe;->a(Lcom/ironsource/He;Lcom/ironsource/Oe;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/lf;Lcom/ironsource/Oe;)V
    .locals 3

    .line 26
    sget-object v0, Lcom/ironsource/Xe;->a:Lcom/ironsource/Xe;

    new-instance v1, Lcom/ironsource/He;

    new-instance v2, Lcom/ironsource/Re;

    invoke-direct {v2, p0}, Lcom/ironsource/Re;-><init>(Lcom/ironsource/lf;)V

    invoke-direct {v1, v2}, Lcom/ironsource/He;-><init>(Lcom/ironsource/Re;)V

    invoke-direct {v0, v1, p1}, Lcom/ironsource/Xe;->a(Lcom/ironsource/He;Lcom/ironsource/Oe;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 2

    .line 37
    sget-object v0, Lcom/ironsource/We;->m:Lcom/ironsource/We$a;

    invoke-virtual {v0}, Lcom/ironsource/We$a;->a()Lcom/ironsource/We;

    move-result-object v0

    new-instance v1, Lcom/ironsource/Je;

    invoke-direct {v1, p0}, Lcom/ironsource/Je;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/We;->b(Lcom/ironsource/Je;)V

    return-void
.end method

.method private static final b(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V
    .locals 2

    .line 2
    new-instance v0, Lcom/ironsource/na;

    invoke-direct {v0}, Lcom/ironsource/na;-><init>()V

    .line 3
    sget-object v1, Lcom/ironsource/Pe;->b:Lcom/ironsource/Pe;

    invoke-virtual {v0, v1}, Lcom/ironsource/na;->a(Lcom/ironsource/Pe;)V

    .line 4
    sget-object v0, Lcom/ironsource/Xe;->a:Lcom/ironsource/Xe;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, Lcom/ironsource/Xe;->a(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;Z)V

    return-void
.end method

.method private static final b(Lcom/ironsource/lf;)V
    .locals 1

    .line 5
    new-instance v0, Lcom/ironsource/Re;

    invoke-direct {v0, p0}, Lcom/ironsource/Re;-><init>(Lcom/ironsource/lf;)V

    .line 6
    sget-object p0, Lcom/ironsource/We;->m:Lcom/ironsource/We$a;

    invoke-virtual {p0}, Lcom/ironsource/We$a;->a()Lcom/ironsource/We;

    move-result-object p0

    invoke-virtual {p0, v0}, Lcom/ironsource/We;->a(Lcom/ironsource/Re;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/lf;Lcom/ironsource/Oe;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/Xe;->a(Lcom/ironsource/lf;Lcom/ironsource/Oe;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/Xe;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method private static final d(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V
    .locals 5

    .line 2
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object v0

    .line 3
    invoke-virtual {p1}, Lcom/ironsource/Qe;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/ironsource/Qe;->e()Ljava/util/List;

    move-result-object v2

    const/4 v3, 0x0

    .line 4
    new-array v4, v3, [Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-interface {v2, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    .line 5
    check-cast v2, [Lcom/ironsource/mediationsdk/IronSource$a;

    array-length v4, v2

    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lcom/ironsource/mediationsdk/IronSource$a;

    .line 6
    invoke-virtual {v0, p0, v1, v3, v2}, Lcom/ironsource/mediationsdk/p;->a(Landroid/content/Context;Ljava/lang/String;Z[Lcom/ironsource/mediationsdk/IronSource$a;)Ljava/util/List;

    move-result-object v0

    .line 7
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Lcom/ironsource/Qe;->a(Ljava/util/List;)V

    .line 8
    new-instance v0, Lcom/ironsource/na;

    invoke-direct {v0}, Lcom/ironsource/na;-><init>()V

    .line 9
    sget-object v1, Lcom/ironsource/Pe;->c:Lcom/ironsource/Pe;

    invoke-virtual {v0, v1}, Lcom/ironsource/na;->a(Lcom/ironsource/Pe;)V

    .line 10
    sget-object v0, Lcom/ironsource/Xe;->a:Lcom/ironsource/Xe;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p2, v1}, Lcom/ironsource/Xe;->a(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;Z)V

    return-void
.end method

.method public static synthetic d(Lcom/ironsource/lf;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/Xe;->b(Lcom/ironsource/lf;)V

    return-void
.end method

.method public static synthetic e(Lcom/ironsource/Oe;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/Xe;->a(Lcom/ironsource/Oe;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public static synthetic f(Lcom/ironsource/Oe;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/Xe;->a(Lcom/ironsource/Oe;)V

    return-void
.end method

.method public static synthetic g(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/Xe;->b(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V

    return-void
.end method

.method public static synthetic h(Lcom/ironsource/He;Lcom/ironsource/Oe;)V
    .locals 0

    invoke-static {p1, p0}, Lcom/ironsource/Xe;->a(Lcom/ironsource/Oe;Lcom/ironsource/He;)V

    return-void
.end method

.method public static synthetic i(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/Xe;->d(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initRequest"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/ironsource/Xe;->b:Lcom/ironsource/bf;

    new-instance v1, LRv2;

    const/4 v2, 0x1

    invoke-direct {v1, p1, p2, p3, v2}, LRv2;-><init>(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;I)V

    invoke-interface {v0, v1}, Lcom/ironsource/bf;->c(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Lcom/ironsource/lf;)V
    .locals 3

    const-string v0, "serverResponse"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    sget-object v0, Lcom/ironsource/Xe;->b:Lcom/ironsource/bf;

    new-instance v1, LZn2;

    const/16 v2, 0x8

    invoke-direct {v1, p1, v2}, LZn2;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v1}, Lcom/ironsource/bf;->c(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final c(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initRequest"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/ironsource/Xe;->b:Lcom/ironsource/bf;

    new-instance v1, LRv2;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p2, p3, v2}, LRv2;-><init>(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;I)V

    invoke-interface {v0, v1}, Lcom/ironsource/bf;->c(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onInitFailed(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 3

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/Xe;->b:Lcom/ironsource/bf;

    new-instance v1, LZn2;

    const/4 v2, 0x7

    invoke-direct {v1, p1, v2}, LZn2;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v1}, Lcom/ironsource/bf;->c(Ljava/lang/Runnable;)V

    return-void
.end method
