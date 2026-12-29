.class public final LtW;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LtW;",
        "Ll11;",
        "LzW;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final h:LEb;


# instance fields
.field public final a:LbW1;

.field public final b:Z

.field public final c:Ls31;

.field public final d:Z

.field public final e:LHe0;

.field public final f:LHe0;

.field public final g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LEb;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, LEb;-><init>(I)V

    sput-object v0, LtW;->h:LEb;

    return-void
.end method

.method public constructor <init>(LbW1;ZLs31;ZLHe0;LHe0;Z)V
    .locals 1

    sget-object v0, LFg1;->a:LFg1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LtW;->a:LbW1;

    iput-boolean p2, p0, LtW;->b:Z

    iput-object p3, p0, LtW;->c:Ls31;

    iput-boolean p4, p0, LtW;->d:Z

    iput-object p5, p0, LtW;->e:LHe0;

    iput-object p6, p0, LtW;->f:LHe0;

    iput-boolean p7, p0, LtW;->g:Z

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 5

    new-instance v0, LzW;

    sget-object v1, LFg1;->b:LFg1;

    sget-object v2, LtW;->h:LEb;

    iget-boolean v3, p0, LtW;->b:Z

    iget-object v4, p0, LtW;->c:Ls31;

    invoke-direct {v0, v2, v3, v4, v1}, LnW;-><init>(Lkotlin/jvm/functions/Function1;ZLs31;LFg1;)V

    iget-object v2, p0, LtW;->a:LbW1;

    iput-object v2, v0, LzW;->u:LbW1;

    iput-object v1, v0, LzW;->v:LFg1;

    iget-boolean v1, p0, LtW;->d:Z

    iput-boolean v1, v0, LzW;->w:Z

    iget-object v1, p0, LtW;->e:LHe0;

    iput-object v1, v0, LzW;->x:LHe0;

    iget-object v1, p0, LtW;->f:LHe0;

    iput-object v1, v0, LzW;->y:LHe0;

    iget-boolean v1, p0, LtW;->g:Z

    iput-boolean v1, v0, LzW;->z:Z

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    const-class v0, LtW;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_2

    goto :goto_0

    :cond_2
    check-cast p1, LtW;

    iget-object v0, p0, LtW;->a:LbW1;

    iget-object v1, p1, LtW;->a:LbW1;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    sget-object v0, LFg1;->a:LFg1;

    iget-boolean v0, p0, LtW;->b:Z

    iget-boolean v1, p1, LtW;->b:Z

    if-eq v0, v1, :cond_4

    goto :goto_0

    :cond_4
    iget-object v0, p0, LtW;->c:Ls31;

    iget-object v1, p1, LtW;->c:Ls31;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_0

    :cond_5
    iget-boolean v0, p0, LtW;->d:Z

    iget-boolean v1, p1, LtW;->d:Z

    if-eq v0, v1, :cond_6

    goto :goto_0

    :cond_6
    iget-object v0, p0, LtW;->e:LHe0;

    iget-object v1, p1, LtW;->e:LHe0;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_0

    :cond_7
    iget-object v0, p0, LtW;->f:LHe0;

    iget-object v1, p1, LtW;->f:LHe0;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_0

    :cond_8
    iget-boolean v0, p0, LtW;->g:Z

    iget-boolean p1, p1, LtW;->g:Z

    if-eq v0, p1, :cond_9

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_9
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LtW;->a:LbW1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    sget-object v2, LFg1;->b:LFg1;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-boolean v0, p0, LtW;->b:Z

    invoke-static {v2, v1, v0}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v2, p0, LtW;->c:Ls31;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-boolean v2, p0, LtW;->d:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v2, p0, LtW;->e:LHe0;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LtW;->f:LHe0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-boolean v1, p0, LtW;->g:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "draggable"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v0, "orientation"

    sget-object v1, LFg1;->b:LFg1;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LtW;->b:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "enabled"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LtW;->g:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "reverseDirection"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "interactionSource"

    iget-object v1, p0, LtW;->c:Ls31;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LtW;->d:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "startDragImmediately"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onDragStarted"

    iget-object v1, p0, LtW;->e:LHe0;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onDragStopped"

    iget-object v1, p0, LtW;->f:LHe0;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "state"

    iget-object v1, p0, LtW;->a:LbW1;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 6

    move-object v0, p1

    check-cast v0, LzW;

    sget-object v4, LFg1;->b:LFg1;

    iget-object p1, v0, LzW;->u:LbW1;

    iget-object v1, p0, LtW;->a:LbW1;

    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    const/4 v2, 0x1

    if-nez p1, :cond_0

    iput-object v1, v0, LzW;->u:LbW1;

    move p1, v2

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v1, v0, LzW;->v:LFg1;

    if-eq v1, v4, :cond_1

    iput-object v4, v0, LzW;->v:LFg1;

    move p1, v2

    :cond_1
    iget-boolean v1, v0, LzW;->z:Z

    iget-boolean v3, p0, LtW;->g:Z

    if-eq v1, v3, :cond_2

    iput-boolean v3, v0, LzW;->z:Z

    move v5, v2

    goto :goto_1

    :cond_2
    move v5, p1

    :goto_1
    iget-object p1, p0, LtW;->e:LHe0;

    iput-object p1, v0, LzW;->x:LHe0;

    iget-object p1, p0, LtW;->f:LHe0;

    iput-object p1, v0, LzW;->y:LHe0;

    iget-boolean p1, p0, LtW;->d:Z

    iput-boolean p1, v0, LzW;->w:Z

    sget-object v1, LtW;->h:LEb;

    iget-boolean v2, p0, LtW;->b:Z

    iget-object v3, p0, LtW;->c:Ls31;

    invoke-virtual/range {v0 .. v5}, LnW;->L0(Lkotlin/jvm/functions/Function1;ZLs31;LFg1;Z)V

    return-void
.end method
