.class public final LRw2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPw2;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public volatile c:J

.field public d:Landroid/os/HandlerThread;

.field public e:Ljava/util/HashMap;


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LRw2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 2

    iput p2, p0, LRw2;->a:I

    packed-switch p2, :pswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p2, 0x0

    .line 3
    iput-object p2, p0, LRw2;->b:Ljava/lang/Object;

    const-wide/16 v0, -0x1

    .line 4
    iput-wide v0, p0, LRw2;->c:J

    .line 5
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, LRw2;->e:Ljava/util/HashMap;

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    invoke-virtual {p0}, LRw2;->d()V

    return-void

    .line 8
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p2, 0x0

    .line 9
    iput-object p2, p0, LRw2;->b:Ljava/lang/Object;

    const-wide/16 v0, -0x1

    .line 10
    iput-wide v0, p0, LRw2;->c:J

    .line 11
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, LRw2;->e:Ljava/util/HashMap;

    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    invoke-virtual {p0}, LRw2;->d()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public static b(LRw2;Lyw2;)V
    .locals 8

    .line 6
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    iget-object v0, p1, Lyw2;->e:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const-wide/16 v2, 0x1770

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    sub-long/2addr v4, v6

    cmp-long v2, v4, v2

    if-gtz v2, :cond_0

    .line 9
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 10
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p1, Lyw2;->e:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 12
    iget-object v0, p1, Lyw2;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    sub-long/2addr v4, v6

    cmp-long v4, v4, v2

    if-gtz v4, :cond_2

    .line 14
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 15
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p1, Lyw2;->f:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 17
    iget-object v0, p1, Lyw2;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    sub-long/2addr v4, v6

    cmp-long v4, v4, v2

    if-gtz v4, :cond_4

    .line 19
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 20
    :cond_5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p1, Lyw2;->g:Ljava/util/ArrayList;

    .line 21
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 22
    iget-object v0, p1, Lyw2;->h:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    .line 23
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    sub-long/2addr v4, v6

    cmp-long v4, v4, v2

    if-gtz v4, :cond_6

    .line 24
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 25
    :cond_7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p1, Lyw2;->h:Ljava/util/ArrayList;

    return-void
.end method

.method public static c(LRw2;LMy2;Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    .locals 6

    .line 1
    iget p0, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    iput p0, p1, LMy2;->w:I

    .line 2
    iget p0, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    iput p0, p1, LMy2;->v:I

    const v0, 0x7fffffff

    if-ne p0, v0, :cond_0

    .line 3
    iget p0, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I

    iput p0, p1, LMy2;->v:I

    .line 4
    :cond_0
    iget p0, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    iput p0, p1, LMy2;->u:I

    if-ne p0, v0, :cond_1

    .line 5
    iget p0, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDataConnection:I

    iput p0, p1, LMy2;->u:I

    .line 6
    :cond_1
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    iget v1, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    const/4 v2, 0x2

    if-eq p0, v1, :cond_2

    iget p0, p1, LMy2;->v:I

    if-ne p0, v2, :cond_2

    const/4 p0, 0x0

    .line 8
    iput p0, p1, LMy2;->v:I

    .line 9
    :cond_2
    iget p0, p1, LMy2;->u:I

    if-eq p0, v0, :cond_19

    iget v1, p1, LMy2;->w:I

    if-eq v1, v0, :cond_19

    iget v3, p1, LMy2;->v:I

    if-ne v3, v0, :cond_3

    goto/16 :goto_0

    .line 10
    :cond_3
    iget v4, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCellID:I

    iput v4, p1, LMy2;->x:I

    .line 11
    iget p2, p2, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tChNumber:I

    iput p2, p1, LMy2;->y:I

    .line 12
    iget p2, p1, LMy2;->A:I

    const/4 v5, -0x1

    if-eq p2, v5, :cond_4

    if-eq v4, v5, :cond_4

    if-eq v4, p2, :cond_4

    if-eqz v3, :cond_4

    if-eq p0, v2, :cond_4

    iget p0, p1, LMy2;->B:I

    if-ne p0, v1, :cond_4

    .line 13
    invoke-static {v1}, LSw2;->t(I)Z

    move-result p0

    if-eqz p0, :cond_4

    .line 14
    iget p0, p1, LMy2;->a:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->a:I

    .line 15
    :cond_4
    iget p0, p1, LMy2;->z:I

    if-eq p0, v0, :cond_5

    iget p2, p1, LMy2;->y:I

    if-eq p2, v0, :cond_5

    if-ne p0, p2, :cond_5

    iget p0, p1, LMy2;->A:I

    if-eq p0, v5, :cond_5

    iget p2, p1, LMy2;->x:I

    if-eq p2, v5, :cond_5

    if-eq p2, p0, :cond_5

    iget p0, p1, LMy2;->v:I

    if-eqz p0, :cond_5

    iget p0, p1, LMy2;->u:I

    if-eq p0, v2, :cond_5

    iget p0, p1, LMy2;->B:I

    iget p2, p1, LMy2;->w:I

    if-ne p0, p2, :cond_5

    .line 16
    invoke-static {p2}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_5

    .line 17
    iget p0, p1, LMy2;->b:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->b:I

    .line 18
    :cond_5
    iget p0, p1, LMy2;->z:I

    if-eq p0, v0, :cond_6

    iget p2, p1, LMy2;->y:I

    if-eq p2, v0, :cond_6

    if-ne p0, p2, :cond_6

    iget p0, p1, LMy2;->A:I

    if-eq p0, v5, :cond_6

    iget p2, p1, LMy2;->x:I

    if-eq p2, v5, :cond_6

    if-eq p2, p0, :cond_6

    iget p0, p1, LMy2;->v:I

    if-eqz p0, :cond_6

    iget p0, p1, LMy2;->u:I

    if-eq p0, v2, :cond_6

    iget p0, p1, LMy2;->B:I

    iget p2, p1, LMy2;->w:I

    if-ne p0, p2, :cond_6

    .line 19
    invoke-static {p2}, LSw2;->H(I)Z

    move-result p0

    if-eqz p0, :cond_6

    .line 20
    iget p0, p1, LMy2;->c:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->c:I

    .line 21
    :cond_6
    iget p0, p1, LMy2;->A:I

    if-eq p0, v5, :cond_7

    iget p2, p1, LMy2;->x:I

    if-eq p2, v5, :cond_7

    if-eq p2, p0, :cond_7

    iget p0, p1, LMy2;->B:I

    iget p2, p1, LMy2;->w:I

    if-ne p0, p2, :cond_7

    .line 22
    invoke-static {p2}, LSw2;->t(I)Z

    move-result p0

    if-eqz p0, :cond_7

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_7

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_7

    .line 23
    iget p0, p1, LMy2;->d:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->d:I

    .line 24
    :cond_7
    iget p0, p1, LMy2;->z:I

    if-eq p0, v0, :cond_8

    iget p2, p1, LMy2;->y:I

    if-eq p2, v0, :cond_8

    if-ne p0, p2, :cond_8

    iget p0, p1, LMy2;->A:I

    if-eq p0, v5, :cond_8

    iget p2, p1, LMy2;->x:I

    if-eq p2, v5, :cond_8

    if-eq p2, p0, :cond_8

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_8

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_8

    iget p0, p1, LMy2;->B:I

    iget p2, p1, LMy2;->w:I

    if-ne p0, p2, :cond_8

    .line 25
    invoke-static {p2}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_8

    .line 26
    iget p0, p1, LMy2;->e:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->e:I

    .line 27
    :cond_8
    iget p0, p1, LMy2;->z:I

    if-eq p0, v0, :cond_9

    iget p2, p1, LMy2;->y:I

    if-eq p2, v0, :cond_9

    if-ne p0, p2, :cond_9

    iget p0, p1, LMy2;->A:I

    if-eq p0, v5, :cond_9

    iget p2, p1, LMy2;->x:I

    if-eq p2, v5, :cond_9

    if-eq p2, p0, :cond_9

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_9

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_9

    iget p0, p1, LMy2;->B:I

    iget p2, p1, LMy2;->w:I

    if-ne p0, p2, :cond_9

    .line 28
    invoke-static {p2}, LSw2;->H(I)Z

    move-result p0

    if-eqz p0, :cond_9

    .line 29
    iget p0, p1, LMy2;->f:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->f:I

    .line 30
    :cond_9
    iget p0, p1, LMy2;->z:I

    if-eq p0, v0, :cond_a

    iget p2, p1, LMy2;->y:I

    if-eq p2, v0, :cond_a

    if-eq p0, p2, :cond_a

    iget p0, p1, LMy2;->v:I

    if-eqz p0, :cond_a

    iget p0, p1, LMy2;->u:I

    if-eq p0, v2, :cond_a

    iget p0, p1, LMy2;->B:I

    iget p2, p1, LMy2;->w:I

    if-ne p0, p2, :cond_a

    .line 31
    invoke-static {p2}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_a

    .line 32
    iget p0, p1, LMy2;->g:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->g:I

    .line 33
    :cond_a
    iget p0, p1, LMy2;->z:I

    if-eq p0, v0, :cond_b

    iget p2, p1, LMy2;->y:I

    if-eq p2, v0, :cond_b

    if-eq p0, p2, :cond_b

    iget p0, p1, LMy2;->v:I

    if-eqz p0, :cond_b

    iget p0, p1, LMy2;->u:I

    if-eq p0, v2, :cond_b

    iget p0, p1, LMy2;->B:I

    iget p2, p1, LMy2;->w:I

    if-ne p0, p2, :cond_b

    .line 34
    invoke-static {p2}, LSw2;->H(I)Z

    move-result p0

    if-eqz p0, :cond_b

    .line 35
    iget p0, p1, LMy2;->h:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->h:I

    .line 36
    :cond_b
    iget p0, p1, LMy2;->z:I

    if-eq p0, v0, :cond_c

    iget p2, p1, LMy2;->y:I

    if-eq p2, v0, :cond_c

    if-eq p0, p2, :cond_c

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_c

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_c

    iget p0, p1, LMy2;->B:I

    iget p2, p1, LMy2;->w:I

    if-ne p0, p2, :cond_c

    .line 37
    invoke-static {p2}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_c

    .line 38
    iget p0, p1, LMy2;->i:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->i:I

    .line 39
    :cond_c
    iget p0, p1, LMy2;->z:I

    if-eq p0, v0, :cond_d

    iget p2, p1, LMy2;->y:I

    if-eq p2, v0, :cond_d

    if-eq p0, p2, :cond_d

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_d

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_d

    iget p0, p1, LMy2;->B:I

    iget p2, p1, LMy2;->w:I

    if-ne p0, p2, :cond_d

    .line 40
    invoke-static {p2}, LSw2;->H(I)Z

    move-result p0

    if-eqz p0, :cond_d

    .line 41
    iget p0, p1, LMy2;->j:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->j:I

    .line 42
    :cond_d
    iget p0, p1, LMy2;->B:I

    invoke-static {p0}, LSw2;->t(I)Z

    move-result p0

    if-eqz p0, :cond_e

    iget p0, p1, LMy2;->w:I

    .line 43
    invoke-static {p0}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_e

    iget p0, p1, LMy2;->v:I

    if-eqz p0, :cond_e

    iget p0, p1, LMy2;->u:I

    if-eq p0, v2, :cond_e

    .line 44
    iget p0, p1, LMy2;->k:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->k:I

    .line 45
    :cond_e
    iget p0, p1, LMy2;->w:I

    invoke-static {p0}, LSw2;->t(I)Z

    move-result p0

    if-eqz p0, :cond_f

    iget p0, p1, LMy2;->B:I

    .line 46
    invoke-static {p0}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_f

    iget p0, p1, LMy2;->v:I

    if-eqz p0, :cond_f

    iget p0, p1, LMy2;->u:I

    if-eq p0, v2, :cond_f

    .line 47
    iget p0, p1, LMy2;->l:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->l:I

    .line 48
    :cond_f
    iget p0, p1, LMy2;->B:I

    invoke-static {p0}, LSw2;->H(I)Z

    move-result p0

    if-eqz p0, :cond_10

    iget p0, p1, LMy2;->w:I

    .line 49
    invoke-static {p0}, LSw2;->t(I)Z

    move-result p0

    if-eqz p0, :cond_10

    iget p0, p1, LMy2;->v:I

    if-eqz p0, :cond_10

    iget p0, p1, LMy2;->u:I

    if-eq p0, v2, :cond_10

    .line 50
    iget p0, p1, LMy2;->m:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->m:I

    .line 51
    :cond_10
    iget p0, p1, LMy2;->B:I

    invoke-static {p0}, LSw2;->H(I)Z

    move-result p0

    if-eqz p0, :cond_11

    iget p0, p1, LMy2;->w:I

    .line 52
    invoke-static {p0}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_11

    iget p0, p1, LMy2;->v:I

    if-eqz p0, :cond_11

    iget p0, p1, LMy2;->u:I

    if-eq p0, v2, :cond_11

    .line 53
    iget p0, p1, LMy2;->n:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->n:I

    .line 54
    :cond_11
    iget p0, p1, LMy2;->B:I

    invoke-static {p0}, LSw2;->t(I)Z

    move-result p0

    if-eqz p0, :cond_12

    iget p0, p1, LMy2;->w:I

    .line 55
    invoke-static {p0}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_12

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_12

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_12

    .line 56
    iget p0, p1, LMy2;->o:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->o:I

    .line 57
    :cond_12
    iget p0, p1, LMy2;->B:I

    invoke-static {p0}, LSw2;->t(I)Z

    move-result p0

    if-eqz p0, :cond_13

    iget p0, p1, LMy2;->w:I

    .line 58
    invoke-static {p0}, LSw2;->H(I)Z

    move-result p0

    if-eqz p0, :cond_13

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_13

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_13

    .line 59
    iget p0, p1, LMy2;->p:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->p:I

    .line 60
    :cond_13
    iget p0, p1, LMy2;->B:I

    invoke-static {p0}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_14

    iget p0, p1, LMy2;->w:I

    .line 61
    invoke-static {p0}, LSw2;->t(I)Z

    move-result p0

    if-eqz p0, :cond_14

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_14

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_14

    .line 62
    iget p0, p1, LMy2;->q:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->q:I

    .line 63
    :cond_14
    iget p0, p1, LMy2;->w:I

    invoke-static {p0}, LSw2;->H(I)Z

    move-result p0

    if-eqz p0, :cond_15

    iget p0, p1, LMy2;->B:I

    .line 64
    invoke-static {p0}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_15

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_15

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_15

    .line 65
    iget p0, p1, LMy2;->r:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->r:I

    .line 66
    :cond_15
    iget p0, p1, LMy2;->B:I

    invoke-static {p0}, LSw2;->H(I)Z

    move-result p0

    if-eqz p0, :cond_16

    iget p0, p1, LMy2;->w:I

    .line 67
    invoke-static {p0}, LSw2;->t(I)Z

    move-result p0

    if-eqz p0, :cond_16

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_16

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_16

    .line 68
    iget p0, p1, LMy2;->s:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->s:I

    .line 69
    :cond_16
    iget p0, p1, LMy2;->B:I

    invoke-static {p0}, LSw2;->H(I)Z

    move-result p0

    if-eqz p0, :cond_17

    iget p0, p1, LMy2;->w:I

    .line 70
    invoke-static {p0}, LSw2;->A(I)Z

    move-result p0

    if-eqz p0, :cond_17

    iget p0, p1, LMy2;->v:I

    if-nez p0, :cond_17

    iget p0, p1, LMy2;->u:I

    if-ne p0, v2, :cond_17

    .line 71
    iget p0, p1, LMy2;->t:I

    add-int/lit8 p0, p0, 0x1

    iput p0, p1, LMy2;->t:I

    .line 72
    :cond_17
    iget p0, p1, LMy2;->w:I

    iput p0, p1, LMy2;->B:I

    .line 73
    iget p0, p1, LMy2;->y:I

    if-eq p0, v0, :cond_18

    .line 74
    iput p0, p1, LMy2;->z:I

    .line 75
    :cond_18
    iget p0, p1, LMy2;->x:I

    if-eq p0, v5, :cond_19

    .line 76
    iput p0, p1, LMy2;->A:I

    :cond_19
    :goto_0
    return-void
.end method

.method public static d(Ljava/util/List;Landroid/util/SparseIntArray;)V
    .locals 7

    .line 1
    invoke-static {p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getServingCellInfo(Ljava/util/List;)Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    move-result-object v0

    .line 2
    invoke-static {p0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNeighborCellInfoList(Ljava/util/List;)Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_e

    if-nez v0, :cond_0

    goto/16 :goto_3

    .line 3
    :cond_0
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmRssi()Ljava/lang/Integer;

    move-result-object v1

    const v2, 0x7fffffff

    if-eqz v1, :cond_1

    .line 4
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmRssi()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getWcdmaRscp()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 6
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getWcdmaRscp()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_0

    .line 7
    :cond_2
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrp()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 8
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrp()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_0

    .line 9
    :cond_3
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrp()Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_4

    .line 10
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrp()Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_0

    :cond_4
    move v1, v2

    .line 11
    :goto_0
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getType()Ljava/lang/String;

    move-result-object v3

    .line 12
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getChannelNumber()I

    move-result v0

    if-eq v1, v2, :cond_e

    if-ne v0, v2, :cond_5

    goto/16 :goto_3

    :cond_5
    add-int/lit8 v1, v1, -0x5

    .line 13
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v2, 0x0

    :cond_6
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    .line 14
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmRssi()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_7

    .line 15
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmRssi()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_2

    .line 16
    :cond_7
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getWcdmaRscp()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_8

    .line 17
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getWcdmaRscp()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_2

    .line 18
    :cond_8
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrp()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_9

    .line 19
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrp()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_2

    .line 20
    :cond_9
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrp()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_6

    .line 21
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrp()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    :goto_2
    const/16 v6, -0x33

    if-gt v5, v6, :cond_6

    const/16 v6, -0x6e

    if-gt v5, v6, :cond_a

    goto :goto_1

    .line 22
    :cond_a
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getType()Ljava/lang/String;

    move-result-object v6

    .line 23
    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getChannelNumber()I

    move-result v4

    if-le v5, v1, :cond_6

    if-ne v4, v0, :cond_6

    .line 24
    invoke-virtual {v3, v6}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_6

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_b
    if-nez v2, :cond_c

    goto :goto_3

    :cond_c
    const/4 p0, -0x1

    .line 25
    invoke-virtual {p1, v2, p0}, Landroid/util/SparseIntArray;->get(II)I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, p0, :cond_d

    .line 26
    invoke-virtual {p1, v2, v1}, Landroid/util/SparseIntArray;->put(II)V

    return-void

    .line 27
    :cond_d
    invoke-virtual {p1, v2}, Landroid/util/SparseIntArray;->get(I)I

    move-result p0

    add-int/2addr p0, v1

    invoke-virtual {p1, v2, p0}, Landroid/util/SparseIntArray;->put(II)V

    :cond_e
    :goto_3
    return-void
.end method

.method public static f(LRw2;Ljava/lang/String;Lyw2;)Z
    .locals 1

    const-string p0, "Gsm"

    invoke-virtual {p1, p0}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result p0

    const/4 v0, 0x2

    if-eqz p0, :cond_0

    iget-object p0, p2, Lyw2;->e:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p0

    if-lt p0, v0, :cond_3

    goto :goto_0

    :cond_0
    const-string p0, "Wcdma"

    invoke-virtual {p1, p0}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_1

    iget-object p0, p2, Lyw2;->f:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p0

    if-lt p0, v0, :cond_3

    goto :goto_0

    :cond_1
    const-string p0, "Lte"

    invoke-virtual {p1, p0}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_2

    iget-object p0, p2, Lyw2;->g:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p0

    if-lt p0, v0, :cond_3

    goto :goto_0

    :cond_2
    const-string p0, "Nr"

    invoke-virtual {p1, p0}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_3

    iget-object p0, p2, Lyw2;->h:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p0

    if-lt p0, v0, :cond_3

    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_3
    const/4 p0, 0x0

    return p0
.end method

.method private final g(Lorg/json/JSONObject;)V
    .locals 36

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    const-string v2, "subId_"

    invoke-virtual {v1}, LRw2;->a()Z

    move-result v3

    if-nez v3, :cond_0

    const-string v0, "SignalStrengthModule::getJsonResult: INVALID result"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    :try_start_0
    iget-object v3, v1, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    iget-object v5, v1, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LfA2;

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_2

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Lorg/json/JSONObject;

    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v0, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1

    :catch_0
    move-exception v0

    goto/16 :goto_1f

    :cond_2
    :goto_1
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lorg/json/JSONObject;

    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    new-instance v7, Lorg/json/JSONObject;

    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    new-instance v8, Lorg/json/JSONObject;

    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    new-instance v9, Lorg/json/JSONObject;

    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V

    new-instance v10, Lorg/json/JSONObject;

    invoke-direct {v10}, Lorg/json/JSONObject;-><init>()V

    new-instance v11, Lorg/json/JSONObject;

    invoke-direct {v11}, Lorg/json/JSONObject;-><init>()V

    new-instance v12, Lorg/json/JSONObject;

    invoke-direct {v12}, Lorg/json/JSONObject;-><init>()V

    new-instance v13, Lorg/json/JSONObject;

    invoke-direct {v13}, Lorg/json/JSONObject;-><init>()V

    new-instance v14, Lorg/json/JSONObject;

    invoke-direct {v14}, Lorg/json/JSONObject;-><init>()V

    new-instance v15, Lorg/json/JSONObject;

    invoke-direct {v15}, Lorg/json/JSONObject;-><init>()V

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v16, v2

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v17, v3

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v18, v4

    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v19, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v20, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v21, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v22, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v23, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v24, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v25, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v26, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v27, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v28, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v29, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v30, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v31, v1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v32, v1

    iget-object v1, v5, LfA2;->a:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v33

    if-eqz v33, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v33

    move-object/from16 v34, v1

    move-object/from16 v1, v33

    check-cast v1, Ljava/lang/Long;

    move-object/from16 v33, v4

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v35, v3

    iget-object v3, v5, LfA2;->a:Ljava/util/HashMap;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v6, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v4, v33

    move-object/from16 v1, v34

    move-object/from16 v3, v35

    goto :goto_2

    :catch_1
    move-exception v0

    move-object/from16 v1, p0

    goto/16 :goto_1f

    :cond_3
    move-object/from16 v35, v3

    move-object/from16 v33, v4

    iget-object v1, v5, LfA2;->b:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v34, v1

    iget-object v1, v5, LfA2;->b:Ljava/util/HashMap;

    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v7, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v1, v34

    goto :goto_3

    :cond_4
    iget-object v1, v5, LfA2;->c:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v34, v1

    iget-object v1, v5, LfA2;->c:Ljava/util/HashMap;

    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v8, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v1, v34

    goto :goto_4

    :cond_5
    iget-object v1, v5, LfA2;->d:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    iget-object v8, v5, LfA2;->d:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v9, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_5

    :cond_6
    iget-object v1, v5, LfA2;->e:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    iget-object v8, v5, LfA2;->e:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v10, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_6

    :cond_7
    iget-object v1, v5, LfA2;->f:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    iget-object v8, v5, LfA2;->f:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v11, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_7

    :cond_8
    iget-object v1, v5, LfA2;->g:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    iget-object v8, v5, LfA2;->g:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v12, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_8

    :cond_9
    iget-object v1, v5, LfA2;->h:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    iget-object v8, v5, LfA2;->h:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v13, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_9

    :cond_a
    iget-object v1, v5, LfA2;->i:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    iget-object v8, v5, LfA2;->i:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v14, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_a

    :cond_b
    iget-object v1, v5, LfA2;->j:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    iget-object v8, v5, LfA2;->j:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v15, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_b

    :cond_c
    iget-object v1, v5, LfA2;->k:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    iget-object v8, v5, LfA2;->k:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_c

    :cond_d
    iget-object v1, v5, LfA2;->l:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    iget-object v8, v5, LfA2;->l:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_d

    :cond_e
    iget-object v1, v5, LfA2;->m:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    iget-object v8, v5, LfA2;->m:Ljava/util/HashMap;

    invoke-virtual {v8, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v8, v35

    invoke-virtual {v8, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v35, v8

    goto :goto_e

    :cond_f
    move-object/from16 v8, v35

    iget-object v1, v5, LfA2;->n:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_10

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v34, v1

    iget-object v1, v5, LfA2;->n:Ljava/util/HashMap;

    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v3, v33

    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v33, v3

    move-object/from16 v1, v34

    goto :goto_f

    :cond_10
    move-object/from16 v3, v33

    iget-object v1, v5, LfA2;->o:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_10
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_11

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    move-object/from16 v33, v1

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v34, v3

    iget-object v3, v5, LfA2;->o:Ljava/util/HashMap;

    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v19

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v19, v4

    move-object/from16 v1, v33

    move-object/from16 v3, v34

    goto :goto_10

    :cond_11
    move-object/from16 v34, v3

    move-object/from16 v4, v19

    iget-object v1, v5, LfA2;->p:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_11
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_12

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v33, v4

    iget-object v4, v5, LfA2;->p:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v20

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v20, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v33

    goto :goto_11

    :cond_12
    move-object/from16 v33, v4

    move-object/from16 v4, v20

    iget-object v1, v5, LfA2;->q:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_12
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_13

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v20, v4

    iget-object v4, v5, LfA2;->q:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v21

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v21, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v20

    goto :goto_12

    :cond_13
    move-object/from16 v20, v4

    move-object/from16 v4, v21

    iget-object v1, v5, LfA2;->r:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_13
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v21, v4

    iget-object v4, v5, LfA2;->r:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v22

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v22, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v21

    goto :goto_13

    :cond_14
    move-object/from16 v21, v4

    move-object/from16 v4, v22

    iget-object v1, v5, LfA2;->s:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_14
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_15

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v22, v4

    iget-object v4, v5, LfA2;->s:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v23

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v23, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v22

    goto :goto_14

    :cond_15
    move-object/from16 v22, v4

    move-object/from16 v4, v23

    iget-object v1, v5, LfA2;->t:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_15
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_16

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v23, v4

    iget-object v4, v5, LfA2;->t:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v24

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v24, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v23

    goto :goto_15

    :cond_16
    move-object/from16 v23, v4

    move-object/from16 v4, v24

    iget-object v1, v5, LfA2;->u:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_16
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_17

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v24, v4

    iget-object v4, v5, LfA2;->u:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v25

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v25, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v24

    goto :goto_16

    :cond_17
    move-object/from16 v24, v4

    move-object/from16 v4, v25

    iget-object v1, v5, LfA2;->v:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_17
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_18

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v25, v4

    iget-object v4, v5, LfA2;->v:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v26

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v26, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v25

    goto :goto_17

    :cond_18
    move-object/from16 v25, v4

    move-object/from16 v4, v26

    iget-object v1, v5, LfA2;->w:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_18
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_19

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v26, v4

    iget-object v4, v5, LfA2;->w:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v27

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v27, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v26

    goto :goto_18

    :cond_19
    move-object/from16 v26, v4

    move-object/from16 v4, v27

    iget-object v1, v5, LfA2;->x:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_19
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v27, v4

    iget-object v4, v5, LfA2;->x:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v28

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v28, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v27

    goto :goto_19

    :cond_1a
    move-object/from16 v27, v4

    move-object/from16 v4, v28

    iget-object v1, v5, LfA2;->y:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v28, v4

    iget-object v4, v5, LfA2;->y:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v29

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v29, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v28

    goto :goto_1a

    :cond_1b
    move-object/from16 v28, v4

    move-object/from16 v4, v29

    iget-object v1, v5, LfA2;->z:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v29, v4

    iget-object v4, v5, LfA2;->z:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v30

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v30, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v29

    goto :goto_1b

    :cond_1c
    move-object/from16 v29, v4

    move-object/from16 v4, v30

    iget-object v1, v5, LfA2;->A:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v30, v4

    iget-object v4, v5, LfA2;->A:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v31

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v31, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v30

    goto :goto_1c

    :cond_1d
    move-object/from16 v30, v4

    move-object/from16 v4, v31

    iget-object v1, v5, LfA2;->B:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    move-object/from16 v19, v1

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v31, v4

    iget-object v4, v5, LfA2;->B:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, v32

    invoke-virtual {v4, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    move-object/from16 v32, v4

    move-object/from16 v1, v19

    move-object/from16 v4, v31

    goto :goto_1d

    :cond_1e
    move-object/from16 v1, p0

    move-object/from16 v31, v4

    move-object/from16 v4, v32

    :try_start_2
    iget-object v3, v1, LRw2;->b:Ljava/lang/Object;

    check-cast v3, Landroid/content/Context;

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    invoke-virtual {v3}, LDz2;->B()Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v3

    invoke-virtual {v6}, Lorg/json/JSONObject;->length()I

    move-result v5

    if-lez v5, :cond_1f

    if-eqz v3, :cond_1f

    iget-boolean v3, v3, Lcom/speedchecker/android/sdk/Models/Config/Config;->sendSignalStrengthDetails:Z

    if-eqz v3, :cond_1f

    const-string v3, "SignalStrengthList"

    move-object/from16 v5, v18

    invoke-virtual {v5, v3, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1e

    :cond_1f
    move-object/from16 v5, v18

    :goto_1e
    invoke-virtual {v7}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_20

    const-string v3, "ServiceStateList"

    invoke-virtual {v5, v3, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_20
    invoke-virtual {v9}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_21

    const-string v3, "GSM_RSSIList"

    invoke-virtual {v5, v3, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_21
    invoke-virtual {v10}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_22

    const-string v3, "GSM_BERList"

    invoke-virtual {v5, v3, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_22
    invoke-virtual {v11}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_23

    const-string v3, "CDMA_dBmList"

    invoke-virtual {v5, v3, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_23
    invoke-virtual {v12}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_24

    const-string v3, "CDMA_ECIOList"

    invoke-virtual {v5, v3, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_24
    invoke-virtual {v13}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_25

    const-string v3, "LTE_RSRPList"

    invoke-virtual {v5, v3, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_25
    invoke-virtual {v14}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_26

    const-string v3, "LTE_RSRQList"

    invoke-virtual {v5, v3, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_26
    invoke-virtual {v15}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_27

    const-string v3, "LTE_RSSNRList"

    invoke-virtual {v5, v3, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_27
    invoke-virtual {v0}, Lorg/json/JSONObject;->length()I

    move-result v3

    if-lez v3, :cond_28

    const-string v3, "LTE_CQIList"

    invoke-virtual {v5, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_28
    invoke-virtual {v2}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_29

    const-string v0, "NR_SS_SINR"

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_29
    invoke-virtual {v8}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_2a

    const-string v0, "NR_SS_RSRQ"

    invoke-virtual {v5, v0, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2a
    invoke-virtual/range {v34 .. v34}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_2b

    const-string v0, "NR_SS_RSRP"

    move-object/from16 v3, v34

    invoke-virtual {v5, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2b
    invoke-virtual/range {v33 .. v33}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_2c

    const-string v0, "NR_CSI_SINR"

    move-object/from16 v2, v33

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2c
    invoke-virtual/range {v20 .. v20}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_2d

    const-string v0, "NR_CSI_RSRQ"

    move-object/from16 v2, v20

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2d
    invoke-virtual/range {v21 .. v21}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_2e

    const-string v0, "NR_CSI_RSRP"

    move-object/from16 v2, v21

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2e
    invoke-virtual/range {v22 .. v22}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_2f

    const-string v0, "TDSCDMA_RSRP"

    move-object/from16 v2, v22

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2f
    invoke-virtual/range {v23 .. v23}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_30

    const-string v0, "TDSCDMA_LEVEL"

    move-object/from16 v2, v23

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_30
    invoke-virtual/range {v24 .. v24}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_31

    const-string v0, "GSM_LEVEL"

    move-object/from16 v2, v24

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_31
    invoke-virtual/range {v25 .. v25}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_32

    const-string v0, "GSM_TIMING_ADVANCE"

    move-object/from16 v2, v25

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_32
    invoke-virtual/range {v26 .. v26}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_33

    const-string v0, "EVDO_SNR"

    move-object/from16 v2, v26

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_33
    invoke-virtual/range {v27 .. v27}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_34

    const-string v0, "CDMA_LEVEL"

    move-object/from16 v2, v27

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_34
    invoke-virtual/range {v28 .. v28}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_35

    const-string v0, "LTE_RSSI"

    move-object/from16 v2, v28

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_35
    invoke-virtual/range {v29 .. v29}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_36

    const-string v0, "LTE_LEVEL"

    move-object/from16 v2, v29

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_36
    invoke-virtual/range {v30 .. v30}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_37

    const-string v0, "LTE_TIMING_ADVANCE"

    move-object/from16 v2, v30

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_37
    invoke-virtual/range {v31 .. v31}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_38

    const-string v0, "WCDMA_RSCP"

    move-object/from16 v2, v31

    invoke-virtual {v5, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_38
    invoke-virtual {v4}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_39

    const-string v0, "NR_LEVEL"

    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :cond_39
    move-object/from16 v0, p1

    move-object/from16 v2, v16

    move-object/from16 v3, v17

    goto/16 :goto_0

    :goto_1f
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_3a
    const-wide/16 v2, -0x1

    iput-wide v2, v1, LRw2;->c:J

    return-void
.end method


# virtual methods
.method public final varargs a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    .locals 3

    iget v0, p0, LRw2;->a:I

    packed-switch v0, :pswitch_data_0

    if-nez p2, :cond_0

    goto :goto_0

    .line 123
    :cond_0
    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v0

    sget-object v1, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v0, v1, :cond_2

    .line 124
    :cond_1
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "SignalStrength"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    .line 125
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_2
    if-eqz p1, :cond_3

    .line 126
    new-instance v0, Landroid/location/Location;

    invoke-direct {v0, p1}, Landroid/location/Location;-><init>(Landroid/location/Location;)V

    .line 127
    :cond_3
    new-instance p1, Landroid/os/Handler;

    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Lio/sentry/android/core/J0;

    const/16 v1, 0xe

    invoke-direct {v0, v1, p0, p2}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void

    :pswitch_0
    if-nez p2, :cond_4

    .line 128
    const-string p1, "@ PoorDominanceModule::start(): pState == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_1

    .line 129
    :cond_4
    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v0

    sget-object v1, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v0, v1, :cond_6

    .line 130
    :cond_5
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "PoorDominance"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    .line 131
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_6
    if-eqz p1, :cond_7

    .line 132
    new-instance v0, Landroid/location/Location;

    invoke-direct {v0, p1}, Landroid/location/Location;-><init>(Landroid/location/Location;)V

    iput-object v0, p0, LRw2;->b:Ljava/lang/Object;

    .line 133
    :cond_7
    new-instance p1, Landroid/os/Handler;

    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Lhy2;

    const/16 v1, 0x8

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2, p2, v1}, Lhy2;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_1
    return-void

    :pswitch_1
    if-nez p2, :cond_8

    .line 134
    const-string p1, "@ MobilityAndHOsModule::start(): pState == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_2

    .line 135
    :cond_8
    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v0

    sget-object v1, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v0, v1, :cond_a

    .line 136
    :cond_9
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "MobilityAndHOs"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    .line 137
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_a
    if-eqz p1, :cond_b

    .line 138
    new-instance v0, Landroid/location/Location;

    invoke-direct {v0, p1}, Landroid/location/Location;-><init>(Landroid/location/Location;)V

    iput-object v0, p0, LRw2;->b:Ljava/lang/Object;

    .line 139
    :cond_b
    new-instance p1, Landroid/os/Handler;

    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Lhy2;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2, p2, v1}, Lhy2;-><init>(Ljava/lang/Object;ZLjava/lang/Object;I)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_2
    return-void

    :pswitch_2
    if-nez p2, :cond_c

    .line 140
    const-string p1, "@ CoverageModule::start(): pState == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_3

    :cond_c
    if-eqz p1, :cond_d

    .line 141
    new-instance v0, Landroid/location/Location;

    invoke-direct {v0, p1}, Landroid/location/Location;-><init>(Landroid/location/Location;)V

    iput-object v0, p0, LRw2;->b:Ljava/lang/Object;

    .line 142
    :cond_d
    iget-object p1, p0, LRw2;->d:Landroid/os/HandlerThread;

    if-eqz p1, :cond_e

    invoke-virtual {p1}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object p1

    sget-object v0, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne p1, v0, :cond_f

    .line 143
    :cond_e
    new-instance p1, Landroid/os/HandlerThread;

    const-string v0, "Coverage"

    invoke-direct {p1, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, LRw2;->d:Landroid/os/HandlerThread;

    .line 144
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 145
    :cond_f
    new-instance p1, Landroid/os/Handler;

    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Lp80;

    const/16 v1, 0x1b

    invoke-direct {v0, v1, p0, p2}, Lp80;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_3
    return-void

    :pswitch_3
    if-nez p2, :cond_10

    .line 146
    const-string p1, "@ CallBlock::start(): pState == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_4

    .line 147
    :cond_10
    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object v0

    sget-object v1, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne v0, v1, :cond_12

    .line 148
    :cond_11
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "CallBlock"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    .line 149
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_12
    if-eqz p1, :cond_13

    .line 150
    new-instance v0, Landroid/location/Location;

    invoke-direct {v0, p1}, Landroid/location/Location;-><init>(Landroid/location/Location;)V

    iput-object v0, p0, LRw2;->b:Ljava/lang/Object;

    .line 151
    :cond_13
    new-instance p1, Landroid/os/Handler;

    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Lp80;

    const/16 v1, 0x17

    invoke-direct {v0, v1, p0, p2}, Lp80;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_4
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final a(Lorg/json/JSONObject;)V
    .locals 6

    iget v0, p0, LRw2;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-direct {p0, p1}, LRw2;->g(Lorg/json/JSONObject;)V

    return-void

    .line 1
    :pswitch_0
    const-string v0, "subId_"

    const-string v1, "PoorDominanceModule::getJsonResult()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, LRw2;->a()Z

    move-result v1

    if-nez v1, :cond_0

    .line 3
    const-string p1, "PoorDominanceModule::getJsonResult: INVALID result"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_3

    .line 4
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    :try_start_0
    iget-object v1, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 6
    iget-object v3, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LZz2;

    if-nez v3, :cond_2

    goto :goto_0

    .line 7
    :cond_2
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_3

    .line 8
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    .line 9
    :cond_3
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/json/JSONObject;

    .line 10
    iget-object v4, v3, LZz2;->a:Landroid/util/SparseIntArray;

    invoke-virtual {v4}, Landroid/util/SparseIntArray;->size()I

    move-result v4

    if-lez v4, :cond_1

    .line 11
    const-string v4, "PoorDominance"

    iget-object v3, v3, LZz2;->a:Landroid/util/SparseIntArray;

    invoke-static {v3}, LSw2;->j(Landroid/util/SparseIntArray;)Lorg/json/JSONObject;

    move-result-object v3

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 12
    :goto_2
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_4
    const-wide/16 v0, -0x1

    .line 13
    iput-wide v0, p0, LRw2;->c:J

    :goto_3
    return-void

    .line 14
    :pswitch_1
    const-string v0, "subId_"

    const-string v1, "MobilityAndHOsModule::getJsonResult()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    .line 15
    invoke-virtual {p0}, LRw2;->a()Z

    move-result v1

    if-nez v1, :cond_5

    .line 16
    const-string p1, "MobilityAndHOsModule::getJsonResult: INVALID result"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_7

    .line 17
    :cond_5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    :try_start_1
    iget-object v1, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_6
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 19
    iget-object v3, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LMy2;

    if-nez v3, :cond_7

    goto :goto_4

    .line 20
    :cond_7
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_8

    .line 21
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_5

    :catch_1
    move-exception p1

    goto/16 :goto_6

    .line 22
    :cond_8
    :goto_5
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/json/JSONObject;

    .line 23
    iget v4, v3, LMy2;->a:I

    if-eqz v4, :cond_9

    .line 24
    const-string v5, "voiceIntraFreqHO_gsm"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 25
    :cond_9
    iget v4, v3, LMy2;->b:I

    if-eqz v4, :cond_a

    .line 26
    const-string v5, "voiceIntraFreqHO_3g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 27
    :cond_a
    iget v4, v3, LMy2;->c:I

    if-eqz v4, :cond_b

    .line 28
    const-string v5, "voiceIntraFreqHO_lte"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 29
    :cond_b
    iget v4, v3, LMy2;->d:I

    if-eqz v4, :cond_c

    .line 30
    const-string v5, "dataIntraFreqHO_gsm"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 31
    :cond_c
    iget v4, v3, LMy2;->e:I

    if-eqz v4, :cond_d

    .line 32
    const-string v5, "dataIntraFreqHO_3g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 33
    :cond_d
    iget v4, v3, LMy2;->f:I

    if-eqz v4, :cond_e

    .line 34
    const-string v5, "dataIntraFreqHO_lte"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 35
    :cond_e
    iget v4, v3, LMy2;->g:I

    if-eqz v4, :cond_f

    .line 36
    const-string v5, "voiceInterFreqHO_3g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 37
    :cond_f
    iget v4, v3, LMy2;->h:I

    if-eqz v4, :cond_10

    .line 38
    const-string v5, "voiceInterFreqHO_lte"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 39
    :cond_10
    iget v4, v3, LMy2;->i:I

    if-eqz v4, :cond_11

    .line 40
    const-string v5, "dataInterFreqHO_3g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 41
    :cond_11
    iget v4, v3, LMy2;->j:I

    if-eqz v4, :cond_12

    .line 42
    const-string v5, "dataInterFreqHO_lte"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 43
    :cond_12
    iget v4, v3, LMy2;->k:I

    if-eqz v4, :cond_13

    .line 44
    const-string v5, "voiceInterRATHO_2g3g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 45
    :cond_13
    iget v4, v3, LMy2;->l:I

    if-eqz v4, :cond_14

    .line 46
    const-string v5, "voiceInterRATHO_3g2g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 47
    :cond_14
    iget v4, v3, LMy2;->m:I

    if-eqz v4, :cond_15

    .line 48
    const-string v5, "SRVCC_4g2g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 49
    :cond_15
    iget v4, v3, LMy2;->n:I

    if-eqz v4, :cond_16

    .line 50
    const-string v5, "SRVCC_4g3g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 51
    :cond_16
    iget v4, v3, LMy2;->o:I

    if-eqz v4, :cond_17

    .line 52
    const-string v5, "dataInterRATHO_2g3g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 53
    :cond_17
    iget v4, v3, LMy2;->p:I

    if-eqz v4, :cond_18

    .line 54
    const-string v5, "dataInterRATHO_2g4g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 55
    :cond_18
    iget v4, v3, LMy2;->q:I

    if-eqz v4, :cond_19

    .line 56
    const-string v5, "dataInterRATHO_3g2g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 57
    :cond_19
    iget v4, v3, LMy2;->r:I

    if-eqz v4, :cond_1a

    .line 58
    const-string v5, "dataInterRATHO_3g4g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 59
    :cond_1a
    iget v4, v3, LMy2;->s:I

    if-eqz v4, :cond_1b

    .line 60
    const-string v5, "dataInterRATHO_4g2g"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 61
    :cond_1b
    iget v3, v3, LMy2;->t:I

    if-eqz v3, :cond_6

    .line 62
    const-string v4, "dataInterRATHO_4g3g"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_4

    .line 63
    :goto_6
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_1c
    const-wide/16 v0, -0x1

    .line 64
    iput-wide v0, p0, LRw2;->c:J

    :goto_7
    return-void

    .line 65
    :pswitch_2
    const-string v0, "subId_"

    invoke-virtual {p0}, LRw2;->a()Z

    move-result v1

    if-nez v1, :cond_1d

    .line 66
    const-string p1, "CoverageModule::getJsonResult: INVALID result"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_b

    .line 67
    :cond_1d
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 68
    :try_start_2
    iget-object v1, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1e
    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_25

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 69
    iget-object v3, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lgx2;

    if-nez v3, :cond_1f

    goto :goto_8

    .line 70
    :cond_1f
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_20

    .line 71
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_9

    :catch_2
    move-exception p1

    goto :goto_a

    .line 72
    :cond_20
    :goto_9
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/json/JSONObject;

    .line 73
    iget v4, v3, Lgx2;->a:I

    if-eqz v4, :cond_21

    .line 74
    const-string v5, "out_of_serv_state_num"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 75
    :cond_21
    iget v4, v3, Lgx2;->b:I

    if-eqz v4, :cond_22

    .line 76
    const-string v5, "out_of_serv_state_tim"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 77
    :cond_22
    iget v4, v3, Lgx2;->c:I

    if-eqz v4, :cond_23

    .line 78
    const-string v5, "in_serv_state_tim"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 79
    :cond_23
    iget v4, v3, Lgx2;->d:I

    if-eqz v4, :cond_24

    .line 80
    const-string v5, "emerg_only_state_tim"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 81
    :cond_24
    iget v3, v3, Lgx2;->e:I

    if-eqz v3, :cond_1e

    .line 82
    const-string v4, "power_off_state_tim"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto/16 :goto_8

    .line 83
    :goto_a
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_25
    const-wide/16 v0, -0x1

    .line 84
    iput-wide v0, p0, LRw2;->c:J

    :goto_b
    return-void

    .line 85
    :pswitch_3
    const-string v0, "subId_"

    const-string v1, "CallBlock::getJsonResult()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    .line 86
    invoke-virtual {p0}, LRw2;->a()Z

    move-result v1

    if-nez v1, :cond_26

    .line 87
    const-string p1, "CallBlock::getJsonResult: INVALID result"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto/16 :goto_f

    .line 88
    :cond_26
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 89
    :try_start_3
    iget-object v1, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_27
    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 90
    iget-object v3, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lyw2;

    if-nez v3, :cond_28

    goto :goto_c

    .line 91
    :cond_28
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_29

    .line 92
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_d

    :catch_3
    move-exception p1

    goto :goto_e

    .line 93
    :cond_29
    :goto_d
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/json/JSONObject;

    .line 94
    iget v4, v3, Lyw2;->a:I

    if-eqz v4, :cond_2a

    .line 95
    const-string v5, "CallBlockGSM"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 96
    :cond_2a
    iget v4, v3, Lyw2;->b:I

    if-eqz v4, :cond_2b

    .line 97
    const-string v5, "CallBlock3G"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 98
    :cond_2b
    iget v4, v3, Lyw2;->c:I

    if-eqz v4, :cond_2c

    .line 99
    const-string v5, "CallBlockLTE"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 100
    :cond_2c
    iget v3, v3, Lyw2;->d:I

    if-eqz v3, :cond_27

    .line 101
    const-string v4, "CallBlockNR"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_c

    .line 102
    :goto_e
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_2d
    const-wide/16 v0, -0x1

    .line 103
    iput-wide v0, p0, LRw2;->c:J

    :goto_f
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final a()Z
    .locals 3

    iget v0, p0, LRw2;->a:I

    packed-switch v0, :pswitch_data_0

    .line 104
    iget-object v0, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 105
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcz2;

    if-eqz v2, :cond_0

    .line 106
    invoke-interface {v2}, Lcz2;->a()Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0

    .line 107
    :pswitch_0
    iget-object v0, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 108
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcz2;

    if-eqz v2, :cond_2

    .line 109
    invoke-interface {v2}, Lcz2;->a()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 110
    iget-object v0, p0, LRw2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/location/Location;

    if-eqz v0, :cond_3

    const/4 v0, 0x1

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    return v0

    .line 111
    :pswitch_1
    iget-object v0, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 112
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcz2;

    if-eqz v2, :cond_4

    .line 113
    invoke-interface {v2}, Lcz2;->a()Z

    move-result v2

    if-eqz v2, :cond_4

    .line 114
    iget-object v0, p0, LRw2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/location/Location;

    if-eqz v0, :cond_5

    const/4 v0, 0x1

    goto :goto_2

    :cond_5
    const/4 v0, 0x0

    :goto_2
    return v0

    .line 115
    :pswitch_2
    iget-object v0, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 116
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcz2;

    if-eqz v2, :cond_6

    .line 117
    invoke-interface {v2}, Lcz2;->a()Z

    move-result v2

    if-eqz v2, :cond_6

    .line 118
    iget-object v0, p0, LRw2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/location/Location;

    if-eqz v0, :cond_7

    const/4 v0, 0x1

    goto :goto_3

    :cond_7
    const/4 v0, 0x0

    :goto_3
    return v0

    .line 119
    :pswitch_3
    iget-object v0, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    .line 120
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcz2;

    if-eqz v2, :cond_8

    .line 121
    invoke-interface {v2}, Lcz2;->a()Z

    move-result v2

    if-eqz v2, :cond_8

    .line 122
    iget-object v0, p0, LRw2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/location/Location;

    if-eqz v0, :cond_9

    const/4 v0, 0x1

    goto :goto_4

    :cond_9
    const/4 v0, 0x0

    :goto_4
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget v0, p0, LRw2;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    const-string v0, "SignalStrength"

    return-object v0

    .line 2
    :pswitch_0
    const-string v0, "PoorDominance"

    return-object v0

    .line 3
    :pswitch_1
    const-string v0, "MobilityAndHOs"

    return-object v0

    .line 4
    :pswitch_2
    const-string v0, "Coverage"

    return-object v0

    .line 5
    :pswitch_3
    const-string v0, "CallBlock"

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c()V
    .locals 1

    iget v0, p0, LRw2;->a:I

    packed-switch v0, :pswitch_data_0

    .line 77
    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_0

    .line 78
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_0
    return-void

    .line 79
    :pswitch_0
    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_1

    .line 80
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_1
    return-void

    .line 81
    :pswitch_1
    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_2

    .line 82
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_2
    return-void

    .line 83
    :pswitch_2
    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_3

    .line 84
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_3
    return-void

    .line 85
    :pswitch_3
    iget-object v0, p0, LRw2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_4

    .line 86
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_4
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d()V
    .locals 2

    iget v0, p0, LRw2;->a:I

    packed-switch v0, :pswitch_data_0

    const-wide/16 v0, -0x1

    .line 28
    iput-wide v0, p0, LRw2;->c:J

    .line 29
    iget-object v0, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    return-void

    :pswitch_0
    const-wide/16 v0, -0x1

    .line 30
    iput-wide v0, p0, LRw2;->c:J

    .line 31
    iget-object v0, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    return-void

    :pswitch_1
    const-wide/16 v0, -0x1

    .line 32
    iput-wide v0, p0, LRw2;->c:J

    .line 33
    iget-object v0, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    return-void

    :pswitch_2
    const-wide/16 v0, -0x1

    .line 34
    iput-wide v0, p0, LRw2;->c:J

    .line 35
    iget-object v0, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    return-void

    .line 36
    :pswitch_3
    iget-object v0, p0, LRw2;->e:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    const-wide/16 v0, -0x1

    .line 37
    iput-wide v0, p0, LRw2;->c:J

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic e([Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    .locals 11

    const-string v0, "WIFI"

    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    :try_start_0
    iget-wide v3, p0, LRw2;->c:J

    const-wide/16 v5, -0x1

    cmp-long v3, v3, v5

    if-nez v3, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, p0, LRw2;->c:J

    goto :goto_0

    :catch_0
    move-exception p1

    goto/16 :goto_20

    :cond_0
    :goto_0
    array-length v3, p1

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v3, :cond_3a

    aget-object v5, p1, v4

    iget-object v6, p0, LRw2;->e:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    iget-object v6, p0, LRw2;->e:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_2

    :cond_1
    iget-object v6, p0, LRw2;->e:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-instance v8, LfA2;

    invoke-direct {v8}, LfA2;-><init>()V

    invoke-virtual {v6, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    iget-object v6, p0, LRw2;->e:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LfA2;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrengthStr:Ljava/lang/String;

    if-eqz v7, :cond_3

    iget-object v7, v6, LfA2;->a:Ljava/util/HashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    iget-object v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lSignalStrengthStr:Ljava/lang/String;

    invoke-virtual {v7, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :catch_1
    move-exception v7

    goto :goto_3

    :cond_3
    :goto_2
    iget-object v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceStateStr:Ljava/lang/String;

    if-eqz v7, :cond_4

    iget-object v7, v6, LfA2;->b:Ljava/util/HashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    iget-object v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceStateStr:Ljava/lang/String;

    invoke-virtual {v7, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_RSSI:I

    iput v7, v6, LfA2;->C:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_BER:I

    iput v7, v6, LfA2;->D:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_LEVEL:I

    iput v7, v6, LfA2;->E:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lGSM_TIMING_ADVANCE:I

    iput v7, v6, LfA2;->F:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_dBm:I

    iput v7, v6, LfA2;->G:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_ECIO:I

    iput v7, v6, LfA2;->H:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCDMA_LEVEL:I

    iput v7, v6, LfA2;->I:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lEVDO_SNR:I

    iput v7, v6, LfA2;->J:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_RSRP:I

    iput v7, v6, LfA2;->Z:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lTDSCDMA_LEVEL:I

    iput v7, v6, LfA2;->a0:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lWCDMA_RSCP:I

    iput v7, v6, LfA2;->K:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRP:I

    iput v7, v6, LfA2;->L:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSRQ:I

    iput v7, v6, LfA2;->M:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSNR:I

    iput v7, v6, LfA2;->N:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_CQI:I

    iput v7, v6, LfA2;->O:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_RSSI:I

    iput v7, v6, LfA2;->P:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_LEVEL:I

    iput v7, v6, LfA2;->Q:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lLTE_TIMING_ADVANCE:I

    iput v7, v6, LfA2;->R:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_SINR:I

    iput v7, v6, LfA2;->S:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRQ:I

    iput v7, v6, LfA2;->T:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_SS_RSRP:I

    iput v7, v6, LfA2;->U:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_SINR:I

    iput v7, v6, LfA2;->V:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRQ:I

    iput v7, v6, LfA2;->W:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_CSI_RSRP:I

    iput v7, v6, LfA2;->X:I

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lNR_LEVEL:I

    iput v7, v6, LfA2;->Y:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_4

    :goto_3
    :try_start_2
    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_4
    iget v5, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    invoke-static {v5}, LSw2;->O(I)Ljava/lang/String;

    move-result-object v5

    iget-object v7, v6, LfA2;->c:Ljava/util/HashMap;

    invoke-virtual {v7, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    iget-object v7, v6, LfA2;->c:Ljava/util/HashMap;

    invoke-virtual {v7, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    add-int/2addr v8, v1

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v7, v5, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_5
    iget-object v7, v6, LfA2;->c:Ljava/util/HashMap;

    invoke-virtual {v7, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_5
    iget-object v5, p0, LRw2;->b:Ljava/lang/Object;

    check-cast v5, Landroid/content/Context;

    invoke-static {v5}, LSw2;->I(Landroid/content/Context;)Z

    move-result v5

    if-eqz v5, :cond_7

    iget-object v5, v6, LfA2;->c:Ljava/util/HashMap;

    invoke-virtual {v5, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    iget-object v5, v6, LfA2;->c:Ljava/util/HashMap;

    invoke-virtual {v5, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    add-int/2addr v7, v1

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v5, v0, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6

    :cond_6
    iget-object v5, v6, LfA2;->c:Ljava/util/HashMap;

    invoke-virtual {v5, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    :goto_6
    iget v5, v6, LfA2;->C:I

    const v7, 0x7fffffff

    if-eq v5, v7, :cond_9

    iget-object v5, v6, LfA2;->d:Ljava/util/HashMap;

    iget v8, v6, LfA2;->C:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    iget-object v5, v6, LfA2;->d:Ljava/util/HashMap;

    iget v8, v6, LfA2;->C:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->d:Ljava/util/HashMap;

    iget v10, v6, LfA2;->C:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_7

    :cond_8
    iget-object v5, v6, LfA2;->d:Ljava/util/HashMap;

    iget v8, v6, LfA2;->C:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    :goto_7
    iget v5, v6, LfA2;->D:I

    if-eq v5, v7, :cond_b

    iget-object v5, v6, LfA2;->e:Ljava/util/HashMap;

    iget v8, v6, LfA2;->D:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_a

    iget-object v5, v6, LfA2;->e:Ljava/util/HashMap;

    iget v8, v6, LfA2;->D:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->e:Ljava/util/HashMap;

    iget v10, v6, LfA2;->D:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_8

    :cond_a
    iget-object v5, v6, LfA2;->e:Ljava/util/HashMap;

    iget v8, v6, LfA2;->D:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    :goto_8
    iget v5, v6, LfA2;->G:I

    if-eq v5, v7, :cond_d

    iget-object v5, v6, LfA2;->f:Ljava/util/HashMap;

    iget v8, v6, LfA2;->G:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_c

    iget-object v5, v6, LfA2;->f:Ljava/util/HashMap;

    iget v8, v6, LfA2;->G:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->f:Ljava/util/HashMap;

    iget v10, v6, LfA2;->G:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    :cond_c
    iget-object v5, v6, LfA2;->f:Ljava/util/HashMap;

    iget v8, v6, LfA2;->G:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_d
    :goto_9
    iget v5, v6, LfA2;->H:I

    if-eq v5, v7, :cond_f

    iget-object v5, v6, LfA2;->g:Ljava/util/HashMap;

    iget v8, v6, LfA2;->H:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_e

    iget-object v5, v6, LfA2;->g:Ljava/util/HashMap;

    iget v8, v6, LfA2;->H:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->g:Ljava/util/HashMap;

    iget v10, v6, LfA2;->H:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    :cond_e
    iget-object v5, v6, LfA2;->g:Ljava/util/HashMap;

    iget v8, v6, LfA2;->H:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    :goto_a
    iget v5, v6, LfA2;->L:I

    if-eq v5, v7, :cond_11

    iget-object v5, v6, LfA2;->h:Ljava/util/HashMap;

    iget v8, v6, LfA2;->L:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_10

    iget-object v5, v6, LfA2;->h:Ljava/util/HashMap;

    iget v8, v6, LfA2;->L:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->h:Ljava/util/HashMap;

    iget v10, v6, LfA2;->L:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_b

    :cond_10
    iget-object v5, v6, LfA2;->h:Ljava/util/HashMap;

    iget v8, v6, LfA2;->L:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_11
    :goto_b
    iget v5, v6, LfA2;->M:I

    if-eq v5, v7, :cond_13

    iget-object v5, v6, LfA2;->i:Ljava/util/HashMap;

    iget v8, v6, LfA2;->M:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_12

    iget-object v5, v6, LfA2;->i:Ljava/util/HashMap;

    iget v8, v6, LfA2;->M:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->i:Ljava/util/HashMap;

    iget v10, v6, LfA2;->M:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_c

    :cond_12
    iget-object v5, v6, LfA2;->i:Ljava/util/HashMap;

    iget v8, v6, LfA2;->M:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_13
    :goto_c
    iget v5, v6, LfA2;->N:I

    if-eq v5, v7, :cond_15

    iget-object v5, v6, LfA2;->j:Ljava/util/HashMap;

    iget v8, v6, LfA2;->N:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_14

    iget-object v5, v6, LfA2;->j:Ljava/util/HashMap;

    iget v8, v6, LfA2;->N:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->j:Ljava/util/HashMap;

    iget v10, v6, LfA2;->N:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_d

    :cond_14
    iget-object v5, v6, LfA2;->j:Ljava/util/HashMap;

    iget v8, v6, LfA2;->N:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_15
    :goto_d
    iget v5, v6, LfA2;->O:I

    if-eq v5, v7, :cond_17

    iget-object v5, v6, LfA2;->k:Ljava/util/HashMap;

    iget v8, v6, LfA2;->O:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_16

    iget-object v5, v6, LfA2;->k:Ljava/util/HashMap;

    iget v8, v6, LfA2;->O:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->k:Ljava/util/HashMap;

    iget v10, v6, LfA2;->O:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_e

    :cond_16
    iget-object v5, v6, LfA2;->k:Ljava/util/HashMap;

    iget v8, v6, LfA2;->O:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_17
    :goto_e
    iget v5, v6, LfA2;->S:I

    if-eq v5, v7, :cond_19

    iget-object v5, v6, LfA2;->l:Ljava/util/HashMap;

    iget v8, v6, LfA2;->S:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_18

    iget-object v5, v6, LfA2;->l:Ljava/util/HashMap;

    iget v8, v6, LfA2;->S:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->l:Ljava/util/HashMap;

    iget v10, v6, LfA2;->S:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_f

    :cond_18
    iget-object v5, v6, LfA2;->l:Ljava/util/HashMap;

    iget v8, v6, LfA2;->S:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_19
    :goto_f
    iget v5, v6, LfA2;->T:I

    if-eq v5, v7, :cond_1b

    iget-object v5, v6, LfA2;->m:Ljava/util/HashMap;

    iget v8, v6, LfA2;->T:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a

    iget-object v5, v6, LfA2;->m:Ljava/util/HashMap;

    iget v8, v6, LfA2;->T:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->m:Ljava/util/HashMap;

    iget v10, v6, LfA2;->T:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_10

    :cond_1a
    iget-object v5, v6, LfA2;->m:Ljava/util/HashMap;

    iget v8, v6, LfA2;->T:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1b
    :goto_10
    iget v5, v6, LfA2;->U:I

    if-eq v5, v7, :cond_1d

    iget-object v5, v6, LfA2;->n:Ljava/util/HashMap;

    iget v8, v6, LfA2;->U:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1c

    iget-object v5, v6, LfA2;->n:Ljava/util/HashMap;

    iget v8, v6, LfA2;->U:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->n:Ljava/util/HashMap;

    iget v10, v6, LfA2;->U:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_11

    :cond_1c
    iget-object v5, v6, LfA2;->n:Ljava/util/HashMap;

    iget v8, v6, LfA2;->U:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1d
    :goto_11
    iget v5, v6, LfA2;->V:I

    if-eq v5, v7, :cond_1f

    iget-object v5, v6, LfA2;->o:Ljava/util/HashMap;

    iget v8, v6, LfA2;->V:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1e

    iget-object v5, v6, LfA2;->o:Ljava/util/HashMap;

    iget v8, v6, LfA2;->V:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->o:Ljava/util/HashMap;

    iget v10, v6, LfA2;->V:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_12

    :cond_1e
    iget-object v5, v6, LfA2;->o:Ljava/util/HashMap;

    iget v8, v6, LfA2;->V:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1f
    :goto_12
    iget v5, v6, LfA2;->W:I

    if-eq v5, v7, :cond_21

    iget-object v5, v6, LfA2;->p:Ljava/util/HashMap;

    iget v8, v6, LfA2;->W:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_20

    iget-object v5, v6, LfA2;->p:Ljava/util/HashMap;

    iget v8, v6, LfA2;->W:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->p:Ljava/util/HashMap;

    iget v10, v6, LfA2;->W:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_13

    :cond_20
    iget-object v5, v6, LfA2;->p:Ljava/util/HashMap;

    iget v8, v6, LfA2;->W:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_21
    :goto_13
    iget v5, v6, LfA2;->X:I

    if-eq v5, v7, :cond_23

    iget-object v5, v6, LfA2;->q:Ljava/util/HashMap;

    iget v8, v6, LfA2;->X:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_22

    iget-object v5, v6, LfA2;->q:Ljava/util/HashMap;

    iget v8, v6, LfA2;->X:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->q:Ljava/util/HashMap;

    iget v10, v6, LfA2;->X:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_14

    :cond_22
    iget-object v5, v6, LfA2;->q:Ljava/util/HashMap;

    iget v8, v6, LfA2;->X:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_23
    :goto_14
    iget v5, v6, LfA2;->E:I

    if-eq v5, v7, :cond_25

    iget-object v5, v6, LfA2;->t:Ljava/util/HashMap;

    iget v8, v6, LfA2;->E:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_24

    iget-object v5, v6, LfA2;->t:Ljava/util/HashMap;

    iget v8, v6, LfA2;->E:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->t:Ljava/util/HashMap;

    iget v10, v6, LfA2;->E:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_15

    :cond_24
    iget-object v5, v6, LfA2;->t:Ljava/util/HashMap;

    iget v8, v6, LfA2;->E:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_25
    :goto_15
    iget v5, v6, LfA2;->F:I

    if-eq v5, v7, :cond_27

    iget-object v5, v6, LfA2;->u:Ljava/util/HashMap;

    iget v8, v6, LfA2;->F:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_26

    iget-object v5, v6, LfA2;->u:Ljava/util/HashMap;

    iget v8, v6, LfA2;->F:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->u:Ljava/util/HashMap;

    iget v10, v6, LfA2;->F:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_26
    iget-object v5, v6, LfA2;->u:Ljava/util/HashMap;

    iget v8, v6, LfA2;->F:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_27
    :goto_16
    iget v5, v6, LfA2;->I:I

    if-eq v5, v7, :cond_29

    iget-object v5, v6, LfA2;->w:Ljava/util/HashMap;

    iget v8, v6, LfA2;->I:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_28

    iget-object v5, v6, LfA2;->w:Ljava/util/HashMap;

    iget v8, v6, LfA2;->I:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->w:Ljava/util/HashMap;

    iget v10, v6, LfA2;->I:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_17

    :cond_28
    iget-object v5, v6, LfA2;->w:Ljava/util/HashMap;

    iget v8, v6, LfA2;->I:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_29
    :goto_17
    iget v5, v6, LfA2;->J:I

    if-eq v5, v7, :cond_2b

    iget-object v5, v6, LfA2;->v:Ljava/util/HashMap;

    iget v8, v6, LfA2;->J:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2a

    iget-object v5, v6, LfA2;->v:Ljava/util/HashMap;

    iget v8, v6, LfA2;->J:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->v:Ljava/util/HashMap;

    iget v10, v6, LfA2;->J:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_18

    :cond_2a
    iget-object v5, v6, LfA2;->v:Ljava/util/HashMap;

    iget v8, v6, LfA2;->J:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2b
    :goto_18
    iget v5, v6, LfA2;->Z:I

    if-eq v5, v7, :cond_2d

    iget-object v5, v6, LfA2;->r:Ljava/util/HashMap;

    iget v8, v6, LfA2;->Z:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2c

    iget-object v5, v6, LfA2;->r:Ljava/util/HashMap;

    iget v8, v6, LfA2;->Z:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->r:Ljava/util/HashMap;

    iget v10, v6, LfA2;->Z:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_19

    :cond_2c
    iget-object v5, v6, LfA2;->r:Ljava/util/HashMap;

    iget v8, v6, LfA2;->Z:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2d
    :goto_19
    iget v5, v6, LfA2;->a0:I

    if-eq v5, v7, :cond_2f

    iget-object v5, v6, LfA2;->s:Ljava/util/HashMap;

    iget v8, v6, LfA2;->a0:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2e

    iget-object v5, v6, LfA2;->s:Ljava/util/HashMap;

    iget v8, v6, LfA2;->a0:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->s:Ljava/util/HashMap;

    iget v10, v6, LfA2;->a0:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1a

    :cond_2e
    iget-object v5, v6, LfA2;->s:Ljava/util/HashMap;

    iget v8, v6, LfA2;->a0:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2f
    :goto_1a
    iget v5, v6, LfA2;->K:I

    if-eq v5, v7, :cond_31

    iget-object v5, v6, LfA2;->A:Ljava/util/HashMap;

    iget v8, v6, LfA2;->K:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_30

    iget-object v5, v6, LfA2;->A:Ljava/util/HashMap;

    iget v8, v6, LfA2;->K:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->A:Ljava/util/HashMap;

    iget v10, v6, LfA2;->K:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1b

    :cond_30
    iget-object v5, v6, LfA2;->A:Ljava/util/HashMap;

    iget v8, v6, LfA2;->K:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_31
    :goto_1b
    iget v5, v6, LfA2;->P:I

    if-eq v5, v7, :cond_33

    iget-object v5, v6, LfA2;->x:Ljava/util/HashMap;

    iget v8, v6, LfA2;->P:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_32

    iget-object v5, v6, LfA2;->x:Ljava/util/HashMap;

    iget v8, v6, LfA2;->P:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->x:Ljava/util/HashMap;

    iget v10, v6, LfA2;->P:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1c

    :cond_32
    iget-object v5, v6, LfA2;->x:Ljava/util/HashMap;

    iget v8, v6, LfA2;->P:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_33
    :goto_1c
    iget v5, v6, LfA2;->Q:I

    if-eq v5, v7, :cond_35

    iget-object v5, v6, LfA2;->y:Ljava/util/HashMap;

    iget v8, v6, LfA2;->Q:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_34

    iget-object v5, v6, LfA2;->y:Ljava/util/HashMap;

    iget v8, v6, LfA2;->Q:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->y:Ljava/util/HashMap;

    iget v10, v6, LfA2;->Q:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1d

    :cond_34
    iget-object v5, v6, LfA2;->y:Ljava/util/HashMap;

    iget v8, v6, LfA2;->Q:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_35
    :goto_1d
    iget v5, v6, LfA2;->R:I

    if-eq v5, v7, :cond_37

    iget-object v5, v6, LfA2;->z:Ljava/util/HashMap;

    iget v8, v6, LfA2;->R:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_36

    iget-object v5, v6, LfA2;->z:Ljava/util/HashMap;

    iget v8, v6, LfA2;->R:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LfA2;->z:Ljava/util/HashMap;

    iget v10, v6, LfA2;->R:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    add-int/2addr v9, v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v5, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1e

    :cond_36
    iget-object v5, v6, LfA2;->z:Ljava/util/HashMap;

    iget v8, v6, LfA2;->R:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_37
    :goto_1e
    iget v5, v6, LfA2;->Y:I

    if-eq v5, v7, :cond_39

    iget-object v5, v6, LfA2;->B:Ljava/util/HashMap;

    iget v7, v6, LfA2;->Y:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_38

    iget-object v5, v6, LfA2;->B:Ljava/util/HashMap;

    iget v7, v6, LfA2;->Y:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    iget-object v8, v6, LfA2;->B:Ljava/util/HashMap;

    iget v6, v6, LfA2;->Y:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v8, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    add-int/2addr v6, v1

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1f

    :cond_38
    iget-object v5, v6, LfA2;->B:Ljava/util/HashMap;

    iget v6, v6, LfA2;->Y:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :cond_39
    :goto_1f
    add-int/lit8 v4, v4, 0x1

    goto/16 :goto_1

    :goto_20
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_3a
    return-void
.end method
