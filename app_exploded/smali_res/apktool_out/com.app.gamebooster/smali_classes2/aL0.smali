.class public final LaL0;
.super LVj1;
.source "SourceFile"


# static fields
.field public static final synthetic n:[LqF0;


# instance fields
.field public final h:LxF1;

.field public final i:LTs;

.field public final j:LvR0;

.field public final k:LmD0;

.field public final l:LqR0;

.field public final m:LUd;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LFt1;

    const-class v1, LaL0;

    const-string v2, "binaryClasses"

    const-string v3, "getBinaryClasses$descriptors_jvm()Ljava/util/Map;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v0}, LJF1;->h(LEt1;)LhF0;

    move-result-object v0

    const-string v3, "partToFacade"

    const-string v5, "getPartToFacade()Ljava/util/HashMap;"

    invoke-static {v1, v3, v5, v4, v2}, LGD0;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILJF1;)LhF0;

    move-result-object v1

    const/4 v2, 0x2

    new-array v2, v2, [LqF0;

    aput-object v0, v2, v4

    const/4 v0, 0x1

    aput-object v1, v2, v0

    sput-object v2, LaL0;->n:[LqF0;

    return-void
.end method

.method public constructor <init>(LTs;LxF1;)V
    .locals 5

    const-string v0, "outerContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v1, v0, LsA0;->o:Ls11;

    iget-object v2, p2, LxF1;->a:LRc0;

    invoke-direct {p0, v1, v2}, LVj1;-><init>(Ls11;LRc0;)V

    iput-object p2, p0, LaL0;->h:LxF1;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {p1, p0, v1, v2}, LFB1;->R(LTs;Lpx;LnF1;I)LTs;

    move-result-object p1

    iput-object p1, p0, LaL0;->i:LTs;

    iget-object v0, v0, LsA0;->d:LbS;

    invoke-virtual {v0}, LbS;->c()LMR;

    move-result-object v0

    iget-object v0, v0, LMR;->c:Ljava/lang/Object;

    check-cast v0, LTA1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lo01;->g:Lo01;

    iget-object v0, p1, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v1, v0, LsA0;->a:LV02;

    new-instance v2, LZK0;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, LZK0;-><init>(LaL0;I)V

    move-object v3, v1

    check-cast v3, LyR0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, LvR0;

    invoke-direct {v4, v3, v2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v4, p0, LaL0;->j:LvR0;

    new-instance v2, LmD0;

    invoke-direct {v2, p1, p2, p0}, LmD0;-><init>(LTs;LxF1;LaL0;)V

    iput-object v2, p0, LaL0;->k:LmD0;

    new-instance v2, LZK0;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, LZK0;-><init>(LaL0;I)V

    move-object v3, v1

    check-cast v3, LyR0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, LqR0;

    invoke-direct {v4, v3, v2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v4, p0, LaL0;->l:LqR0;

    iget-object v0, v0, LsA0;->v:LiV1;

    iget-boolean v0, v0, LiV1;->b:Z

    if-eqz v0, :cond_0

    sget-object p1, LW81;->c:LTd;

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, LY51;->M(LTs;LbA0;)LSK0;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LaL0;->m:LUd;

    new-instance p1, LZK0;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, LZK0;-><init>(LaL0;I)V

    check-cast v1, LyR0;

    invoke-virtual {v1, p1}, LyR0;->a(Lte0;)LvR0;

    return-void
.end method


# virtual methods
.method public final getAnnotations()LUd;
    .locals 1

    iget-object v0, p0, LaL0;->m:LUd;

    return-object v0
.end method

.method public final getSource()LIX1;
    .locals 2

    new-instance v0, LK71;

    const/16 v1, 0x13

    invoke-direct {v0, p0, v1}, LK71;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Lazy Java package fragment: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LVj1;->f:LRc0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " of module "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LaL0;->i:LTs;

    iget-object v1, v1, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->o:Ls11;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final y()LaZ0;
    .locals 1

    iget-object v0, p0, LaL0;->k:LmD0;

    return-object v0
.end method
