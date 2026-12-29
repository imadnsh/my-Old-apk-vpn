.class public final LzG;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LOP1;


# instance fields
.field public c:LMd2;

.field public d:LB82;

.field public e:LeN0;

.field public f:Z

.field public g:Z

.field public h:Lvd1;

.field public i:Lq82;

.field public j:LZr0;

.field public k:LZa0;


# direct methods
.method public static u0(LeN0;Ljava/lang/String;Z)V
    .locals 5

    if-nez p2, :cond_0

    return-void

    :cond_0
    iget-object p2, p0, LeN0;->e:LR82;

    iget-object v0, p0, LeN0;->v:LjG;

    if-eqz p2, :cond_1

    new-instance v1, LSQ;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, LBA;

    const/4 v3, 0x1

    invoke-direct {v2, p1, v3}, LBA;-><init>(Ljava/lang/String;I)V

    const/4 p1, 0x2

    new-array p1, p1, [LfZ;

    const/4 v4, 0x0

    aput-object v1, p1, v4

    aput-object v2, p1, v3

    invoke-static {p1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iget-object p0, p0, LeN0;->d:Lgz2;

    invoke-virtual {p0, p1}, Lgz2;->j(Ljava/util/List;)LB82;

    move-result-object p0

    const/4 p1, 0x0

    invoke-virtual {p2, p1, p0}, LR82;->a(LB82;LB82;)V

    invoke-virtual {v0, p0}, LjG;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_1
    new-instance p0, LB82;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    invoke-static {p2, p2}, Lbv2;->g(II)J

    move-result-wide v1

    const/4 p2, 0x4

    invoke-direct {p0, p1, v1, v2, p2}, LB82;-><init>(Ljava/lang/String;JI)V

    invoke-virtual {v0, p0}, LjG;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final J(LYP1;)V
    .locals 10

    iget-boolean v0, p0, LzG;->g:Z

    iget-object v1, p0, LzG;->d:LB82;

    iget-object v1, v1, LB82;->a:Lwd;

    sget-object v2, LWP1;->a:[LqF0;

    sget-object v2, LUP1;->E:LXP1;

    sget-object v3, LWP1;->a:[LqF0;

    const/16 v4, 0x12

    aget-object v4, v3, v4

    invoke-interface {p1, v2, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-object v1, p0, LzG;->c:LMd2;

    iget-object v1, v1, LMd2;->a:Lwd;

    sget-object v2, LUP1;->F:LXP1;

    const/16 v4, 0x13

    aget-object v4, v3, v4

    invoke-interface {p1, v2, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-object v1, p0, LzG;->d:LB82;

    iget-wide v1, v1, LB82;->b:J

    sget-object v4, LUP1;->G:LXP1;

    const/16 v5, 0x14

    aget-object v5, v3, v5

    new-instance v5, Lv92;

    invoke-direct {v5, v1, v2}, Lv92;-><init>(J)V

    invoke-interface {p1, v4, v5}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    sget-object v1, LyV0;->q:LT8;

    sget-object v2, LUP1;->r:LXP1;

    const/16 v4, 0x9

    aget-object v4, v3, v4

    invoke-interface {p1, v2, v1}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-object v1, p0, LzG;->d:LB82;

    iget-object v1, v1, LB82;->a:Lwd;

    new-instance v2, Ly9;

    invoke-static {v1}, Landroid/view/autofill/AutofillValue;->forText(Ljava/lang/CharSequence;)Landroid/view/autofill/AutofillValue;

    move-result-object v1

    invoke-direct {v2, v1}, Ly9;-><init>(Landroid/view/autofill/AutofillValue;)V

    sget-object v1, LUP1;->s:LXP1;

    const/16 v4, 0xa

    aget-object v4, v3, v4

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v1, LxG;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LxG;-><init>(LzG;I)V

    sget-object v4, LJP1;->h:LXP1;

    new-instance v5, Lz2;

    const/4 v6, 0x0

    invoke-direct {v5, v6, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v4, v5}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-object v1, p0, LzG;->j:LZr0;

    iget v1, v1, LZr0;->d:I

    const/4 v4, 0x7

    const/4 v5, 0x6

    if-ne v1, v5, :cond_0

    sget-object v1, LiF;->a:LgF;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LgF;->d:LU8;

    invoke-static {p1, v1}, LWP1;->c(LYP1;LiF;)V

    goto :goto_1

    :cond_0
    if-ne v1, v4, :cond_1

    goto :goto_0

    :cond_1
    const/16 v7, 0x8

    if-ne v1, v7, :cond_2

    :goto_0
    sget-object v1, LiF;->a:LgF;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LgF;->c:LU8;

    invoke-static {p1, v1}, LWP1;->c(LYP1;LiF;)V

    goto :goto_1

    :cond_2
    const/4 v7, 0x4

    if-ne v1, v7, :cond_3

    sget-object v1, LiF;->a:LgF;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LgF;->v:LU8;

    invoke-static {p1, v1}, LWP1;->c(LYP1;LiF;)V

    :cond_3
    :goto_1
    iget-boolean v1, p0, LzG;->f:Z

    sget-object v7, LTi2;->a:LTi2;

    if-nez v1, :cond_4

    sget-object v1, LUP1;->i:LXP1;

    invoke-interface {p1, v1, v7}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_4
    if-eqz v0, :cond_5

    sget-object v1, LUP1;->K:LXP1;

    invoke-interface {p1, v1, v7}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_5
    iget-boolean v1, p0, LzG;->f:Z

    sget-object v7, LUP1;->N:LXP1;

    const/16 v8, 0x1a

    aget-object v3, v3, v8

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-interface {p1, v7, v3}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v3, LxG;

    const/4 v7, 0x1

    invoke-direct {v3, p0, v7}, LxG;-><init>(LzG;I)V

    invoke-static {p1, v3}, LWP1;->a(LYP1;Lkotlin/jvm/functions/Function1;)V

    const/4 v3, 0x2

    if-eqz v1, :cond_6

    new-instance v1, LxG;

    invoke-direct {v1, p0, v3}, LxG;-><init>(LzG;I)V

    sget-object v8, LJP1;->k:LXP1;

    new-instance v9, Lz2;

    invoke-direct {v9, v6, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v8, v9}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v1, LxG;

    invoke-direct {v1, p0, p1}, LxG;-><init>(LzG;LYP1;)V

    sget-object v8, LJP1;->o:LXP1;

    new-instance v9, Lz2;

    invoke-direct {v9, v6, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v8, v9}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_6
    new-instance v1, LyG;

    invoke-direct {v1, p0, v2}, LyG;-><init>(Ljava/lang/Object;I)V

    sget-object v2, LJP1;->j:LXP1;

    new-instance v8, Lz2;

    invoke-direct {v8, v6, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v8}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-object v1, p0, LzG;->j:LZr0;

    iget v1, v1, LZr0;->e:I

    new-instance v2, LwG;

    invoke-direct {v2, p0, v5}, LwG;-><init>(LzG;I)V

    sget-object v5, LUP1;->H:LXP1;

    new-instance v8, LYr0;

    invoke-direct {v8, v1}, LYr0;-><init>(I)V

    invoke-interface {p1, v5, v8}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    sget-object v1, LJP1;->p:LXP1;

    new-instance v5, Lz2;

    invoke-direct {v5, v6, v2}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v5}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v1, LwG;

    invoke-direct {v1, p0, v4}, LwG;-><init>(LzG;I)V

    sget-object v2, LJP1;->b:LXP1;

    new-instance v4, Lz2;

    invoke-direct {v4, v6, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v4}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    new-instance v1, LwG;

    invoke-direct {v1, p0, v7}, LwG;-><init>(LzG;I)V

    sget-object v2, LJP1;->c:LXP1;

    new-instance v4, Lz2;

    invoke-direct {v4, v6, v1}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v2, v4}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-object v1, p0, LzG;->d:LB82;

    iget-wide v1, v1, LB82;->b:J

    invoke-static {v1, v2}, Lv92;->c(J)Z

    move-result v1

    if-nez v1, :cond_7

    if-nez v0, :cond_7

    new-instance v0, LwG;

    invoke-direct {v0, p0, v3}, LwG;-><init>(LzG;I)V

    sget-object v1, LJP1;->q:LXP1;

    new-instance v2, Lz2;

    invoke-direct {v2, v6, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-boolean v0, p0, LzG;->f:Z

    if-eqz v0, :cond_7

    new-instance v0, LwG;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LwG;-><init>(LzG;I)V

    sget-object v1, LJP1;->r:LXP1;

    new-instance v2, Lz2;

    invoke-direct {v2, v6, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_7
    iget-boolean v0, p0, LzG;->f:Z

    if-eqz v0, :cond_8

    new-instance v0, LwG;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, LwG;-><init>(LzG;I)V

    sget-object v1, LJP1;->s:LXP1;

    new-instance v2, Lz2;

    invoke-direct {v2, v6, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_8
    return-void
.end method

.method public final q0()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
