.class public final synthetic LmG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:LeN0;

.field public final synthetic b:Z

.field public final synthetic c:LO82;

.field public final synthetic d:LB82;

.field public final synthetic e:LZr0;

.field public final synthetic f:Lvd1;

.field public final synthetic g:Lq82;

.field public final synthetic h:LSG;

.field public final synthetic i:Lxq;


# direct methods
.method public synthetic constructor <init>(LeN0;ZLO82;LB82;LZr0;Lvd1;Lq82;LSG;Lxq;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LmG;->a:LeN0;

    iput-boolean p2, p0, LmG;->b:Z

    iput-object p3, p0, LmG;->c:LO82;

    iput-object p4, p0, LmG;->d:LB82;

    iput-object p5, p0, LmG;->e:LZr0;

    iput-object p6, p0, LmG;->f:Lvd1;

    iput-object p7, p0, LmG;->g:Lq82;

    iput-object p8, p0, LmG;->h:LSG;

    iput-object p9, p0, LmG;->i:Lxq;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, Ldb0;

    iget-object v3, p0, LmG;->a:LeN0;

    invoke-virtual {v3}, LeN0;->b()Z

    move-result v0

    check-cast p1, Leb0;

    invoke-virtual {p1}, Leb0;->a()Z

    move-result v1

    if-ne v0, v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Leb0;->a()Z

    move-result v0

    iget-object v1, v3, LeN0;->f:LOl1;

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v1, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v3}, LeN0;->b()Z

    move-result v0

    iget-object v2, p0, LmG;->d:LB82;

    iget-object v5, p0, LmG;->f:Lvd1;

    if-eqz v0, :cond_1

    iget-boolean v0, p0, LmG;->b:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LmG;->c:LO82;

    iget-object v1, p0, LmG;->e:LZr0;

    invoke-static {v0, v3, v2, v1, v5}, LCg2;->n0(LO82;LeN0;LB82;LZr0;Lvd1;)V

    goto :goto_0

    :cond_1
    invoke-static {v3}, LCg2;->J(LeN0;)V

    :goto_0
    invoke-virtual {p1}, Leb0;->a()Z

    move-result v0

    const/4 v7, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v3}, LeN0;->d()Lf92;

    move-result-object v4

    if-eqz v4, :cond_2

    new-instance v0, LpG;

    const/4 v6, 0x0

    iget-object v1, p0, LmG;->i:Lxq;

    invoke-direct/range {v0 .. v6}, LpG;-><init>(Lxq;LB82;LeN0;Lf92;Lvd1;LyF;)V

    const/4 v1, 0x3

    iget-object v2, p0, LmG;->h:LSG;

    invoke-static {v2, v7, v7, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_2
    invoke-virtual {p1}, Leb0;->a()Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, LmG;->g:Lq82;

    invoke-virtual {p1, v7}, Lq82;->g(Lsd1;)V

    :cond_3
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
