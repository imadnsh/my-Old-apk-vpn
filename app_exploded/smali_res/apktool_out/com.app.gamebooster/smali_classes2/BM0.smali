.class public final LBM0;
.super LmM;
.source "SourceFile"

# interfaces
.implements Lck1;


# static fields
.field public static final synthetic i:[LqF0;


# instance fields
.field public final d:Lt11;

.field public final e:LRc0;

.field public final f:LvR0;

.field public final g:LvR0;

.field public final h:LDM0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LFt1;

    const-class v1, LBM0;

    const-string v2, "fragments"

    const-string v3, "getFragments()Ljava/util/List;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const-string v3, "empty"

    const-string v5, "getEmpty()Z"

    invoke-static {v1, v3, v5, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v1, v2, v0

    sput-object v2, LBM0;->i:[LqF0;

    return-void
.end method

.method public constructor <init>(Lt11;LRc0;LyR0;)V
    .locals 3

    const-string v0, "fqName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "storageManager"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LW81;->c:LTd;

    iget-object v1, p2, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->c()Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object v1, LSc0;->e:Lo41;

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LSc0;->f()Lo41;

    move-result-object v1

    :goto_0
    invoke-direct {p0, v0, v1}, LmM;-><init>(LUd;Lo41;)V

    iput-object p1, p0, LBM0;->d:Lt11;

    iput-object p2, p0, LBM0;->e:LRc0;

    new-instance p1, LAM0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LAM0;-><init>(LBM0;I)V

    new-instance p2, LvR0;

    invoke-direct {p2, p3, p1}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p2, p0, LBM0;->f:LvR0;

    new-instance p1, LAM0;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LAM0;-><init>(LBM0;I)V

    new-instance p2, LvR0;

    invoke-direct {p2, p3, p1}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object p2, p0, LBM0;->g:LvR0;

    new-instance p1, LDM0;

    new-instance p2, LAM0;

    const/4 v0, 0x2

    invoke-direct {p2, p0, v0}, LAM0;-><init>(LBM0;I)V

    invoke-direct {p1, p3, p2}, LDM0;-><init>(LV02;Lte0;)V

    iput-object p1, p0, LBM0;->h:LDM0;

    return-void
.end method


# virtual methods
.method public final c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p1, p0, p2}, LpM;->E(LBM0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Lck1;

    if-eqz v0, :cond_0

    check-cast p1, Lck1;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    const/4 v0, 0x0

    if-nez p1, :cond_1

    return v0

    :cond_1
    check-cast p1, LBM0;

    iget-object v1, p1, LBM0;->e:LRc0;

    iget-object v2, p0, LBM0;->e:LRc0;

    invoke-static {v2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, LBM0;->d:Lt11;

    iget-object p1, p1, LBM0;->d:Lt11;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    return v0
.end method

.method public final f()LlM;
    .locals 2

    iget-object v0, p0, LBM0;->e:LRc0;

    iget-object v1, v0, LRc0;->a:LSc0;

    invoke-virtual {v1}, LSc0;->c()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    iget-object v1, p0, LBM0;->d:Lt11;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v0

    invoke-virtual {v1, v0}, Lt11;->L(LRc0;)Lck1;

    move-result-object v0

    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LBM0;->d:Lt11;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LBM0;->e:LRc0;

    invoke-virtual {v1}, LRc0;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
