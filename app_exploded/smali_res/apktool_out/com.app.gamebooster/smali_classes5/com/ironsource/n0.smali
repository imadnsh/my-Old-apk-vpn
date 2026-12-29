.class public final Lcom/ironsource/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Ca;


# instance fields
.field private final a:Lcom/ironsource/y7$a;

.field private final b:Lcom/ironsource/Kb;


# direct methods
.method public constructor <init>(Lcom/ironsource/y7$a;Lcom/ironsource/Kb;)V
    .locals 1

    const-string v0, "editor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tools"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/n0;->a:Lcom/ironsource/y7$a;

    iput-object p2, p0, Lcom/ironsource/n0;->b:Lcom/ironsource/Kb;

    return-void
.end method

.method private static final a(Lcom/ironsource/n0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/n0;->a:Lcom/ironsource/y7$a;

    invoke-interface {p0}, Lcom/ironsource/y7$a;->d()V

    return-void
.end method

.method private static final b(Lcom/ironsource/n0;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/ironsource/n0;->a:Lcom/ironsource/y7$a;

    invoke-interface {p0}, Lcom/ironsource/y7$a;->e()V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/n0;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/n0;->a(Lcom/ironsource/n0;)V

    return-void
.end method

.method public static synthetic d(Lcom/ironsource/n0;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/n0;->b(Lcom/ironsource/n0;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/ironsource/n0;->b:Lcom/ironsource/Kb;

    new-instance v1, LwA2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LwA2;-><init>(Lcom/ironsource/n0;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ironsource/n0;->b:Lcom/ironsource/Kb;

    new-instance v1, LwA2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LwA2;-><init>(Lcom/ironsource/n0;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public c()V
    .locals 0

    .line 2
    return-void
.end method

.method public d()V
    .locals 0

    .line 2
    return-void
.end method
