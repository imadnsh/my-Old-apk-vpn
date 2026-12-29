.class public abstract LO32;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lj31;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lj31;

    new-instance v1, Lu00;

    sget-object v2, LX10;->a:LX10;

    sget-object v2, LX10;->b:LJ10;

    sget-object v3, LGZ1;->f:LRc0;

    const/4 v4, 0x0

    invoke-direct {v1, v2, v3, v4}, Lu00;-><init>(Ls11;LRc0;I)V

    sget-object v2, Lmx;->a:Lmx;

    sget-object v2, LGZ1;->g:LRc0;

    iget-object v2, v2, LRc0;->a:LSc0;

    invoke-virtual {v2}, LSc0;->f()Lo41;

    move-result-object v2

    sget-object v3, LyR0;->e:LpR0;

    invoke-direct {v0, v1, v2, v3}, Lj31;-><init>(Lu00;Lo41;LV02;)V

    sget-object v1, LN01;->e:LN01;

    iput-object v1, v0, Lj31;->h:LN01;

    sget-object v1, LKR;->e:LJR;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    iput-object v1, v0, Lj31;->i:LJR;

    sget-object v1, LRl2;->d:LRl2;

    const-string v5, "T"

    invoke-static {v5}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v5

    invoke-static {v0, v1, v5, v4, v3}, LFg2;->K0(LO;LRl2;Lo41;ILV02;)LFg2;

    move-result-object v1

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iget-object v3, v0, Lj31;->k:Ljava/util/ArrayList;

    if-nez v3, :cond_2

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v3, v0, Lj31;->k:Ljava/util/ArrayList;

    new-instance v1, Lsx;

    iget-object v4, v0, Lj31;->l:Ljava/util/ArrayList;

    iget-object v5, v0, Lj31;->m:LV02;

    invoke-direct {v1, v0, v3, v4, v5}, Lsx;-><init>(Lo11;Ljava/util/List;Ljava/util/Collection;LV02;)V

    iput-object v1, v0, Lj31;->j:Lsx;

    sget-object v1, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LWe0;

    check-cast v2, LYw;

    invoke-virtual {v0}, LO;->h()LKU1;

    move-result-object v3

    iput-object v3, v2, LYe0;->h:LtI0;

    goto :goto_0

    :cond_0
    sput-object v0, LO32;->a:Lj31;

    return-void

    :cond_1
    const/16 v0, 0xd

    invoke-static {v0}, Lj31;->R(I)V

    throw v2

    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Type parameters are already set for "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, LO;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    const/16 v0, 0x9

    invoke-static {v0}, Lj31;->R(I)V

    throw v2
.end method
