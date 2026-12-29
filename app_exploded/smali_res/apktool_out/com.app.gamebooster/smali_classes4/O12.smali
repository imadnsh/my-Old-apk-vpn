.class public final LO12;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LXp1;
.implements LIa0;
.implements Lbb0;


# instance fields
.field public c:Lte0;

.field public d:Z

.field public final e:LZ32;


# direct methods
.method public constructor <init>(Lte0;)V
    .locals 2

    invoke-direct {p0}, LLQ;-><init>()V

    iput-object p1, p0, LO12;->c:Lte0;

    new-instance p1, Lr9;

    const/4 v0, 0x5

    invoke-direct {p1, p0, v0}, Lr9;-><init>(Ljava/lang/Object;I)V

    sget-object v0, LS32;->a:LLp1;

    new-instance v0, LZ32;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1, p1}, LZ32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V

    invoke-virtual {p0, v0}, LLQ;->r0(LJQ;)V

    iput-object v0, p0, LO12;->e:LZ32;

    return-void
.end method


# virtual methods
.method public final O()J
    .locals 5

    sget-object v0, LM12;->a:LKV;

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v2, LDc2;->b:I

    iget v2, v0, LKV;->a:F

    invoke-interface {v1, v2}, LcR;->G(F)I

    move-result v2

    iget v3, v0, LKV;->b:F

    invoke-interface {v1, v3}, LcR;->G(F)I

    move-result v3

    iget v4, v0, LKV;->c:F

    invoke-interface {v1, v4}, LcR;->G(F)I

    move-result v4

    iget v0, v0, LKV;->d:F

    invoke-interface {v1, v0}, LcR;->G(F)I

    move-result v0

    invoke-static {v2, v3, v4, v0}, Ltd1;->h(IIII)J

    move-result-wide v0

    return-wide v0
.end method

.method public final V()V
    .locals 1

    iget-object v0, p0, LO12;->e:LZ32;

    invoke-virtual {v0}, LZ32;->V()V

    return-void
.end method

.method public final m(LLp1;LNp1;J)V
    .locals 1

    iget-object v0, p0, LO12;->e:LZ32;

    invoke-virtual {v0, p1, p2, p3, p4}, LZ32;->m(LLp1;LNp1;J)V

    return-void
.end method

.method public final q(Leb0;)V
    .locals 0

    invoke-virtual {p1}, Leb0;->a()Z

    move-result p1

    iput-boolean p1, p0, LO12;->d:Z

    return-void
.end method
