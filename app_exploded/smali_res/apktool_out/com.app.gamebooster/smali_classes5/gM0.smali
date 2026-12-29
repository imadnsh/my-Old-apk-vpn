.class public final LgM0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LOP1;


# instance fields
.field public a:Lte0;

.field public b:LZL0;

.field public c:LFg1;

.field public d:Z

.field public e:LqN1;

.field public final f:LdM0;

.field public g:LdM0;


# direct methods
.method public constructor <init>(Lte0;LZL0;LFg1;Z)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, LgM0;->a:Lte0;

    iput-object p2, p0, LgM0;->b:LZL0;

    iput-object p3, p0, LgM0;->c:LFg1;

    iput-boolean p4, p0, LgM0;->d:Z

    new-instance p1, LdM0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LdM0;-><init>(LgM0;I)V

    iput-object p1, p0, LgM0;->f:LdM0;

    invoke-virtual {p0}, LgM0;->r0()V

    return-void
.end method


# virtual methods
.method public final J(LYP1;)V
    .locals 6

    invoke-static {p1}, LWP1;->g(LYP1;)V

    iget-object v0, p0, LgM0;->f:LdM0;

    sget-object v1, LUP1;->M:LXP1;

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-object v0, p0, LgM0;->c:LFg1;

    sget-object v1, LFg1;->a:LFg1;

    const-string v2, "scrollAxisRange"

    const/4 v3, 0x0

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LgM0;->e:LqN1;

    if-eqz v0, :cond_0

    sget-object v1, LUP1;->v:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    const/16 v4, 0xd

    aget-object v2, v2, v4

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_1
    iget-object v0, p0, LgM0;->e:LqN1;

    if-eqz v0, :cond_3

    sget-object v1, LUP1;->u:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    const/16 v4, 0xc

    aget-object v2, v2, v4

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :goto_0
    iget-object v0, p0, LgM0;->g:LdM0;

    if-eqz v0, :cond_2

    sget-object v1, LJP1;->f:LXP1;

    new-instance v2, Lz2;

    invoke-direct {v2, v3, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_2
    new-instance v0, LeM0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LeM0;-><init>(LgM0;I)V

    sget-object v1, LJP1;->C:LXP1;

    new-instance v2, Lz2;

    new-instance v4, LUc1;

    const/4 v5, 0x5

    invoke-direct {v4, v0, v5}, LUc1;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v2, v3, v4}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    iget-object v0, p0, LgM0;->b:LZL0;

    invoke-interface {v0}, LZL0;->c()Lpz;

    move-result-object v0

    sget-object v1, LUP1;->f:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    const/16 v3, 0x17

    aget-object v2, v2, v3

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-void

    :cond_3
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final r0()V
    .locals 4

    new-instance v0, LqN1;

    new-instance v1, LeM0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LeM0;-><init>(LgM0;I)V

    new-instance v2, LeM0;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, LeM0;-><init>(LgM0;I)V

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, LqN1;-><init>(Lte0;Lte0;Z)V

    iput-object v0, p0, LgM0;->e:LqN1;

    iget-boolean v0, p0, LgM0;->d:Z

    if-eqz v0, :cond_0

    new-instance v0, LdM0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LdM0;-><init>(LgM0;I)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, LgM0;->g:LdM0;

    return-void
.end method
