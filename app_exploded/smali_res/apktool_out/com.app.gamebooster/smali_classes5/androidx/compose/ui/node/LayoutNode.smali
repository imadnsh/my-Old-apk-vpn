.class public final Landroidx/compose/ui/node/LayoutNode;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHB;
.implements LKj1;
.implements LUB;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0003:\u0003\u0013\u0014\u0015J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00000\t8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00000\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u000b\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/ui/node/LayoutNode;",
        "LHB;",
        "LKj1;",
        "",
        "LUB;",
        "instance",
        "",
        "k",
        "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/String;",
        "",
        "getChildren$ui",
        "()Ljava/util/List;",
        "children",
        "Lk91;",
        "getOuterCoordinator$ui",
        "()Lk91;",
        "outerCoordinator",
        "getChildrenInfo",
        "childrenInfo",
        "sJ0",
        "rJ0",
        "tJ0",
        "ui"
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
.field public static final S:LBJ1;

.field public static final T:LqJ0;

.field public static final U:Lza;


# instance fields
.field public A:LbJ0;

.field public B:LBn2;

.field public C:LPC;

.field public D:LtJ0;

.field public E:LtJ0;

.field public F:Z

.field public final G:LqN;

.field public final H:LyJ0;

.field public I:LHJ0;

.field public J:Lk91;

.field public K:Z

.field public L:Lh11;

.field public M:Lh11;

.field public N:Lsb;

.field public O:Ltb;

.field public P:Z

.field public Q:I

.field public R:Z

.field public final a:Z

.field public b:I

.field public c:Z

.field public d:J

.field public e:J

.field public f:J

.field public g:Z

.field public h:Z

.field public i:Landroidx/compose/ui/node/LayoutNode;

.field public j:I

.field public final k:Lgz2;

.field public l:LX31;

.field public m:Z

.field public n:Landroidx/compose/ui/node/LayoutNode;

.field public o:LJj1;

.field public p:LEn2;

.field public q:I

.field public r:Z

.field public s:Z

.field public t:LKP1;

.field public u:Z

.field public final v:LX31;

.field public w:Z

.field public x:LnX0;

.field public y:LbA2;

.field public z:LcR;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LBJ1;

    const-string v1, "Undefined intrinsics block and it is required"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LBJ1;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/compose/ui/node/LayoutNode;->S:LBJ1;

    new-instance v0, LqJ0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/compose/ui/node/LayoutNode;->T:LqJ0;

    new-instance v0, Lza;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lza;-><init>(I)V

    sput-object v0, Landroidx/compose/ui/node/LayoutNode;->U:Lza;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    const/4 v0, 0x1

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    move p1, v0

    .line 1
    :goto_0
    sget-object v1, LNP1;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    move-result v0

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/LayoutNode;-><init>(ZI)V

    return-void
.end method

.method public constructor <init>(ZI)V
    .locals 4

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/ui/node/LayoutNode;->a:Z

    .line 5
    iput p2, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    const-wide p1, 0x7fffffff7fffffffL

    .line 6
    iput-wide p1, p0, Landroidx/compose/ui/node/LayoutNode;->d:J

    const-wide/16 v0, 0x0

    .line 7
    iput-wide v0, p0, Landroidx/compose/ui/node/LayoutNode;->e:J

    .line 8
    iput-wide p1, p0, Landroidx/compose/ui/node/LayoutNode;->f:J

    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Landroidx/compose/ui/node/LayoutNode;->g:Z

    .line 10
    new-instance p2, Lgz2;

    .line 11
    new-instance v0, LX31;

    const/16 v1, 0x10

    new-array v2, v1, [Landroidx/compose/ui/node/LayoutNode;

    invoke-direct {v0, v2}, LX31;-><init>([Ljava/lang/Object;)V

    .line 12
    new-instance v2, Lma;

    const/16 v3, 0x10

    invoke-direct {v2, p0, v3}, Lma;-><init>(Ljava/lang/Object;I)V

    const/16 v3, 0x19

    invoke-direct {p2, v3, v0, v2}, Lgz2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    .line 13
    new-instance p2, LX31;

    new-array v0, v1, [Landroidx/compose/ui/node/LayoutNode;

    invoke-direct {p2, v0}, LX31;-><init>([Ljava/lang/Object;)V

    .line 14
    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->v:LX31;

    .line 15
    iput-boolean p1, p0, Landroidx/compose/ui/node/LayoutNode;->w:Z

    .line 16
    sget-object p2, Landroidx/compose/ui/node/LayoutNode;->S:LBJ1;

    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->x:LnX0;

    .line 17
    sget-object p2, LxJ0;->a:LdR;

    .line 18
    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    .line 19
    sget-object p2, LbJ0;->a:LbJ0;

    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    .line 20
    sget-object p2, Landroidx/compose/ui/node/LayoutNode;->T:LqJ0;

    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->B:LBn2;

    .line 21
    sget-object p2, LPC;->T8:LOC;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    sget-object p2, LOC;->b:Lrn1;

    .line 23
    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->C:LPC;

    .line 24
    sget-object p2, LtJ0;->c:LtJ0;

    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    .line 25
    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->E:LtJ0;

    .line 26
    new-instance p2, LqN;

    invoke-direct {p2, p0}, LqN;-><init>(Landroidx/compose/ui/node/LayoutNode;)V

    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    .line 27
    new-instance p2, LyJ0;

    invoke-direct {p2, p0}, LyJ0;-><init>(Landroidx/compose/ui/node/LayoutNode;)V

    iput-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    .line 28
    iput-boolean p1, p0, Landroidx/compose/ui/node/LayoutNode;->K:Z

    .line 29
    sget-object p1, Le11;->a:Le11;

    iput-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->L:Lh11;

    return-void
.end method

.method public static W(Landroidx/compose/ui/node/LayoutNode;ZI)V
    .locals 4

    and-int/lit8 v0, p2, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move p1, v1

    :cond_0
    and-int/lit8 v0, p2, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    move v0, v2

    goto :goto_0

    :cond_1
    move v0, v1

    :goto_0
    and-int/lit8 p2, p2, 0x4

    if-eqz p2, :cond_2

    move v1, v2

    :cond_2
    iget-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p2, :cond_3

    goto :goto_1

    :cond_3
    const-string p2, "Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope"

    invoke-static {p2}, Lsw0;->b(Ljava/lang/String;)V

    :goto_1
    iget-object p2, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-nez p2, :cond_4

    goto :goto_4

    :cond_4
    iget-boolean v3, p0, Landroidx/compose/ui/node/LayoutNode;->r:Z

    if-nez v3, :cond_b

    iget-boolean v3, p0, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-nez v3, :cond_b

    check-cast p2, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p2, p0, v2, p1, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->x(Landroidx/compose/ui/node/LayoutNode;ZZZ)V

    if-eqz v1, :cond_b

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object p0, p0, LyJ0;->q:LeU0;

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p0, p0, LeU0;->f:LyJ0;

    iget-object p2, p0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    iget-object p0, p0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    if-eqz p2, :cond_b

    sget-object v0, LtJ0;->c:LtJ0;

    if-eq p0, v0, :cond_b

    :goto_2
    iget-object v0, p2, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    if-ne v0, p0, :cond_6

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    move-object p2, v0

    goto :goto_2

    :cond_6
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_9

    if-ne p0, v2, :cond_8

    iget-object p0, p2, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p0, :cond_7

    invoke-virtual {p2, p1}, Landroidx/compose/ui/node/LayoutNode;->V(Z)V

    return-void

    :cond_7
    invoke-virtual {p2, p1}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    return-void

    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Intrinsics isn\'t used by the parent"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_9
    iget-object p0, p2, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    const/4 v0, 0x6

    if-eqz p0, :cond_a

    invoke-static {p2, p1, v0}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    return-void

    :cond_a
    invoke-static {p2, p1, v0}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :cond_b
    :goto_4
    return-void
.end method

.method public static Y(Landroidx/compose/ui/node/LayoutNode;ZI)V
    .locals 4

    and-int/lit8 v0, p2, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move p1, v1

    :cond_0
    and-int/lit8 v0, p2, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    move v0, v2

    goto :goto_0

    :cond_1
    move v0, v1

    :goto_0
    and-int/lit8 p2, p2, 0x4

    if-eqz p2, :cond_2

    move p2, v2

    goto :goto_1

    :cond_2
    move p2, v1

    :goto_1
    iget-boolean v3, p0, Landroidx/compose/ui/node/LayoutNode;->r:Z

    if-nez v3, :cond_8

    iget-boolean v3, p0, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-nez v3, :cond_8

    iget-object v3, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-nez v3, :cond_3

    goto :goto_4

    :cond_3
    check-cast v3, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v3, p0, v1, p1, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->x(Landroidx/compose/ui/node/LayoutNode;ZZZ)V

    if-eqz p2, :cond_8

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object p0, p0, LyJ0;->p:LmX0;

    iget-object p0, p0, LmX0;->f:LyJ0;

    iget-object p2, p0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p2

    iget-object p0, p0, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    if-eqz p2, :cond_8

    sget-object v0, LtJ0;->c:LtJ0;

    if-eq p0, v0, :cond_8

    :goto_2
    iget-object v0, p2, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    if-ne v0, p0, :cond_5

    invoke-virtual {p2}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    move-object p2, v0

    goto :goto_2

    :cond_5
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_7

    if-ne p0, v2, :cond_6

    invoke-virtual {p2, p1}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    return-void

    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Intrinsics isn\'t used by the parent"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_7
    const/4 p0, 0x6

    invoke-static {p2, p1, p0}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :cond_8
    :goto_4
    return-void
.end method

.method public static Z(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 4

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v1, v0, LyJ0;->d:LrJ0;

    sget-object v2, LuJ0;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_4

    iget-boolean v1, v0, LyJ0;->e:Z

    const/4 v3, 0x6

    if-eqz v1, :cond_0

    invoke-static {p0, v2, v3}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    return-void

    :cond_0
    iget-boolean v0, v0, LyJ0;->f:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0, v2}, Landroidx/compose/ui/node/LayoutNode;->V(Z)V

    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->r()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p0, v2, v3}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    return-void

    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->q()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0, v2}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V

    :cond_3
    return-void

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unexpected state "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, LyJ0;->d:LrJ0;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private final k(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot insert "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " because it already has a parent or an owner. This tree: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Landroidx/compose/ui/node/LayoutNode;->h(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " Other tree: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->n:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p1, :cond_0

    invoke-virtual {p1, v1}, Landroidx/compose/ui/node/LayoutNode;->h(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public final A()LX31;
    .locals 5

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->w:Z

    iget-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->v:LX31;

    if-eqz v0, :cond_0

    invoke-virtual {v1}, LX31;->h()V

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget v2, v1, LX31;->c:I

    invoke-virtual {v1, v2, v0}, LX31;->c(ILX31;)V

    iget-object v0, v1, LX31;->a:[Ljava/lang/Object;

    iget v2, v1, LX31;->c:I

    sget-object v3, Landroidx/compose/ui/node/LayoutNode;->U:Lza;

    const/4 v4, 0x0

    invoke-static {v0, v3, v4, v2}, Lli;->L0([Ljava/lang/Object;Ljava/util/Comparator;II)V

    iput-boolean v4, p0, Landroidx/compose/ui/node/LayoutNode;->w:Z

    :cond_0
    return-object v1
.end method

.method public final B()LX31;
    .locals 1

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->i0()V

    iget v0, p0, Landroidx/compose/ui/node/LayoutNode;->j:I

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    iget-object v0, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    return-object v0

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->l:LX31;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final C(JLkk0;IZ)V
    .locals 9

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v0

    sget-object v1, Lk91;->M:LBI1;

    invoke-virtual {v0, p1, p2}, Lk91;->R0(J)J

    move-result-wide v4

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v2

    sget-object v3, Lk91;->P:Le91;

    move-object v6, p3

    move v7, p4

    move v8, p5

    invoke-virtual/range {v2 .. v8}, Lk91;->Z0(Lg91;JLkk0;IZ)V

    return-void
.end method

.method public final D(ILandroidx/compose/ui/node/LayoutNode;)V
    .locals 2

    iget-object v0, p2, Landroidx/compose/ui/node/LayoutNode;->n:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v0, :cond_1

    iget-object v0, p2, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0, p2}, Landroidx/compose/ui/node/LayoutNode;->k(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    :goto_0
    iput-object p0, p2, Landroidx/compose/ui/node/LayoutNode;->n:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    iget-object v1, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, LX31;

    invoke-virtual {v1, p1, p2}, LX31;->a(ILjava/lang/Object;)V

    iget-object p1, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast p1, Lma;

    invoke-virtual {p1}, Lma;->invoke()Ljava/lang/Object;

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->R()V

    iget-boolean p1, p2, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-eqz p1, :cond_2

    iget p1, p0, Landroidx/compose/ui/node/LayoutNode;->j:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Landroidx/compose/ui/node/LayoutNode;->j:I

    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->I()V

    iget-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz p1, :cond_3

    invoke-virtual {p2, p1}, Landroidx/compose/ui/node/LayoutNode;->c(LJj1;)V

    :cond_3
    iget-object p1, p2, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget p1, p1, LyJ0;->l:I

    if-lez p1, :cond_4

    iget-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget v0, p1, LyJ0;->l:I

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p1, v0}, LyJ0;->d(I)V

    :cond_4
    iget p1, p2, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-lez p1, :cond_5

    iget p1, p0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/LayoutNode;->d0(I)V

    :cond_5
    return-void
.end method

.method public final E()V
    .locals 4

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->K:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->d:Ljava/lang/Object;

    check-cast v0, LCw0;

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v1

    iget-object v1, v1, Lk91;->q:Lk91;

    const/4 v2, 0x0

    iput-object v2, p0, Landroidx/compose/ui/node/LayoutNode;->J:Lk91;

    :goto_0
    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    if-eqz v0, :cond_0

    iget-object v3, v0, Lk91;->L:LFj1;

    goto :goto_1

    :cond_0
    move-object v3, v2

    :goto_1
    if-eqz v3, :cond_1

    iput-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->J:Lk91;

    goto :goto_2

    :cond_1
    if-eqz v0, :cond_2

    iget-object v0, v0, Lk91;->q:Lk91;

    goto :goto_0

    :cond_2
    move-object v0, v2

    goto :goto_0

    :cond_3
    :goto_2
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->J:Lk91;

    if-eqz v0, :cond_5

    iget-object v1, v0, Lk91;->L:LFj1;

    if-eqz v1, :cond_4

    goto :goto_3

    :cond_4
    const-string v0, "layer was not set"

    invoke-static {v0}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0

    :cond_5
    :goto_3
    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lk91;->b1()V

    return-void

    :cond_6
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->E()V

    :cond_7
    return-void
.end method

.method public final F()V
    .locals 4

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v0

    iget-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v2, v1, LqN;->d:Ljava/lang/Object;

    check-cast v2, LCw0;

    :goto_0
    if-eq v0, v2, :cond_1

    const-string v3, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    invoke-static {v0, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LpJ0;

    iget-object v3, v0, Lk91;->L:LFj1;

    if-eqz v3, :cond_0

    invoke-interface {v3}, LFj1;->invalidate()V

    :cond_0
    iget-object v0, v0, Lk91;->p:Lk91;

    goto :goto_0

    :cond_1
    iget-object v0, v1, LqN;->d:Ljava/lang/Object;

    check-cast v0, LCw0;

    iget-object v0, v0, Lk91;->L:LFj1;

    if-eqz v0, :cond_2

    invoke-interface {v0}, LFj1;->invalidate()V

    :cond_2
    return-void
.end method

.method public final G()V
    .locals 3

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    :cond_0
    return-void

    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    const/4 v1, 0x7

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-static {p0, v2, v1}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    return-void

    :cond_2
    invoke-static {p0, v2, v1}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    return-void
.end method

.method public final H()V
    .locals 5

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->u:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->c:Ljava/lang/Object;

    check-cast v0, Ld91;

    invoke-virtual {v0}, Lg11;->getChild$ui()Lg11;

    move-result-object v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->M:Lh11;

    if-eqz v0, :cond_2

    :goto_0
    iput-boolean v1, p0, Landroidx/compose/ui/node/LayoutNode;->s:Z

    return-void

    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->t:LKP1;

    iput-boolean v1, p0, Landroidx/compose/ui/node/LayoutNode;->u:Z

    new-instance v1, LYE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, LKP1;

    invoke-direct {v2}, LKP1;-><init>()V

    iput-object v2, v1, LYE1;->a:Ljava/lang/Object;

    invoke-static {p0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v2

    invoke-interface {v2}, LJj1;->getSnapshotObserver()LMj1;

    move-result-object v2

    new-instance v3, Lf3;

    const/16 v4, 0xb

    invoke-direct {v3, v4, p0, v1}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v4, v2, LMj1;->d:LLj1;

    iget-object v2, v2, LMj1;->a:LnX1;

    invoke-virtual {v2, p0, v4, v3}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    const/4 v2, 0x0

    iput-boolean v2, p0, Landroidx/compose/ui/node/LayoutNode;->u:Z

    iget-object v1, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v1, LKP1;

    iput-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->t:LKP1;

    iput-boolean v2, p0, Landroidx/compose/ui/node/LayoutNode;->s:Z

    invoke-static {p0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getSemanticsOwner()LTP1;

    move-result-object v2

    invoke-virtual {v2, p0, v0}, LTP1;->b(Landroidx/compose/ui/node/LayoutNode;LKP1;)V

    check-cast v1, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->z()V

    return-void
.end method

.method public final I()V
    .locals 1

    iget v0, p0, Landroidx/compose/ui/node/LayoutNode;->j:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->m:Z

    :cond_0
    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->n:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->I()V

    :cond_1
    return-void
.end method

.method public final J()Z
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final K()Z
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget-boolean v0, v0, LmX0;->r:Z

    return v0
.end method

.method public final L()Ljava/lang/Boolean;
    .locals 2

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->q:LeU0;

    if-eqz v0, :cond_1

    iget-object v0, v0, LeU0;->p:LcU0;

    sget-object v1, LcU0;->c:LcU0;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final M()V
    .locals 6

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v1, LtJ0;->c:LtJ0;

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->g()V

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->q:LeU0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v1, 0x1

    const/4 v2, 0x0

    :try_start_0
    iput-boolean v1, v0, LeU0;->g:Z

    iget-boolean v3, v0, LeU0;->k:Z

    if-nez v3, :cond_1

    const-string v3, "replace() called on item that was not placed"

    invoke-static {v3}, Lsw0;->b(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_1
    :goto_0
    iput-boolean v2, v0, LeU0;->A:Z

    iget-object v3, v0, LeU0;->p:LcU0;

    sget-object v4, LcU0;->c:LcU0;

    if-eq v3, v4, :cond_2

    goto :goto_1

    :cond_2
    move v1, v2

    :goto_1
    iget-wide v3, v0, LeU0;->n:J

    iget-object v5, v0, LeU0;->o:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v3, v4, v5}, LeU0;->z0(JLkotlin/jvm/functions/Function1;)V

    if-eqz v1, :cond_3

    iget-boolean v1, v0, LeU0;->A:Z

    if-nez v1, :cond_3

    iget-object v1, v0, LeU0;->f:LyJ0;

    iget-object v1, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {v1, v2}, Landroidx/compose/ui/node/LayoutNode;->V(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_3
    iput-boolean v2, v0, LeU0;->g:Z

    return-void

    :goto_2
    iput-boolean v2, v0, LeU0;->g:Z

    throw v1
.end method

.method public final N(III)V
    .locals 6

    if-ne p1, p2, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-ge v0, p3, :cond_3

    if-le p1, p2, :cond_1

    add-int v1, p1, v0

    goto :goto_1

    :cond_1
    move v1, p1

    :goto_1
    if-le p1, p2, :cond_2

    add-int v2, p2, v0

    goto :goto_2

    :cond_2
    add-int v2, p2, p3

    add-int/lit8 v2, v2, -0x2

    :goto_2
    iget-object v3, p0, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    iget-object v4, v3, Lgz2;->b:Ljava/lang/Object;

    check-cast v4, LX31;

    iget-object v5, v3, Lgz2;->c:Ljava/lang/Object;

    check-cast v5, Lma;

    invoke-virtual {v4, v1}, LX31;->l(I)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v5}, Lma;->invoke()Ljava/lang/Object;

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    iget-object v3, v3, Lgz2;->b:Ljava/lang/Object;

    check-cast v3, LX31;

    invoke-virtual {v3, v2, v1}, LX31;->a(ILjava/lang/Object;)V

    invoke-virtual {v5}, Lma;->invoke()Ljava/lang/Object;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->R()V

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->I()V

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    return-void
.end method

.method public final O(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 4

    iget-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget v0, v0, LyJ0;->l:I

    if-lez v0, :cond_0

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget v1, v0, LyJ0;->l:I

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, LyJ0;->d(I)V

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->i()V

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p1, Landroidx/compose/ui/node/LayoutNode;->n:Landroidx/compose/ui/node/LayoutNode;

    iget v1, p1, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-lez v1, :cond_2

    iget v1, p0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {p0, v1}, Landroidx/compose/ui/node/LayoutNode;->d0(I)V

    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v1

    iput-object v0, v1, Lk91;->q:Lk91;

    iget-boolean v1, p1, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-eqz v1, :cond_3

    iget v1, p0, Landroidx/compose/ui/node/LayoutNode;->j:I

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Landroidx/compose/ui/node/LayoutNode;->j:I

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    iget-object p1, p1, Lgz2;->b:Ljava/lang/Object;

    check-cast p1, LX31;

    iget-object v1, p1, LX31;->a:[Ljava/lang/Object;

    iget p1, p1, LX31;->c:I

    const/4 v2, 0x0

    :goto_0
    if-ge v2, p1, :cond_3

    aget-object v3, v1, v2

    check-cast v3, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v3

    iput-object v0, v3, Lk91;->q:Lk91;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->I()V

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->R()V

    return-void
.end method

.method public final P()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->g:Z

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LJj1;->getRectManager()LkE1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, LkE1;->d(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_0
    return-void
.end method

.method public final Q()Z
    .locals 1

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v0

    return v0
.end method

.method public final R()V
    .locals 1

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->R()V

    :cond_0
    return-void

    :cond_1
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->w:Z

    return-void
.end method

.method public final S()V
    .locals 4

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    iget-object v1, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, LX31;

    iget-object v2, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v2, LX31;

    iget v1, v1, LX31;->c:I

    add-int/lit8 v1, v1, -0x1

    :goto_0
    const/4 v3, -0x1

    if-ge v3, v1, :cond_0

    iget-object v3, v2, LX31;->a:[Ljava/lang/Object;

    aget-object v3, v3, v1

    check-cast v3, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p0, v3}, Landroidx/compose/ui/node/LayoutNode;->O(Landroidx/compose/ui/node/LayoutNode;)V

    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, LX31;->h()V

    iget-object v0, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, Lma;

    invoke-virtual {v0}, Lma;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public final T(II)V
    .locals 2

    if-ltz p2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "count ("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ") must be greater than 0"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->a(Ljava/lang/String;)V

    :goto_0
    add-int/2addr p2, p1

    add-int/lit8 p2, p2, -0x1

    if-gt p1, p2, :cond_1

    :goto_1
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    iget-object v1, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, LX31;

    iget-object v1, v1, LX31;->a:[Ljava/lang/Object;

    aget-object v1, v1, p2

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {p0, v1}, Landroidx/compose/ui/node/LayoutNode;->O(Landroidx/compose/ui/node/LayoutNode;)V

    iget-object v1, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v1, LX31;

    invoke-virtual {v1, p2}, LX31;->l(I)Ljava/lang/Object;

    move-result-object v1

    iget-object v0, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, Lma;

    invoke-virtual {v0}, Lma;->invoke()Ljava/lang/Object;

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    if-eq p2, p1, :cond_1

    add-int/lit8 p2, p2, -0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public final U()V
    .locals 8

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v1, LtJ0;->c:LtJ0;

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->g()V

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget-object v1, v0, LmX0;->f:LyJ0;

    const/4 v2, 0x0

    const/4 v3, 0x1

    :try_start_0
    iput-boolean v3, v0, LmX0;->g:Z

    iget-boolean v3, v0, LmX0;->k:Z

    if-nez v3, :cond_1

    const-string v3, "replace called on unplaced item"

    invoke-static {v3}, Lsw0;->b(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception v3

    goto :goto_1

    :cond_1
    :goto_0
    iget-boolean v3, v0, LmX0;->r:Z

    iget-wide v4, v0, LmX0;->m:J

    iget v6, v0, LmX0;->o:F

    iget-object v7, v0, LmX0;->n:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v4, v5, v6, v7}, LmX0;->z0(JFLkotlin/jvm/functions/Function1;)V

    if-eqz v3, :cond_2

    iget-boolean v3, v0, LmX0;->E:Z

    if-nez v3, :cond_2

    iget-object v3, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v3, v2}, Landroidx/compose/ui/node/LayoutNode;->X(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    iput-boolean v2, v0, LmX0;->g:Z

    return-void

    :goto_1
    :try_start_1
    iget-object v1, v1, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v1, v3}, Landroidx/compose/ui/node/LayoutNode;->b0(Ljava/lang/Throwable;)V

    const/4 v1, 0x0

    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v1

    iput-boolean v2, v0, LmX0;->g:Z

    throw v1
.end method

.method public final V(Z)V
    .locals 2

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0, p0, v1, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->y(Landroidx/compose/ui/node/LayoutNode;ZZ)V

    :cond_0
    return-void
.end method

.method public final X(Z)V
    .locals 2

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0, p0, v1, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->y(Landroidx/compose/ui/node/LayoutNode;ZZ)V

    :cond_0
    return-void
.end method

.method public final a()V
    .locals 4

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->p:LEn2;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lyb;->a()V

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->I:LHJ0;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, LHJ0;->i(Z)V

    :cond_1
    iput-boolean v1, p0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    move-object v1, v0

    :goto_0
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v1}, Lg11;->reset$ui()V

    :cond_2
    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    goto :goto_0

    :cond_3
    move-object v1, v0

    :goto_1
    if-eqz v1, :cond_5

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-virtual {v1}, Lg11;->runDetachLifecycle$ui()V

    :cond_4
    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    goto :goto_1

    :cond_5
    :goto_2
    if-eqz v0, :cond_7

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-virtual {v0}, Lg11;->markAsDetached$ui()V

    :cond_6
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto :goto_2

    :cond_7
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_8

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->t:LKP1;

    iput-boolean v1, p0, Landroidx/compose/ui/node/LayoutNode;->s:Z

    :cond_8
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v0, :cond_9

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v0, v0, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    if-eqz v0, :cond_9

    iget-object v2, v0, La8;->h:Lq31;

    iget v3, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v2, v3}, Lq31;->e(I)Z

    move-result v2

    if-eqz v2, :cond_9

    iget-object v2, v0, La8;->a:LT41;

    iget-object v0, v0, La8;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iget v3, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v2, v0, v3, v1}, LT41;->y(Landroid/view/View;IZ)V

    :cond_9
    return-void
.end method

.method public final a0()V
    .locals 6

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v3, v1, v2

    check-cast v3, Landroidx/compose/ui/node/LayoutNode;

    iget-object v4, v3, Landroidx/compose/ui/node/LayoutNode;->E:LtJ0;

    iput-object v4, v3, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v5, LtJ0;->c:LtJ0;

    if-eq v4, v5, :cond_0

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->a0()V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final b(Lh11;)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    const/16 v7, 0x10

    invoke-virtual {v2, v7}, LqN;->e(I)Z

    move-result v8

    iget-object v3, v2, LqN;->f:Ljava/lang/Object;

    move-object v9, v3

    check-cast v9, Lw52;

    const/16 v10, 0x400

    invoke-virtual {v2, v10}, LqN;->e(I)Z

    move-result v11

    iput-object v1, v0, Landroidx/compose/ui/node/LayoutNode;->L:Lh11;

    iget-object v3, v2, LqN;->d:Ljava/lang/Object;

    check-cast v3, LCw0;

    iget-object v4, v2, LqN;->b:Ljava/lang/Object;

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    iget-object v5, v2, LqN;->g:Ljava/lang/Object;

    check-cast v5, Lg11;

    iget-object v6, v2, LqN;->c:Ljava/lang/Object;

    move-object v12, v6

    check-cast v12, Ld91;

    if-eq v5, v12, :cond_0

    goto :goto_0

    :cond_0
    const-string v5, "padChain called on already padded chain"

    invoke-static {v5}, Lsw0;->b(Ljava/lang/String;)V

    :goto_0
    iget-object v5, v2, LqN;->g:Ljava/lang/Object;

    check-cast v5, Lg11;

    invoke-virtual {v5, v12}, Lg11;->setParent$ui(Lg11;)V

    invoke-virtual {v12, v5}, Lg11;->setChild$ui(Lg11;)V

    iget-object v5, v2, LqN;->h:Ljava/lang/Object;

    check-cast v5, LX31;

    if-eqz v5, :cond_1

    iget v6, v5, LX31;->c:I

    goto :goto_1

    :cond_1
    const/4 v6, 0x0

    :goto_1
    iget-object v14, v2, LqN;->i:Ljava/lang/Object;

    check-cast v14, LX31;

    if-nez v14, :cond_2

    new-instance v14, LX31;

    new-array v15, v7, [Lf11;

    invoke-direct {v14, v15}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_2
    iget-object v15, v2, LqN;->j:Ljava/lang/Object;

    check-cast v15, LX31;

    invoke-virtual {v15, v1}, LX31;->b(Ljava/lang/Object;)V

    const/16 v16, 0x0

    :goto_2
    iget v1, v15, LX31;->c:I

    if-eqz v1, :cond_6

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v15, v1}, LX31;->l(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lh11;

    instance-of v13, v1, LyA;

    if-eqz v13, :cond_3

    check-cast v1, LyA;

    iget-object v13, v1, LyA;->b:Lh11;

    invoke-virtual {v15, v13}, LX31;->b(Ljava/lang/Object;)V

    iget-object v1, v1, LyA;->a:Lh11;

    invoke-virtual {v15, v1}, LX31;->b(Ljava/lang/Object;)V

    goto :goto_4

    :cond_3
    instance-of v13, v1, Lf11;

    if-eqz v13, :cond_4

    invoke-virtual {v14, v1}, LX31;->b(Ljava/lang/Object;)V

    goto :goto_4

    :cond_4
    if-nez v16, :cond_5

    new-instance v13, Lt7;

    const/16 v10, 0x1d

    invoke-direct {v13, v14, v10}, Lt7;-><init>(Ljava/lang/Object;I)V

    move-object/from16 v16, v13

    goto :goto_3

    :cond_5
    move-object/from16 v13, v16

    :goto_3
    invoke-interface {v1, v13}, Lh11;->all(Lkotlin/jvm/functions/Function1;)Z

    :goto_4
    const/16 v10, 0x400

    goto :goto_2

    :cond_6
    iget v1, v14, LX31;->c:I

    const-string v13, "expected prior modifier list to be non-empty"

    if-ne v1, v6, :cond_11

    invoke-virtual {v12}, Lg11;->getChild$ui()Lg11;

    move-result-object v1

    move-object v3, v2

    const/4 v2, 0x0

    :goto_5
    if-eqz v1, :cond_c

    if-ge v2, v6, :cond_c

    if-eqz v5, :cond_b

    const/16 v16, 0x2

    iget-object v10, v5, LX31;->a:[Ljava/lang/Object;

    aget-object v10, v10, v2

    check-cast v10, Lf11;

    iget-object v7, v14, LX31;->a:[Ljava/lang/Object;

    aget-object v7, v7, v2

    check-cast v7, Lf11;

    invoke-static {v10, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_7

    move-object/from16 v18, v3

    move/from16 v3, v16

    goto :goto_6

    :cond_7
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v15

    move-object/from16 v18, v3

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    if-ne v15, v3, :cond_8

    const/4 v3, 0x1

    goto :goto_6

    :cond_8
    const/4 v3, 0x0

    :goto_6
    if-eqz v3, :cond_a

    const/4 v15, 0x1

    if-eq v3, v15, :cond_9

    goto :goto_7

    :cond_9
    invoke-static {v10, v7, v1}, LqN;->i(Lf11;Lf11;Lg11;)V

    :goto_7
    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object v1

    add-int/lit8 v2, v2, 0x1

    move-object/from16 v3, v18

    const/16 v7, 0x10

    goto :goto_5

    :cond_a
    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    goto :goto_8

    :cond_b
    invoke-static {v13}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v1

    throw v1

    :cond_c
    move-object/from16 v18, v3

    const/16 v16, 0x2

    :goto_8
    if-ge v2, v6, :cond_10

    if-eqz v5, :cond_f

    if-eqz v1, :cond_e

    iget-object v3, v4, Landroidx/compose/ui/node/LayoutNode;->M:Lh11;

    if-eqz v3, :cond_d

    const/16 v17, 0x1

    :goto_9
    const/4 v15, 0x1

    goto :goto_a

    :cond_d
    const/16 v17, 0x0

    goto :goto_9

    :goto_a
    xor-int/lit8 v6, v17, 0x1

    move-object v3, v5

    move-object v4, v14

    const/4 v7, 0x0

    move-object v5, v1

    move-object/from16 v1, v18

    invoke-virtual/range {v1 .. v6}, LqN;->g(ILX31;LX31;Lg11;Z)V

    move-object v5, v3

    move-object v5, v12

    :goto_b
    const/4 v15, 0x1

    goto/16 :goto_13

    :cond_e
    const-string v1, "structuralUpdate requires a non-null tail"

    invoke-static {v1}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v1

    throw v1

    :cond_f
    invoke-static {v13}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v1

    throw v1

    :cond_10
    move-object/from16 v2, v18

    const/4 v7, 0x0

    goto/16 :goto_10

    :cond_11
    const/4 v7, 0x0

    const/16 v16, 0x2

    iget-object v10, v4, Landroidx/compose/ui/node/LayoutNode;->M:Lh11;

    if-eqz v10, :cond_14

    if-nez v6, :cond_14

    move-object v3, v12

    const/4 v1, 0x0

    :goto_c
    iget v4, v14, LX31;->c:I

    if-ge v1, v4, :cond_12

    iget-object v4, v14, LX31;->a:[Ljava/lang/Object;

    aget-object v4, v4, v1

    check-cast v4, Lf11;

    invoke-static {v4, v3}, LqN;->c(Lf11;Lg11;)Lg11;

    move-result-object v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_c

    :cond_12
    invoke-virtual {v9}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    const/4 v3, 0x0

    :goto_d
    if-eqz v1, :cond_13

    if-eq v1, v12, :cond_13

    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v1, v3}, Lg11;->setAggregateChildKindSet$ui(I)V

    invoke-virtual {v1}, Lg11;->getParent$ui()Lg11;

    move-result-object v1

    goto :goto_d

    :cond_13
    move-object v1, v2

    move-object v3, v5

    move-object v5, v12

    move-object v4, v14

    goto :goto_b

    :cond_14
    if-nez v1, :cond_18

    if-eqz v5, :cond_17

    invoke-virtual {v12}, Lg11;->getChild$ui()Lg11;

    move-result-object v1

    const/4 v6, 0x0

    :goto_e
    if-eqz v1, :cond_15

    iget v10, v5, LX31;->c:I

    if-ge v6, v10, :cond_15

    invoke-static {v1}, LqN;->d(Lg11;)Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->getChild$ui()Lg11;

    move-result-object v1

    add-int/lit8 v6, v6, 0x1

    goto :goto_e

    :cond_15
    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    if-eqz v1, :cond_16

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->d:Ljava/lang/Object;

    check-cast v1, LCw0;

    goto :goto_f

    :cond_16
    move-object v1, v7

    :goto_f
    iput-object v1, v3, Lk91;->q:Lk91;

    iput-object v3, v2, LqN;->e:Ljava/lang/Object;

    :goto_10
    move-object v1, v2

    move-object v3, v5

    move-object v5, v12

    move-object v4, v14

    const/4 v15, 0x0

    goto :goto_13

    :cond_17
    invoke-static {v13}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object v1

    throw v1

    :cond_18
    if-nez v5, :cond_19

    new-instance v5, LX31;

    const/16 v1, 0x10

    new-array v3, v1, [Lf11;

    invoke-direct {v5, v3}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_19
    move-object v3, v5

    if-eqz v10, :cond_1a

    const/4 v15, 0x1

    :goto_11
    const/16 v17, 0x1

    goto :goto_12

    :cond_1a
    const/4 v15, 0x0

    goto :goto_11

    :goto_12
    xor-int/lit8 v6, v15, 0x1

    move-object v1, v2

    const/4 v2, 0x0

    move-object v5, v12

    move-object v4, v14

    invoke-virtual/range {v1 .. v6}, LqN;->g(ILX31;LX31;Lg11;Z)V

    move/from16 v15, v17

    :goto_13
    iput-object v4, v1, LqN;->h:Ljava/lang/Object;

    if-eqz v3, :cond_1b

    invoke-virtual {v3}, LX31;->h()V

    goto :goto_14

    :cond_1b
    move-object v3, v7

    :goto_14
    iput-object v3, v1, LqN;->i:Ljava/lang/Object;

    invoke-virtual {v5}, Lg11;->getChild$ui()Lg11;

    move-result-object v2

    if-nez v2, :cond_1c

    goto :goto_15

    :cond_1c
    move-object v9, v2

    :goto_15
    invoke-virtual {v9, v7}, Lg11;->setParent$ui(Lg11;)V

    invoke-virtual {v5, v7}, Lg11;->setChild$ui(Lg11;)V

    const/4 v2, -0x1

    invoke-virtual {v5, v2}, Lg11;->setAggregateChildKindSet$ui(I)V

    invoke-virtual {v5, v7}, Lg11;->updateCoordinator$ui(Lk91;)V

    if-eq v9, v5, :cond_1d

    goto :goto_16

    :cond_1d
    const-string v2, "trimChain did not update the head"

    invoke-static {v2}, Lsw0;->b(Ljava/lang/String;)V

    :goto_16
    iput-object v9, v1, LqN;->g:Ljava/lang/Object;

    if-eqz v15, :cond_1e

    invoke-virtual {v1}, LqN;->h()V

    :cond_1e
    const/16 v2, 0x10

    invoke-virtual {v1, v2}, LqN;->e(I)Z

    move-result v2

    const/16 v3, 0x400

    invoke-virtual {v1, v3}, LqN;->e(I)Z

    move-result v3

    iget-object v4, v0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    invoke-virtual {v4}, LyJ0;->j()V

    iget-object v4, v0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-nez v4, :cond_1f

    const/16 v4, 0x200

    invoke-virtual {v1, v4}, LqN;->e(I)Z

    move-result v1

    if-eqz v1, :cond_1f

    invoke-virtual {v0, v0}, Landroidx/compose/ui/node/LayoutNode;->e0(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_1f
    if-ne v8, v2, :cond_20

    if-eq v11, v3, :cond_22

    :cond_20
    invoke-static {v0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getRectManager()LkE1;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v4

    if-eqz v4, :cond_22

    iget-object v1, v1, LkE1;->a:LH9;

    iget v4, v0, Landroidx/compose/ui/node/LayoutNode;->b:I

    const v5, 0x1ffffff

    and-int/2addr v4, v5

    iget-object v6, v1, LH9;->c:Ljava/lang/Object;

    check-cast v6, [J

    iget v1, v1, LH9;->b:I

    const/4 v13, 0x0

    :goto_17
    array-length v7, v6

    add-int/lit8 v7, v7, -0x2

    if-ge v13, v7, :cond_22

    if-ge v13, v1, :cond_22

    add-int/lit8 v7, v13, 0x2

    aget-wide v8, v6, v7

    long-to-int v10, v8

    and-int/2addr v10, v5

    if-ne v10, v4, :cond_21

    const-wide v4, -0x6000000000000001L

    and-long/2addr v4, v8

    const-wide/high16 v8, 0x2000000000000000L

    int-to-long v10, v3

    mul-long/2addr v10, v8

    or-long v3, v4, v10

    const-wide/high16 v8, 0x4000000000000000L    # 2.0

    int-to-long v1, v2

    mul-long/2addr v1, v8

    or-long/2addr v1, v3

    aput-wide v1, v6, v7

    return-void

    :cond_21
    add-int/lit8 v13, v13, 0x3

    goto :goto_17

    :cond_22
    return-void
.end method

.method public final b0(Ljava/lang/Throwable;)V
    .locals 3

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->C:LPC;

    sget-object v1, LKC;->a:LD02;

    check-cast v0, Lrn1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1}, LQF0;->O(Lsn1;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJC;

    if-eqz v0, :cond_0

    new-instance v1, LV9;

    const/16 v2, 0x8

    invoke-direct {v1, v2, v0, p0}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p1, v1}, Lth0;->a0(Ljava/lang/Throwable;Lte0;)Z

    :cond_0
    throw p1
.end method

.method public final c(LJj1;)V
    .locals 9

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Cannot attach "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " as it already is attached.  Tree: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Landroidx/compose/ui/node/LayoutNode;->h(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->n:Landroidx/compose/ui/node/LayoutNode;

    const/4 v2, 0x0

    if-eqz v0, :cond_4

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_3

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Attaching to a different owner("

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ") than the parent\'s owner("

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    if-eqz v3, :cond_2

    iget-object v3, v3, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    goto :goto_1

    :cond_2
    move-object v3, v2

    :goto_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "). This tree: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Landroidx/compose/ui/node/LayoutNode;->h(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " Parent tree: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Landroidx/compose/ui/node/LayoutNode;->n:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v3, :cond_3

    invoke-virtual {v3, v1}, Landroidx/compose/ui/node/LayoutNode;->h(I)Ljava/lang/String;

    move-result-object v3

    goto :goto_2

    :cond_3
    move-object v3, v2

    :goto_2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_4
    :goto_3
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    iget-object v3, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    const/4 v4, 0x1

    if-nez v0, :cond_5

    iget-object v5, v3, LyJ0;->p:LmX0;

    iput-boolean v4, v5, LmX0;->r:Z

    invoke-interface {p1}, LJj1;->getRectManager()LkE1;

    move-result-object v5

    invoke-virtual {v5, p0, v1}, LkE1;->e(Landroidx/compose/ui/node/LayoutNode;Z)V

    iget-object v5, v3, LyJ0;->q:LeU0;

    if-eqz v5, :cond_5

    sget-object v6, LcU0;->a:LcU0;

    iput-object v6, v5, LeU0;->p:LcU0;

    :cond_5
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v5

    if-eqz v0, :cond_6

    iget-object v6, v0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v6, v6, LqN;->d:Ljava/lang/Object;

    check-cast v6, LCw0;

    goto :goto_4

    :cond_6
    move-object v6, v2

    :goto_4
    iput-object v6, v5, Lk91;->q:Lk91;

    iput-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v0, :cond_7

    iget v5, v0, Landroidx/compose/ui/node/LayoutNode;->q:I

    goto :goto_5

    :cond_7
    const/4 v5, -0x1

    :goto_5
    add-int/2addr v5, v4

    iput v5, p0, Landroidx/compose/ui/node/LayoutNode;->q:I

    iget-object v5, p0, Landroidx/compose/ui/node/LayoutNode;->M:Lh11;

    if-eqz v5, :cond_8

    invoke-virtual {p0, v5}, Landroidx/compose/ui/node/LayoutNode;->b(Lh11;)V

    :cond_8
    iput-object v2, p0, Landroidx/compose/ui/node/LayoutNode;->M:Lh11;

    move-object v2, p1

    check-cast v2, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->getLayoutNodes()Lp31;

    move-result-object v5

    iget v6, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v5, v6, p0}, Lp31;->i(ILjava/lang/Object;)V

    iget-object v5, p0, Landroidx/compose/ui/node/LayoutNode;->n:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v5, :cond_9

    iget-object v5, v5, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-nez v5, :cond_a

    :cond_9
    iget-object v5, p0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    :cond_a
    invoke-virtual {p0, v5}, Landroidx/compose/ui/node/LayoutNode;->e0(Landroidx/compose/ui/node/LayoutNode;)V

    iget-object v5, p0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    iget-object v6, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-nez v5, :cond_b

    const/16 v5, 0x200

    invoke-virtual {v6, v5}, LqN;->e(I)Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-virtual {p0, p0}, Landroidx/compose/ui/node/LayoutNode;->e0(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_b
    iget-boolean v5, p0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-nez v5, :cond_c

    iget-object v5, v6, LqN;->g:Ljava/lang/Object;

    check-cast v5, Lg11;

    :goto_6
    if-eqz v5, :cond_c

    invoke-virtual {v5}, Lg11;->markAsAttached$ui()V

    invoke-virtual {v5}, Lg11;->getChild$ui()Lg11;

    move-result-object v5

    goto :goto_6

    :cond_c
    iget-object v5, p0, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    iget-object v5, v5, Lgz2;->b:Ljava/lang/Object;

    check-cast v5, LX31;

    iget-object v7, v5, LX31;->a:[Ljava/lang/Object;

    iget v5, v5, LX31;->c:I

    :goto_7
    if-ge v1, v5, :cond_d

    aget-object v8, v7, v1

    check-cast v8, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v8, p1}, Landroidx/compose/ui/node/LayoutNode;->c(LJj1;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_7

    :cond_d
    iget-boolean v1, p0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-nez v1, :cond_e

    invoke-virtual {v6}, LqN;->f()V

    :cond_e
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    :cond_f
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->N:Lsb;

    if-eqz v0, :cond_10

    invoke-virtual {v0, p1}, Lsb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_10
    invoke-virtual {v3}, LyJ0;->j()V

    iget-boolean p1, p0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-nez p1, :cond_11

    const/16 p1, 0x8

    invoke-virtual {v6, p1}, LqN;->e(I)Z

    move-result p1

    if-eqz p1, :cond_11

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_11
    iget-object p1, v2, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    if-eqz p1, :cond_12

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v0

    if-eqz v0, :cond_12

    iget-object v0, v0, LKP1;->a:LO31;

    sget-object v1, LUP1;->q:LXP1;

    invoke-virtual {v0, v1}, LO31;->b(Ljava/lang/Object;)Z

    move-result v0

    if-ne v0, v4, :cond_12

    iget-object v0, p1, La8;->h:Lq31;

    iget v1, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v0, v1}, Lq31;->a(I)Z

    iget-object v0, p1, La8;->a:LT41;

    iget-object p1, p1, La8;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iget v1, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v0, p1, v1, v4}, LT41;->y(Landroid/view/View;IZ)V

    :cond_12
    return-void
.end method

.method public final c0(LcR;)V
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iput-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->E()V

    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->F()V

    iget-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object p1, p1, LqN;->g:Ljava/lang/Object;

    check-cast p1, Lg11;

    :goto_0
    if-eqz p1, :cond_1

    invoke-interface {p1}, LJQ;->onDensityChange()V

    invoke-virtual {p1}, Lg11;->getChild$ui()Lg11;

    move-result-object p1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final d()V
    .locals 6

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    iput-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->E:LtJ0;

    sget-object v0, LtJ0;->c:LtJ0;

    iput-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v3, v1, v2

    check-cast v3, Landroidx/compose/ui/node/LayoutNode;

    iget-object v4, v3, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v5, LtJ0;->c:LtJ0;

    if-eq v4, v5, :cond_0

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->d()V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final d0(I)V
    .locals 2

    iget v0, p0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-eq v0, p1, :cond_2

    if-lez p1, :cond_0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v1, v0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/LayoutNode;->d0(I)V

    :cond_0
    if-nez p1, :cond_1

    iget v0, p0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    if-lez v0, :cond_1

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_1

    iget v1, v0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/LayoutNode;->d0(I)V

    :cond_1
    iput p1, p0, Landroidx/compose/ui/node/LayoutNode;->Q:I

    :cond_2
    return-void
.end method

.method public final e()V
    .locals 7

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "onReuse is only expected on attached node"

    invoke-static {v0}, Lsw0;->a(Ljava/lang/String;)V

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->p:LEn2;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lyb;->e()V

    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->I:LHJ0;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0, v1}, LHJ0;->i(Z)V

    :cond_2
    iput-boolean v1, p0, Landroidx/compose/ui/node/LayoutNode;->u:Z

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    iget-object v2, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_3

    iput-boolean v1, p0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    goto :goto_3

    :cond_3
    iget-object v0, v2, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    move-object v3, v0

    :goto_0
    if-eqz v3, :cond_5

    invoke-virtual {v3}, Lg11;->isAttached()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {v3}, Lg11;->reset$ui()V

    :cond_4
    invoke-virtual {v3}, Lg11;->getParent$ui()Lg11;

    move-result-object v3

    goto :goto_0

    :cond_5
    move-object v3, v0

    :goto_1
    if-eqz v3, :cond_7

    invoke-virtual {v3}, Lg11;->isAttached()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-virtual {v3}, Lg11;->runDetachLifecycle$ui()V

    :cond_6
    invoke-virtual {v3}, Lg11;->getParent$ui()Lg11;

    move-result-object v3

    goto :goto_1

    :cond_7
    :goto_2
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-virtual {v0}, Lg11;->markAsDetached$ui()V

    :cond_8
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto :goto_2

    :cond_9
    :goto_3
    iget v0, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    iget-object v3, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v3, :cond_a

    invoke-interface {v3}, LJj1;->getRectManager()LkE1;

    move-result-object v3

    if-eqz v3, :cond_a

    invoke-virtual {v3, p0}, LkE1;->g(Landroidx/compose/ui/node/LayoutNode;)V

    :cond_a
    sget-object v3, LNP1;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    move-result v3

    iput v3, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    iget-object v3, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v3, :cond_b

    check-cast v3, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v3}, Landroidx/compose/ui/platform/AndroidComposeView;->getLayoutNodes()Lp31;

    move-result-object v5

    invoke-virtual {v5, v0}, Lp31;->g(I)Ljava/lang/Object;

    invoke-virtual {v3}, Landroidx/compose/ui/platform/AndroidComposeView;->getLayoutNodes()Lp31;

    move-result-object v3

    iget v5, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v3, v5, p0}, Lp31;->i(ILjava/lang/Object;)V

    :cond_b
    iget-object v3, v2, LqN;->g:Ljava/lang/Object;

    check-cast v3, Lg11;

    :goto_4
    if-eqz v3, :cond_c

    invoke-virtual {v3}, Lg11;->markAsAttached$ui()V

    invoke-virtual {v3}, Lg11;->getChild$ui()Lg11;

    move-result-object v3

    goto :goto_4

    :cond_c
    invoke-virtual {v2}, LqN;->f()V

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, LqN;->e(I)Z

    move-result v2

    if-eqz v2, :cond_d

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_d
    invoke-static {p0}, Landroidx/compose/ui/node/LayoutNode;->Z(Landroidx/compose/ui/node/LayoutNode;)V

    iget-object v2, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v2, :cond_f

    check-cast v2, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v2, v2, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    if-eqz v2, :cond_f

    iget-object v3, v2, La8;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v5, v2, La8;->a:LT41;

    iget-object v2, v2, La8;->h:Lq31;

    invoke-virtual {v2, v0}, Lq31;->e(I)Z

    move-result v6

    if-eqz v6, :cond_e

    invoke-virtual {v5, v3, v0, v1}, LT41;->y(Landroid/view/View;IZ)V

    :cond_e
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v0

    if-eqz v0, :cond_f

    iget-object v0, v0, LKP1;->a:LO31;

    sget-object v1, LUP1;->q:LXP1;

    invoke-virtual {v0, v1}, LO31;->b(Ljava/lang/Object;)Z

    move-result v0

    if-ne v0, v4, :cond_f

    iget v0, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v2, v0}, Lq31;->a(I)Z

    iget v0, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v5, v3, v0, v4}, LT41;->y(Landroid/view/View;IZ)V

    :cond_f
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v0, :cond_10

    invoke-interface {v0}, LJj1;->getRectManager()LkE1;

    move-result-object v0

    if-eqz v0, :cond_10

    invoke-virtual {v0, p0, v4}, LkE1;->e(Landroidx/compose/ui/node/LayoutNode;Z)V

    :cond_10
    return-void
.end method

.method public final e0(Landroidx/compose/ui/node/LayoutNode;)V
    .locals 2

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iput-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    if-eqz p1, :cond_1

    iget-object p1, v0, LyJ0;->q:LeU0;

    if-nez p1, :cond_0

    new-instance p1, LeU0;

    invoke-direct {p1, v0}, LeU0;-><init>(LyJ0;)V

    iput-object p1, v0, LyJ0;->q:LeU0;

    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object p1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->d:Ljava/lang/Object;

    check-cast v0, LCw0;

    iget-object v0, v0, Lk91;->p:Lk91;

    :goto_0
    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lk91;->P0()V

    iget-object p1, p1, Lk91;->p:Lk91;

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    iput-object p1, v0, LyJ0;->q:LeU0;

    const/4 p1, 0x0

    iput-boolean p1, v0, LyJ0;->f:Z

    iput-boolean p1, v0, LyJ0;->e:Z

    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    :cond_3
    return-void
.end method

.method public final f()V
    .locals 3

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->p:LEn2;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lyb;->f()V

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->I:LHJ0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LHJ0;->f()V

    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v0

    iget-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->d:Ljava/lang/Object;

    check-cast v1, LCw0;

    iget-object v1, v1, Lk91;->p:Lk91;

    :goto_0
    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lk91;->g1()V

    iget-object v0, v0, Lk91;->p:Lk91;

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final f0(LnX0;)V
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->x:LnX0;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iput-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->x:LnX0;

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->y:LbA2;

    if-eqz v0, :cond_0

    iget-object v0, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v0, LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->G()V

    :cond_1
    return-void
.end method

.method public final g()V
    .locals 6

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    iput-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->E:LtJ0;

    sget-object v0, LtJ0;->c:LtJ0;

    iput-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v3, v1, v2

    check-cast v3, Landroidx/compose/ui/node/LayoutNode;

    iget-object v4, v3, Landroidx/compose/ui/node/LayoutNode;->D:LtJ0;

    sget-object v5, LtJ0;->b:LtJ0;

    if-ne v4, v5, :cond_0

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->g()V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final g0(Lh11;)V
    .locals 2

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->L:Lh11;

    sget-object v1, Le11;->a:Le11;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "Modifiers are not supported on virtual LayoutNodes"

    invoke-static {v0}, Lsw0;->a(Ljava/lang/String;)V

    :cond_1
    :goto_0
    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-eqz v0, :cond_2

    const-string v0, "modifier is updated when deactivated"

    invoke-static {v0}, Lsw0;->a(Ljava/lang/String;)V

    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/LayoutNode;->b(Lh11;)V

    iget-boolean p1, p0, Landroidx/compose/ui/node/LayoutNode;->s:Z

    if-eqz p1, :cond_3

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_3
    return-void

    :cond_4
    iput-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->M:Lh11;

    return-void
.end method

.method public final getChildren$ui()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/node/LayoutNode;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v0

    invoke-virtual {v0}, LX31;->f()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public getChildrenInfo()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/node/LayoutNode;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final getOuterCoordinator$ui()Lk91;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, v0, LqN;->e:Ljava/lang/Object;

    check-cast v0, Lk91;

    return-object v0
.end method

.method public final h(I)Ljava/lang/String;
    .locals 7

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, p1, :cond_0

    const-string v3, "  "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    const-string v2, "|-"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0xa

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v2

    iget-object v3, v2, LX31;->a:[Ljava/lang/Object;

    iget v2, v2, LX31;->c:I

    move v4, v1

    :goto_1
    if-ge v4, v2, :cond_1

    aget-object v5, v3, v4

    check-cast v5, Landroidx/compose/ui/node/LayoutNode;

    add-int/lit8 v6, p1, 0x1

    invoke-virtual {v5, v6}, Landroidx/compose/ui/node/LayoutNode;->h(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    if-nez p1, :cond_2

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    const-string v0, "substring(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_2
    return-object v0
.end method

.method public final h0(LBn2;)V
    .locals 8

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->B:LBn2;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    iput-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->B:LBn2;

    iget-object p1, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v0, p1, LqN;->g:Ljava/lang/Object;

    check-cast v0, Lg11;

    invoke-virtual {v0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v0

    const/16 v1, 0x10

    and-int/2addr v0, v1

    if-eqz v0, :cond_8

    iget-object p1, p1, LqN;->g:Ljava/lang/Object;

    check-cast p1, Lg11;

    :goto_0
    if-eqz p1, :cond_8

    invoke-virtual {p1}, Lg11;->getKindSet$ui()I

    move-result v0

    and-int/2addr v0, v1

    if-eqz v0, :cond_7

    const/4 v0, 0x0

    move-object v2, p1

    move-object v3, v0

    :goto_1
    if-eqz v2, :cond_7

    instance-of v4, v2, LXp1;

    if-eqz v4, :cond_0

    check-cast v2, LXp1;

    invoke-interface {v2}, LXp1;->n0()V

    goto :goto_4

    :cond_0
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/2addr v4, v1

    if-eqz v4, :cond_6

    instance-of v4, v2, LLQ;

    if-eqz v4, :cond_6

    move-object v4, v2

    check-cast v4, LLQ;

    iget-object v4, v4, LLQ;->b:Lg11;

    const/4 v5, 0x0

    :goto_2
    const/4 v6, 0x1

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/2addr v7, v1

    if-eqz v7, :cond_4

    add-int/lit8 v5, v5, 0x1

    if-ne v5, v6, :cond_1

    move-object v2, v4

    goto :goto_3

    :cond_1
    if-nez v3, :cond_2

    new-instance v3, LX31;

    new-array v6, v1, [Lg11;

    invoke-direct {v3, v6}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_2
    if-eqz v2, :cond_3

    invoke-virtual {v3, v2}, LX31;->b(Ljava/lang/Object;)V

    move-object v2, v0

    :cond_3
    invoke-virtual {v3, v4}, LX31;->b(Ljava/lang/Object;)V

    :cond_4
    :goto_3
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto :goto_2

    :cond_5
    if-ne v5, v6, :cond_6

    goto :goto_1

    :cond_6
    :goto_4
    invoke-static {v3}, LIK1;->M(LX31;)Lg11;

    move-result-object v2

    goto :goto_1

    :cond_7
    invoke-virtual {p1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v0

    and-int/2addr v0, v1

    if-eqz v0, :cond_8

    invoke-virtual {p1}, Lg11;->getChild$ui()Lg11;

    move-result-object p1

    goto :goto_0

    :cond_8
    return-void
.end method

.method public final i()V
    .locals 11

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Cannot detach node that is already detached!  Tree: "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3, v2}, Landroidx/compose/ui/node/LayoutNode;->h(I)Ljava/lang/String;

    move-result-object v1

    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->c(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0

    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v3

    iget-object v4, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->E()V

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->G()V

    iget-object v3, v4, LyJ0;->p:LmX0;

    sget-object v5, LtJ0;->c:LtJ0;

    iput-object v5, v3, LmX0;->l:LtJ0;

    iget-object v3, v4, LyJ0;->q:LeU0;

    if-eqz v3, :cond_2

    iput-object v5, v3, LeU0;->j:LtJ0;

    :cond_2
    iget-object v3, v4, LyJ0;->p:LmX0;

    iget-object v3, v3, LmX0;->w:LvJ0;

    const/4 v5, 0x1

    iput-boolean v5, v3, LvJ0;->b:Z

    iput-boolean v2, v3, LvJ0;->c:Z

    iput-boolean v2, v3, LvJ0;->d:Z

    iput-boolean v2, v3, LvJ0;->e:Z

    iput-object v1, v3, LvJ0;->f:Lu7;

    iget-object v3, v4, LyJ0;->q:LeU0;

    if-eqz v3, :cond_3

    iget-object v3, v3, LeU0;->q:LvJ0;

    if-eqz v3, :cond_3

    iput-boolean v5, v3, LvJ0;->b:Z

    iput-boolean v2, v3, LvJ0;->c:Z

    iput-boolean v2, v3, LvJ0;->d:Z

    iput-boolean v2, v3, LvJ0;->e:Z

    iput-object v1, v3, LvJ0;->f:Lu7;

    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v3

    iget-object v6, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v7, v6, LqN;->d:Ljava/lang/Object;

    check-cast v7, LCw0;

    iget-object v8, v6, LqN;->f:Ljava/lang/Object;

    check-cast v8, Lw52;

    iget-object v7, v7, Lk91;->p:Lk91;

    :goto_0
    invoke-static {v3, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5

    if-eqz v3, :cond_5

    invoke-virtual {v3}, Lk91;->m1()V

    iget-object v9, v3, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v9}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v9

    if-eqz v9, :cond_4

    invoke-virtual {v3}, Lk91;->h1()V

    :cond_4
    iget-object v3, v3, Lk91;->p:Lk91;

    goto :goto_0

    :cond_5
    iget-object v3, p0, Landroidx/compose/ui/node/LayoutNode;->O:Ltb;

    if-eqz v3, :cond_6

    invoke-virtual {v3, v0}, Ltb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    move-object v3, v8

    :goto_1
    if-eqz v3, :cond_8

    invoke-virtual {v3}, Lg11;->isAttached()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-virtual {v3}, Lg11;->runDetachLifecycle$ui()V

    :cond_7
    invoke-virtual {v3}, Lg11;->getParent$ui()Lg11;

    move-result-object v3

    goto :goto_1

    :cond_8
    iput-boolean v5, p0, Landroidx/compose/ui/node/LayoutNode;->r:Z

    iget-object v3, p0, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    iget-object v3, v3, Lgz2;->b:Ljava/lang/Object;

    check-cast v3, LX31;

    iget-object v7, v3, LX31;->a:[Ljava/lang/Object;

    iget v3, v3, LX31;->c:I

    move v9, v2

    :goto_2
    if-ge v9, v3, :cond_9

    aget-object v10, v7, v9

    check-cast v10, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v10}, Landroidx/compose/ui/node/LayoutNode;->i()V

    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    :cond_9
    iput-boolean v2, p0, Landroidx/compose/ui/node/LayoutNode;->r:Z

    :goto_3
    if-eqz v8, :cond_b

    invoke-virtual {v8}, Lg11;->isAttached()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-virtual {v8}, Lg11;->markAsDetached$ui()V

    :cond_a
    invoke-virtual {v8}, Lg11;->getParent$ui()Lg11;

    move-result-object v8

    goto :goto_3

    :cond_b
    move-object v3, v0

    check-cast v3, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v3}, Landroidx/compose/ui/platform/AndroidComposeView;->getLayoutNodes()Lp31;

    move-result-object v7

    iget v8, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v7, v8}, Lp31;->g(I)Ljava/lang/Object;

    iget-object v7, v3, Landroidx/compose/ui/platform/AndroidComposeView;->U:LkX0;

    iget-object v8, v7, LkX0;->b:LHS;

    iget-object v9, v8, LHS;->a:Ljava/lang/Object;

    check-cast v9, LK71;

    invoke-virtual {v9, p0}, LK71;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    iget-object v9, v8, LHS;->b:Ljava/lang/Object;

    check-cast v9, LK71;

    invoke-virtual {v9, p0}, LK71;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    iget-object v8, v8, LHS;->c:Ljava/lang/Object;

    check-cast v8, LK71;

    invoke-virtual {v8, p0}, LK71;->x(Landroidx/compose/ui/node/LayoutNode;)Z

    iget-object v7, v7, LkX0;->e:LbA2;

    iget-object v7, v7, LbA2;->a:Ljava/lang/Object;

    check-cast v7, LX31;

    invoke-virtual {v7, p0}, LX31;->k(Ljava/lang/Object;)Z

    iput-boolean v5, v3, Landroidx/compose/ui/platform/AndroidComposeView;->M:Z

    iget-object v5, v3, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    if-eqz v5, :cond_c

    iget-object v7, v5, La8;->h:Lq31;

    iget v8, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v7, v8}, Lq31;->e(I)Z

    move-result v7

    if-eqz v7, :cond_c

    iget-object v7, v5, La8;->a:LT41;

    iget-object v5, v5, La8;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iget v8, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-virtual {v7, v5, v8, v2}, LT41;->y(Landroid/view/View;IZ)V

    :cond_c
    invoke-interface {v0}, LJj1;->getRectManager()LkE1;

    move-result-object v5

    invoke-virtual {v5, p0}, LkE1;->g(Landroidx/compose/ui/node/LayoutNode;)V

    iput-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    invoke-virtual {p0, v1}, Landroidx/compose/ui/node/LayoutNode;->e0(Landroidx/compose/ui/node/LayoutNode;)V

    iput v2, p0, Landroidx/compose/ui/node/LayoutNode;->q:I

    iget-object v5, v4, LyJ0;->p:LmX0;

    const v7, 0x7fffffff

    iput v7, v5, LmX0;->i:I

    iput v7, v5, LmX0;->h:I

    iput-boolean v2, v5, LmX0;->r:Z

    iget-object v4, v4, LyJ0;->q:LeU0;

    if-eqz v4, :cond_d

    iput v7, v4, LeU0;->i:I

    iput v7, v4, LeU0;->h:I

    sget-object v5, LcU0;->c:LcU0;

    iput-object v5, v4, LeU0;->p:LcU0;

    :cond_d
    const/16 v4, 0x8

    invoke-virtual {v6, v4}, LqN;->e(I)Z

    move-result v4

    if-eqz v4, :cond_e

    iget-object v4, p0, Landroidx/compose/ui/node/LayoutNode;->t:LKP1;

    iput-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->t:LKP1;

    iput-boolean v2, p0, Landroidx/compose/ui/node/LayoutNode;->s:Z

    invoke-interface {v0}, LJj1;->getSemanticsOwner()LTP1;

    move-result-object v0

    invoke-virtual {v0, p0, v4}, LTP1;->b(Landroidx/compose/ui/node/LayoutNode;LKP1;)V

    invoke-virtual {v3}, Landroidx/compose/ui/platform/AndroidComposeView;->z()V

    :cond_e
    return-void
.end method

.method public final i0()V
    .locals 6

    iget v0, p0, Landroidx/compose/ui/node/LayoutNode;->j:I

    if-lez v0, :cond_3

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->m:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->m:Z

    iget-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->l:LX31;

    if-nez v1, :cond_0

    new-instance v1, LX31;

    const/16 v2, 0x10

    new-array v2, v2, [Landroidx/compose/ui/node/LayoutNode;

    invoke-direct {v1, v2}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->l:LX31;

    :cond_0
    invoke-virtual {v1}, LX31;->h()V

    iget-object v2, p0, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    iget-object v2, v2, Lgz2;->b:Ljava/lang/Object;

    check-cast v2, LX31;

    iget-object v3, v2, LX31;->a:[Ljava/lang/Object;

    iget v2, v2, LX31;->c:I

    :goto_0
    if-ge v0, v2, :cond_2

    aget-object v4, v3, v0

    check-cast v4, Landroidx/compose/ui/node/LayoutNode;

    iget-boolean v5, v4, Landroidx/compose/ui/node/LayoutNode;->a:Z

    if-eqz v5, :cond_1

    invoke-virtual {v4}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v4

    iget v5, v1, LX31;->c:I

    invoke-virtual {v1, v5, v4}, LX31;->c(ILX31;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v1, v4}, LX31;->b(Ljava/lang/Object;)V

    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v1, v0, LyJ0;->p:LmX0;

    const/4 v2, 0x1

    iput-boolean v2, v1, LmX0;->y:Z

    iget-object v0, v0, LyJ0;->q:LeU0;

    if-eqz v0, :cond_3

    iput-boolean v2, v0, LeU0;->s:Z

    :cond_3
    return-void
.end method

.method public final j(Ltu;Lri0;)V
    .locals 1

    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lk91;->N0(Ltu;Lri0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/LayoutNode;->b0(Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final l()V
    .locals 3

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    const/4 v1, 0x5

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-static {p0, v2, v1}, Landroidx/compose/ui/node/LayoutNode;->W(Landroidx/compose/ui/node/LayoutNode;ZI)V

    goto :goto_0

    :cond_0
    invoke-static {p0, v2, v1}, Landroidx/compose/ui/node/LayoutNode;->Y(Landroidx/compose/ui/node/LayoutNode;ZI)V

    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget-boolean v1, v0, LmX0;->j:Z

    if-eqz v1, :cond_1

    iget-wide v0, v0, Leo1;->d:J

    new-instance v2, LqE;

    invoke-direct {v2, v0, v1}, LqE;-><init>(J)V

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_2

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v0, :cond_3

    iget-wide v1, v2, LqE;->a:J

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0, p0, v1, v2}, Landroidx/compose/ui/platform/AndroidComposeView;->s(Landroidx/compose/ui/node/LayoutNode;J)V

    return-void

    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->r(Z)V

    :cond_3
    return-void
.end method

.method public final m()Ljava/util/List;
    .locals 10

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->q:LeU0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v0, LeU0;->r:LX31;

    iget-object v2, v0, LeU0;->f:LyJ0;

    iget-object v3, v2, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    iget-boolean v3, v0, LeU0;->s:Z

    if-nez v3, :cond_0

    invoke-virtual {v1}, LX31;->f()Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_0
    iget-object v2, v2, LyJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object v3

    iget-object v4, v3, LX31;->a:[Ljava/lang/Object;

    iget v3, v3, LX31;->c:I

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    if-ge v6, v3, :cond_2

    aget-object v7, v4, v6

    check-cast v7, Landroidx/compose/ui/node/LayoutNode;

    iget v8, v1, LX31;->c:I

    if-gt v8, v6, :cond_1

    iget-object v7, v7, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v7, v7, LyJ0;->q:LeU0;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1, v7}, LX31;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget-object v7, v7, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v7, v7, LyJ0;->q:LeU0;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v8, v1, LX31;->a:[Ljava/lang/Object;

    aget-object v9, v8, v6

    aput-object v7, v8, v6

    :goto_1
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    iget v3, v1, LX31;->c:I

    invoke-virtual {v1, v2, v3}, LX31;->m(II)V

    iput-boolean v5, v0, LeU0;->s:Z

    invoke-virtual {v1}, LX31;->f()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final n()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    invoke-virtual {v0}, LmX0;->t0()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final o()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->k:Lgz2;

    iget-object v0, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast v0, LX31;

    invoke-virtual {v0}, LX31;->f()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final p()I
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget v0, v0, Leo1;->b:I

    return v0
.end method

.method public final q()Z
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget-boolean v0, v0, LmX0;->u:Z

    return v0
.end method

.method public final r()Z
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget-boolean v0, v0, LmX0;->t:Z

    return v0
.end method

.method public final s()LtJ0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget-object v0, v0, LmX0;->l:LtJ0;

    return-object v0
.end method

.method public final t()LtJ0;
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->q:LeU0;

    if-eqz v0, :cond_1

    iget-object v0, v0, LeU0;->j:LtJ0;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    sget-object v0, LtJ0;->c:LtJ0;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, La61;->A0(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " children: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " measurePolicy: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->x:LnX0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " deactivated: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u()Ljava/util/List;
    .locals 11

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v0, LqN;->f:Ljava/lang/Object;

    check-cast v1, Lw52;

    iget-object v2, v0, LqN;->h:Ljava/lang/Object;

    check-cast v2, LX31;

    if-nez v2, :cond_0

    sget-object v0, Ls00;->a:Ls00;

    return-object v0

    :cond_0
    iget v3, v2, LX31;->c:I

    new-instance v4, LX31;

    new-array v3, v3, [Li11;

    invoke-direct {v4, v3}, LX31;-><init>([Ljava/lang/Object;)V

    iget-object v3, v0, LqN;->g:Ljava/lang/Object;

    check-cast v3, Lg11;

    const/4 v5, 0x0

    :goto_0
    if-eqz v3, :cond_4

    if-eq v3, v1, :cond_4

    invoke-virtual {v3}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v6

    if-eqz v6, :cond_3

    iget-object v7, v6, Lk91;->L:LFj1;

    iget-object v8, v0, LqN;->d:Ljava/lang/Object;

    check-cast v8, LCw0;

    iget-object v8, v8, Lk91;->L:LFj1;

    invoke-virtual {v3}, Lg11;->getChild$ui()Lg11;

    move-result-object v9

    if-ne v9, v1, :cond_1

    invoke-virtual {v3}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v10

    invoke-virtual {v9}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v9

    if-eq v10, v9, :cond_1

    goto :goto_1

    :cond_1
    const/4 v8, 0x0

    :goto_1
    if-nez v7, :cond_2

    move-object v7, v8

    :cond_2
    new-instance v8, Li11;

    add-int/lit8 v9, v5, 0x1

    iget-object v10, v2, LX31;->a:[Ljava/lang/Object;

    aget-object v5, v10, v5

    check-cast v5, Lh11;

    invoke-direct {v8, v5, v6, v7}, Li11;-><init>(Lh11;Lk91;LFj1;)V

    invoke-virtual {v4, v8}, LX31;->b(Ljava/lang/Object;)V

    invoke-virtual {v3}, Lg11;->getChild$ui()Lg11;

    move-result-object v3

    move v5, v9

    goto :goto_0

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "getModifierInfo called on node with no coordinator"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    invoke-virtual {v4}, LX31;->f()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final v()LbA2;
    .locals 2

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->y:LbA2;

    if-nez v0, :cond_0

    new-instance v0, LbA2;

    iget-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->x:LnX0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p0, v0, LbA2;->a:Ljava/lang/Object;

    invoke-static {v1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v1

    iput-object v1, v0, LbA2;->b:Ljava/lang/Object;

    iput-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->y:LbA2;

    :cond_0
    return-object v0
.end method

.method public final w()Landroidx/compose/ui/node/LayoutNode;
    .locals 3

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->n:Landroidx/compose/ui/node/LayoutNode;

    :goto_0
    if-eqz v0, :cond_0

    iget-boolean v1, v0, Landroidx/compose/ui/node/LayoutNode;->a:Z

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->n:Landroidx/compose/ui/node/LayoutNode;

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final x()I
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget v0, v0, LmX0;->i:I

    return v0
.end method

.method public final y()LKP1;
    .locals 2

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->R:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, LqN;->e(I)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->t:LKP1;

    return-object v0

    :cond_1
    :goto_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final z()I
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-object v0, v0, LyJ0;->p:LmX0;

    iget v0, v0, Leo1;->a:I

    return v0
.end method
