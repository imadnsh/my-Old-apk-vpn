.class public final Lcom/ironsource/og;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/jg;


# direct methods
.method public constructor <init>(Lcom/ironsource/jg;)V
    .locals 1

    const-string v0, "javaScriptEvaluator"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/og;->a:Lcom/ironsource/jg;

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/og;Ljava/lang/String;LmN0;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/og;->a(Ljava/lang/String;LmN0;Ljava/util/List;)V

    return-void
.end method

.method private final a(Ljava/lang/String;LmN0;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LmN0;",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 4
    iget-object v0, p0, Lcom/ironsource/og;->a:Lcom/ironsource/jg;

    invoke-interface {v0, p1, p2, p3}, Lcom/ironsource/jg;->a(Ljava/lang/String;LmN0;Ljava/util/List;)V

    return-void
.end method

.method private final b()V
    .locals 2

    sget-object v0, Lcom/ironsource/ng;->a:Lcom/ironsource/ng;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/ironsource/ng;->a(Lcom/ironsource/tb;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/ng;->a(Lcom/ironsource/Fb;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/ng;->a(Lcom/ironsource/Ua;)V

    return-void
.end method

.method private final c()V
    .locals 2

    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/c;->d(Z)V

    sget-object v0, Lcom/ironsource/ng;->a:Lcom/ironsource/ng;

    invoke-virtual {v0}, Lcom/ironsource/ng;->e()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/ironsource/og;->b()V

    .line 3
    invoke-direct {p0}, Lcom/ironsource/og;->c()V

    return-void
.end method

.method public final d()V
    .locals 2

    sget-object v0, Lcom/ironsource/ng;->a:Lcom/ironsource/ng;

    new-instance v1, Lcom/ironsource/og$a;

    invoke-direct {v1, p0}, Lcom/ironsource/og$a;-><init>(Lcom/ironsource/og;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/ng;->a(Lcom/ironsource/tb;)V

    new-instance v1, Lcom/ironsource/og$b;

    invoke-direct {v1, p0}, Lcom/ironsource/og$b;-><init>(Lcom/ironsource/og;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/ng;->a(Lcom/ironsource/Fb;)V

    new-instance v1, Lcom/ironsource/og$c;

    invoke-direct {v1, p0}, Lcom/ironsource/og$c;-><init>(Lcom/ironsource/og;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/ng;->a(Lcom/ironsource/Ua;)V

    return-void
.end method
