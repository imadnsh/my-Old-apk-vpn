.class public final synthetic Lb82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:Le82;

.field public final synthetic b:Z

.field public final synthetic c:Ls31;


# direct methods
.method public synthetic constructor <init>(Le82;ZLs31;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb82;->a:Le82;

    iput-boolean p2, p0, Lb82;->b:Z

    iput-object p3, p0, Lb82;->c:Ls31;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lb82;->a:Le82;

    iget-object v1, v0, Le82;->f:LOl1;

    check-cast p1, Lh11;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, LfC;

    const p1, -0x7f685f60

    invoke-virtual {p2, p1}, LfC;->Y(I)V

    sget-object p1, LTC;->n:LD02;

    invoke-virtual {p2, p1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p1

    sget-object p3, LbJ0;->b:LbJ0;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-ne p1, p3, :cond_0

    move p1, v2

    goto :goto_0

    :cond_0
    move p1, v3

    :goto_0
    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LFg1;

    sget-object v4, LFg1;->a:LFg1;

    if-eq p3, v4, :cond_2

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    move p1, v3

    goto :goto_2

    :cond_2
    :goto_1
    move p1, v2

    :goto_2
    invoke-virtual {p2, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    sget-object v5, LWB;->a:LZ81;

    if-nez p3, :cond_3

    if-ne v4, v5, :cond_4

    :cond_3
    new-instance v4, LiX1;

    const/4 p3, 0x6

    invoke-direct {v4, v0, p3}, LiX1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-static {v4, p2}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object p3

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v5, :cond_5

    new-instance v4, Lcb;

    const/4 v6, 0x6

    invoke-direct {v4, p3, v6}, Lcb;-><init>(LV31;I)V

    new-instance p3, LFP;

    invoke-direct {p3, v4}, LFP;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p2, p3}, LfC;->j0(Ljava/lang/Object;)V

    move-object v4, p3

    :cond_5
    check-cast v4, LdO1;

    invoke-virtual {p2, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {p2, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr p3, v6

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez p3, :cond_6

    if-ne v6, v5, :cond_7

    :cond_6
    new-instance v6, Ld82;

    invoke-direct {v6, v4, v0}, Ld82;-><init>(LdO1;Le82;)V

    invoke-virtual {p2, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v6, Ld82;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LFg1;

    iget-boolean v1, p0, Lb82;->b:Z

    if-eqz v1, :cond_8

    iget-object v0, v0, Le82;->b:LKl1;

    invoke-virtual {v0}, LKl1;->h()F

    move-result v0

    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    if-nez v0, :cond_9

    :cond_8
    move v2, v3

    :cond_9
    iget-object v0, p0, Lb82;->c:Ls31;

    invoke-static {v6, p3, v2, p1, v0}, LRN1;->b(Ld82;LFg1;ZZLs31;)Lh11;

    move-result-object p1

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    return-object p1
.end method
