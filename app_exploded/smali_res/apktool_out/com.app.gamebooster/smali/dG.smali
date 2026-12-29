.class public final synthetic LdG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:LeN0;

.field public final synthetic b:Z

.field public final synthetic c:Ljt2;

.field public final synthetic d:Lq82;

.field public final synthetic e:LB82;

.field public final synthetic f:Lvd1;


# direct methods
.method public synthetic constructor <init>(LeN0;ZLjt2;Lq82;LB82;Lvd1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LdG;->a:LeN0;

    iput-boolean p2, p0, LdG;->b:Z

    iput-object p3, p0, LdG;->c:Ljt2;

    iput-object p4, p0, LdG;->d:Lq82;

    iput-object p5, p0, LdG;->e:LB82;

    iput-object p6, p0, LdG;->f:Lvd1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget-object v0, p0, LdG;->a:LeN0;

    iget-object v1, v0, LeN0;->o:LOl1;

    check-cast p1, LYI0;

    iput-object p1, v0, LeN0;->h:LYI0;

    invoke-virtual {v0}, LeN0;->d()Lf92;

    move-result-object v2

    if-eqz v2, :cond_0

    iput-object p1, v2, Lf92;->b:LYI0;

    :cond_0
    iget-boolean p1, p0, LdG;->b:Z

    if-eqz p1, :cond_5

    invoke-virtual {v0}, LeN0;->a()Loj0;

    move-result-object p1

    sget-object v2, Loj0;->b:Loj0;

    iget-object v3, p0, LdG;->d:Lq82;

    iget-object v5, p0, LdG;->e:LB82;

    const/4 v4, 0x0

    const/4 v6, 0x1

    if-ne p1, v2, :cond_2

    iget-object p1, v0, LeN0;->l:LOl1;

    invoke-virtual {p1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LdG;->c:Ljt2;

    check-cast p1, LQM0;

    iget-object p1, p1, LQM0;->a:LOl1;

    invoke-virtual {p1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {v3}, Lq82;->r()V

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Lq82;->o()V

    :goto_0
    invoke-static {v3, v6}, La61;->k0(Lq82;Z)Z

    move-result p1

    iget-object v2, v0, LeN0;->m:LOl1;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v2, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    invoke-static {v3, v4}, La61;->k0(Lq82;Z)Z

    move-result p1

    iget-object v2, v0, LeN0;->n:LOl1;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v2, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-wide v2, v5, LB82;->b:J

    invoke-static {v2, v3}, Lv92;->c(J)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v1, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, LeN0;->a()Loj0;

    move-result-object p1

    sget-object v2, Loj0;->c:Loj0;

    if-ne p1, v2, :cond_3

    invoke-static {v3, v6}, La61;->k0(Lq82;Z)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v1, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_3
    :goto_1
    iget-object v6, p0, LdG;->f:Lvd1;

    invoke-static {v0, v5, v6}, LCg2;->e0(LeN0;LB82;Lvd1;)V

    invoke-virtual {v0}, LeN0;->d()Lf92;

    move-result-object p1

    if-eqz p1, :cond_5

    iget-object v1, v0, LeN0;->e:LR82;

    if-eqz v1, :cond_5

    invoke-virtual {v0}, LeN0;->b()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p1, Lf92;->b:LYI0;

    if-eqz v0, :cond_5

    invoke-interface {v0}, LYI0;->k()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_2

    :cond_4
    iget-object v2, p1, Lf92;->c:LYI0;

    if-eqz v2, :cond_5

    iget-object v7, p1, Lf92;->a:Le92;

    new-instance v8, LJ72;

    const/4 p1, 0x0

    invoke-direct {v8, v0, p1}, LJ72;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Lsh0;->c0(LYI0;)LiE1;

    move-result-object v9

    invoke-interface {v0, v2, v4}, LYI0;->C(LYI0;Z)LiE1;

    move-result-object v10

    iget-object p1, v1, LR82;->a:LO82;

    iget-object p1, p1, LO82;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LR82;

    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object v4, v1, LR82;->b:LUo1;

    invoke-interface/range {v4 .. v10}, LUo1;->h(LB82;Lvd1;Le92;LJ72;LiE1;LiE1;)V

    :cond_5
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
