.class public abstract LKG;
.super Lr0;
.source "SourceFile"

# interfaces
.implements LBF;


# static fields
.field public static final a:LJG;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LJG;

    sget-object v1, LV81;->e:LV81;

    new-instance v2, LEb;

    const/16 v3, 0xf

    invoke-direct {v2, v3}, LEb;-><init>(I)V

    invoke-direct {v0, v1, v2}, LJG;-><init>(LGG;Lkotlin/jvm/functions/Function1;)V

    sput-object v0, LKG;->a:LJG;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    sget-object v0, LV81;->e:LV81;

    invoke-direct {p0, v0}, Lr0;-><init>(LGG;)V

    return-void
.end method


# virtual methods
.method public abstract g0(LHG;Ljava/lang/Runnable;)V
.end method

.method public final get(LGG;)LFG;
    .locals 3

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v1, p1, LJG;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    check-cast p1, LJG;

    invoke-virtual {p0}, Lr0;->getKey()LGG;

    move-result-object v1

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eq v1, p1, :cond_1

    iget-object v0, p1, LJG;->b:LGG;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    return-object v2

    :cond_1
    :goto_0
    iget-object p1, p1, LJG;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LFG;

    if-eqz p1, :cond_3

    return-object p1

    :cond_2
    sget-object v0, LV81;->e:LV81;

    if-ne v0, p1, :cond_3

    return-object p0

    :cond_3
    return-object v2
.end method

.method public h0(LHG;Ljava/lang/Runnable;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lpe0;->U(LKG;LHG;Ljava/lang/Runnable;)V

    return-void
.end method

.method public i0(LHG;)Z
    .locals 0

    instance-of p1, p0, LIi2;

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public j0(I)LKG;
    .locals 1

    invoke-static {p1}, Lje0;->k(I)V

    new-instance v0, LjO0;

    invoke-direct {v0, p0, p1}, LjO0;-><init>(LKG;I)V

    return-object v0
.end method

.method public final minusKey(LGG;)LHG;
    .locals 2

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v1, p1, LJG;

    if-eqz v1, :cond_2

    check-cast p1, LJG;

    invoke-virtual {p0}, Lr0;->getKey()LGG;

    move-result-object v1

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eq v1, p1, :cond_1

    iget-object v0, p1, LJG;->b:LGG;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    return-object p0

    :cond_1
    :goto_0
    iget-object p1, p1, LJG;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LFG;

    if-eqz p1, :cond_3

    goto :goto_1

    :cond_2
    sget-object v0, LV81;->e:LV81;

    if-ne v0, p1, :cond_3

    :goto_1
    sget-object p1, Lp00;->a:Lp00;

    return-object p1

    :cond_3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, LeM;->M(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
