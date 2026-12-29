.class public final LZf2;
.super LYe0;
.source "SourceFile"

# interfaces
.implements LYf2;


# static fields
.field public static final H:LTh1;


# instance fields
.field public final E:LV02;

.field public final F:Lag2;

.field public G:LYw;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LFt1;

    const-string v1, "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"

    const/4 v2, 0x0

    const-class v3, LZf2;

    const-string v4, "withDispatchReceiver"

    invoke-direct {v0, v3, v4, v1, v2}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->h(LEt1;)LhF0;

    new-instance v0, LTh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LZf2;->H:LTh1;

    return-void
.end method

.method public constructor <init>(LV02;Lag2;LYw;LYf2;LUd;ILIX1;)V
    .locals 7

    sget-object v5, LfY1;->e:Lo41;

    move-object v0, p0

    move-object v3, p2

    move-object v4, p4

    move-object v2, p5

    move v1, p6

    move-object v6, p7

    invoke-direct/range {v0 .. v6}, LYe0;-><init>(ILUd;LlM;LWe0;Lo41;LIX1;)V

    iput-object p1, v0, LZf2;->E:LV02;

    iput-object v3, v0, LZf2;->F:Lag2;

    new-instance p2, Ln2;

    const/16 p4, 0x11

    invoke-direct {p2, p4, p0, p3}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    check-cast p1, LyR0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p4, LuR0;

    invoke-direct {p4, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p3, v0, LZf2;->G:LYw;

    return-void
.end method


# virtual methods
.method public final C(Ldx;LN01;LJR;)Lmt;
    .locals 2

    const-string v0, "newOwner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "visibility"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    const/4 v1, 0x2

    invoke-static {v1, v0}, LxM;->r(ILjava/lang/String;)V

    sget-object v0, LQg2;->b:LQg2;

    invoke-virtual {p0, v0}, LYe0;->N0(LQg2;)LXe0;

    move-result-object v0

    iput-object p1, v0, LXe0;->b:LlM;

    iput-object p2, v0, LXe0;->c:LN01;

    iput-object p3, v0, LXe0;->d:LJR;

    iput v1, v0, LXe0;->f:I

    const/4 p1, 0x0

    iput-boolean p1, v0, LXe0;->m:Z

    iget-object p1, v0, LXe0;->x:LYe0;

    invoke-virtual {p1, v0}, LYe0;->K0(LXe0;)LYe0;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"

    invoke-static {p1, p2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LYf2;

    return-object p1
.end method

.method public final bridge synthetic G0()LnM;
    .locals 1

    invoke-virtual {p0}, LZf2;->S0()LYf2;

    move-result-object v0

    return-object v0
.end method

.method public final J0(ILUd;LlM;LWe0;Lo41;LIX1;)LYe0;
    .locals 8

    const-string p4, "newOwner"

    invoke-static {p3, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "kind"

    invoke-static {p1, p3}, LxM;->r(ILjava/lang/String;)V

    const-string p3, "annotations"

    invoke-static {p2, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v6, 0x1

    if-eq p1, v6, :cond_0

    const/4 p3, 0x4

    :cond_0
    new-instance v0, LZf2;

    iget-object v2, p0, LZf2;->F:Lag2;

    iget-object v3, p0, LZf2;->G:LYw;

    iget-object v1, p0, LZf2;->E:LV02;

    move-object v4, p0

    move-object v5, p2

    move-object v7, p6

    invoke-direct/range {v0 .. v7}, LZf2;-><init>(LV02;Lag2;LYw;LYf2;LUd;ILIX1;)V

    return-object v0
.end method

.method public final S0()LYf2;
    .locals 2

    invoke-super {p0}, LYe0;->a()LWe0;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LYf2;

    return-object v0
.end method

.method public final T()Z
    .locals 1

    iget-object v0, p0, LZf2;->G:LYw;

    iget-boolean v0, v0, LYw;->E:Z

    return v0
.end method

.method public final T0(LQg2;)LZf2;
    .locals 2

    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, LYe0;->c(LQg2;)LWe0;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LZf2;

    iget-object v0, p1, LYe0;->h:LtI0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, LQg2;->d(LtI0;)LQg2;

    move-result-object v0

    iget-object v1, p0, LZf2;->G:LYw;

    invoke-virtual {v1}, LYw;->U0()LYw;

    move-result-object v1

    invoke-virtual {v1, v0}, LYw;->X0(LQg2;)LYw;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iput-object v0, p1, LZf2;->G:LYw;

    return-object p1
.end method

.method public final U()Ldx;
    .locals 2

    iget-object v0, p0, LZf2;->G:LYw;

    invoke-virtual {v0}, LYw;->U()Ldx;

    move-result-object v0

    const-string v1, "getConstructedClass(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final bridge synthetic a()LWe0;
    .locals 1

    .line 4
    invoke-virtual {p0}, LZf2;->S0()LYf2;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic a()Lkt;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZf2;->S0()LYf2;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic a()LlM;
    .locals 1

    .line 3
    invoke-virtual {p0}, LZf2;->S0()LYf2;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic a()Lmt;
    .locals 1

    .line 2
    invoke-virtual {p0}, LZf2;->S0()LYf2;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic c(LQg2;)LWe0;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LZf2;->T0(LQg2;)LZf2;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic c(LQg2;)LnM;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZf2;->T0(LQg2;)LZf2;

    move-result-object p1

    return-object p1
.end method

.method public final f()LAx;
    .locals 1

    .line 1
    iget-object v0, p0, LZf2;->F:Lag2;

    return-object v0
.end method

.method public final f()LlM;
    .locals 1

    .line 2
    iget-object v0, p0, LZf2;->F:Lag2;

    return-object v0
.end method

.method public final getReturnType()LtI0;
    .locals 1

    iget-object v0, p0, LYe0;->h:LtI0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method
