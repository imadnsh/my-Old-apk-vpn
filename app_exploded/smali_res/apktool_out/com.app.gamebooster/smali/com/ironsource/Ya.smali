.class public final Lcom/ironsource/Ya;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/eb;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/Va;

.field private final b:Lcom/ironsource/c3;

.field private final c:Ljava/lang/Long;

.field private d:Lcom/ironsource/Wf$a;

.field private final e:J


# direct methods
.method public constructor <init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentAdUnit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    iput-object p2, p0, Lcom/ironsource/Ya;->b:Lcom/ironsource/c3;

    iput-object p3, p0, Lcom/ironsource/Ya;->c:Ljava/lang/Long;

    invoke-virtual {p1}, Lcom/ironsource/Va;->o()Lcom/ironsource/E4;

    move-result-object p2

    invoke-interface {p2}, Lcom/ironsource/E4;->a()J

    move-result-wide p2

    iput-wide p2, p0, Lcom/ironsource/Ya;->e:J

    invoke-virtual {p1}, Lcom/ironsource/Va;->q()V

    invoke-direct {p0}, Lcom/ironsource/Ya;->e()V

    return-void
.end method

.method private static final a(Lcom/ironsource/Ya;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->j()Lcom/ironsource/n3;

    move-result-object v0

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    invoke-static {v0, v1}, Lcom/ironsource/Wg;->a(Landroid/view/View;Landroid/graphics/Rect;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->o()Lcom/ironsource/E4;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v4

    .line 3
    iget-wide v0, p0, Lcom/ironsource/Ya;->e:J

    sub-long v0, v4, v0

    .line 4
    iget-object v2, p0, Lcom/ironsource/Ya;->c:Ljava/lang/Long;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    sub-long v2, v4, v2

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x0

    .line 5
    :goto_0
    new-instance v6, Lcom/ironsource/w3$c;

    .line 6
    new-instance v7, Lcom/ironsource/w3$d$f;

    invoke-direct {v7, v0, v1}, Lcom/ironsource/w3$d$f;-><init>(J)V

    .line 7
    invoke-direct {v6, v2, v3, v7}, Lcom/ironsource/w3$c;-><init>(JLcom/ironsource/w3$d;)V

    .line 8
    iget-object v0, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->a()Lcom/ironsource/x0;

    move-result-object v0

    new-instance v1, Lcn2;

    move-object v3, v6

    const/4 v6, 0x1

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, Lcn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void

    :cond_1
    move-object v2, p0

    .line 9
    iget-object p0, v2, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    invoke-virtual {p0}, Lcom/ironsource/Va;->a()Lcom/ironsource/x0;

    move-result-object p0

    new-instance v0, LTv2;

    const/4 v1, 0x0

    invoke-direct {v0, v2, v1}, LTv2;-><init>(Lcom/ironsource/Ya;I)V

    invoke-virtual {p0, v0}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Ya;Lcom/ironsource/w3$c;J)V
    .locals 1

    .line 10
    iget-object v0, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    .line 11
    iget-object p0, p0, Lcom/ironsource/Ya;->b:Lcom/ironsource/c3;

    .line 12
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    .line 13
    invoke-virtual {v0, p0, p1, p2}, Lcom/ironsource/Va;->a(Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V

    return-void
.end method

.method private static final b(Lcom/ironsource/Ya;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ironsource/Ya;->e()V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/Ya;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/Ya;->a(Lcom/ironsource/Ya;)V

    return-void
.end method

.method public static synthetic d(Lcom/ironsource/Ya;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/Ya;->b(Lcom/ironsource/Ya;)V

    return-void
.end method

.method private final e()V
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->p()J

    move-result-wide v0

    .line 3
    iget-object v2, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    invoke-virtual {v2}, Lcom/ironsource/Va;->n()Lcom/ironsource/Wf;

    move-result-object v2

    new-instance v3, LTv2;

    const/4 v4, 0x1

    invoke-direct {v3, p0, v4}, LTv2;-><init>(Lcom/ironsource/Ya;I)V

    .line 4
    sget-object v4, LZX;->b:LYX;

    sget-object v4, LdY;->d:LdY;

    invoke-static {v0, v1, v4}, LY51;->U(JLdY;)J

    move-result-wide v0

    .line 5
    invoke-interface {v2, v3, v0, v1}, Lcom/ironsource/Wf;->a(Ljava/lang/Runnable;J)Lcom/ironsource/Wf$a;

    move-result-object v0

    .line 6
    iput-object v0, p0, Lcom/ironsource/Ya;->d:Lcom/ironsource/Wf$a;

    return-void
.end method

.method public static synthetic e(Lcom/ironsource/Ya;Lcom/ironsource/w3$c;J)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ironsource/Ya;->a(Lcom/ironsource/Ya;Lcom/ironsource/w3$c;J)V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/C0;)V
    .locals 1

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    iget-object p1, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    const-string v0, "Received load success while paused not visible"

    invoke-virtual {p1, v0}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    const-string v1, "Loading a loaded ad"

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    .line 3
    iget-object p1, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    const-string v0, "Received load success while paused not visible"

    invoke-virtual {p1, v0}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public c()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ya;->d:Lcom/ironsource/Wf$a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/Wf$a;->a()V

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Ya;->b:Lcom/ironsource/c3;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Z)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    new-instance v1, Lcom/ironsource/Xa;

    invoke-direct {v1, v0}, Lcom/ironsource/Xa;-><init>(Lcom/ironsource/Va;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method

.method public d()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/ironsource/Ya;->d:Lcom/ironsource/Wf$a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/Wf$a;->a()V

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Ya;->a:Lcom/ironsource/Va;

    .line 4
    new-instance v1, Lcom/ironsource/ab;

    .line 5
    iget-object v2, p0, Lcom/ironsource/Ya;->b:Lcom/ironsource/c3;

    .line 6
    invoke-direct {v1, v0, v2}, Lcom/ironsource/ab;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;)V

    .line 7
    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method

.method public f()V
    .locals 0

    return-void
.end method
