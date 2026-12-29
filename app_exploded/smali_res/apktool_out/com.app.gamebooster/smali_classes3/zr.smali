.class public final Lzr;
.super LVj1;
.source "SourceFile"

# interfaces
.implements LUj1;


# instance fields
.field public final h:Lvr;

.field public final i:LbA2;

.field public final j:LTs;

.field public k:Lqu1;

.field public l:LiS;


# direct methods
.method public constructor <init>(LRc0;LyR0;Ls11;Lqu1;Lvr;)V
    .locals 1

    const-string p2, "fqName"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "module"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p3, p1}, LVj1;-><init>(Ls11;LRc0;)V

    iput-object p5, p0, Lzr;->h:Lvr;

    new-instance p1, LbA2;

    iget-object p2, p4, Lqu1;->d:Lxu1;

    const-string p3, "getStrings(...)"

    invoke-static {p2, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p3, p4, Lqu1;->e:Lwu1;

    const-string v0, "getQualifiedNames(...)"

    invoke-static {p3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "strings"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "qualifiedNames"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p2, p1, LbA2;->a:Ljava/lang/Object;

    iput-object p3, p1, LbA2;->b:Ljava/lang/Object;

    iput-object p1, p0, Lzr;->i:LbA2;

    new-instance p2, LTs;

    new-instance p3, LMH;

    const/4 v0, 0x2

    invoke-direct {p3, p0, v0}, LMH;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p2, p4, p1, p5, p3}, LTs;-><init>(Lqu1;LbA2;Lvr;LMH;)V

    iput-object p2, p0, Lzr;->j:LTs;

    iput-object p4, p0, Lzr;->k:Lqu1;

    return-void
.end method


# virtual methods
.method public final I0(LMR;)V
    .locals 11

    const-string v0, "components"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lzr;->k:Lqu1;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    iput-object v1, p0, Lzr;->k:Lqu1;

    new-instance v2, LiS;

    iget-object v4, v0, Lqu1;->f:Lou1;

    const-string v0, "getPackage(...)"

    invoke-static {v4, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "scope of "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    new-instance v10, Li2;

    const/16 v0, 0xa

    invoke-direct {v10, p0, v0}, Li2;-><init>(Ljava/lang/Object;I)V

    iget-object v5, p0, Lzr;->i:LbA2;

    iget-object v6, p0, Lzr;->h:Lvr;

    const/4 v7, 0x0

    move-object v3, p0

    move-object v8, p1

    invoke-direct/range {v2 .. v10}, LiS;-><init>(LUj1;Lou1;Lq41;LRn;LlD0;LMR;Ljava/lang/String;Lte0;)V

    iput-object v2, v3, Lzr;->l:LiS;

    return-void

    :cond_0
    move-object v3, p0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Repeated call to DeserializedPackageFragmentImpl::initialize"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "builtins package fragment for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LVj1;->f:LRc0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " from "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, LIR;->j(LlM;)Ls11;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final y()LaZ0;
    .locals 1

    iget-object v0, p0, Lzr;->l:LiS;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "_memberScope"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method
