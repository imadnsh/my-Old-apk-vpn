.class public final LPt0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJm0;
.implements Lep0;
.implements Lhp0;
.implements Ldp0;
.implements LDm0;
.implements Lmp0;
.implements LZo0;
.implements LVl0;


# instance fields
.field public final A:Ljava/util/LinkedHashSet;

.field public final B:Ljava/util/LinkedHashSet;

.field public final C:Ljava/util/ArrayList;

.field public final D:Lj41;

.field public final E:Ljava/util/ArrayList;

.field public final F:Lj41;

.field public volatile G:Ljava/lang/Long;

.field public H:Z

.field public final I:Ljava/util/Set;

.field public final J:LPt0$a;

.field public final a:LWl0;

.field public final b:Lbp0;

.field public final c:LMm0;

.field public final d:LpD;

.field public final e:Lop0;

.field public final f:LLq0;

.field public final g:Lip0;

.field public final h:Lao0;

.field public final i:Lsu0;

.field public final j:LKm0;

.field public final k:LLm0;

.field public final l:LBm0;

.field public final m:Llp0;

.field public final n:LRe2;

.field public final o:LCm0;

.field public final p:LEm0;

.field public final q:LYm0;

.field public final r:Lkp0;

.field public final s:Lcm0;

.field public final t:LQD0;

.field public final u:LQq0;

.field public final v:LF20;

.field public final w:LF20;

.field public x:Ljava/util/List;

.field public final y:Ljava/util/LinkedHashSet;

.field public final z:Ljava/util/LinkedHashSet;


# direct methods
.method public constructor <init>(LWl0;Lbp0;LMm0;LpD;Lop0;LLq0;Lip0;Lao0;Lsu0;LKm0;LLm0;LBm0;Llp0;LRe2;LCm0;LEm0;LYm0;Lkp0;Lcm0;LQD0;LQq0;)V
    .locals 16

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    const-string v0, "_applicationService"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_sessionService"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_influenceManager"

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {v4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_userManager"

    invoke-static {v5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityModelStore"

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_subscriptionManager"

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_outcomeEventsController"

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_state"

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_prefs"

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_repository"

    invoke-static {v11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_backend"

    invoke-static {v12, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_triggerController"

    invoke-static {v13, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_triggerModelStore"

    invoke-static {v14, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_displayer"

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_lifecycle"

    move-object/from16 v15, p16

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_languageContext"

    move-object/from16 v15, p17

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    move-object/from16 v15, p18

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_consistencyManager"

    move-object/from16 v15, p19

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_jwtTokenStore"

    move-object/from16 v15, p20

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_identityVerificationService"

    move-object/from16 v15, p21

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    iput-object v1, v0, LPt0;->a:LWl0;

    iput-object v2, v0, LPt0;->b:Lbp0;

    iput-object v3, v0, LPt0;->c:LMm0;

    iput-object v4, v0, LPt0;->d:LpD;

    iput-object v5, v0, LPt0;->e:Lop0;

    iput-object v6, v0, LPt0;->f:LLq0;

    iput-object v7, v0, LPt0;->g:Lip0;

    iput-object v8, v0, LPt0;->h:Lao0;

    iput-object v9, v0, LPt0;->i:Lsu0;

    iput-object v10, v0, LPt0;->j:LKm0;

    iput-object v11, v0, LPt0;->k:LLm0;

    iput-object v12, v0, LPt0;->l:LBm0;

    iput-object v13, v0, LPt0;->m:Llp0;

    iput-object v14, v0, LPt0;->n:LRe2;

    move-object/from16 v1, p15

    iput-object v1, v0, LPt0;->o:LCm0;

    move-object/from16 v1, p16

    iput-object v1, v0, LPt0;->p:LEm0;

    move-object/from16 v1, p17

    iput-object v1, v0, LPt0;->q:LYm0;

    move-object/from16 v1, p18

    iput-object v1, v0, LPt0;->r:Lkp0;

    move-object/from16 v1, p19

    iput-object v1, v0, LPt0;->s:Lcm0;

    move-object/from16 v1, p20

    iput-object v1, v0, LPt0;->t:LQD0;

    iput-object v15, v0, LPt0;->u:LQq0;

    new-instance v1, LF20;

    invoke-direct {v1}, LF20;-><init>()V

    iput-object v1, v0, LPt0;->v:LF20;

    new-instance v1, LF20;

    invoke-direct {v1}, LF20;-><init>()V

    iput-object v1, v0, LPt0;->w:LF20;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, LPt0;->x:Ljava/util/List;

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v1, v0, LPt0;->y:Ljava/util/LinkedHashSet;

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v1, v0, LPt0;->z:Ljava/util/LinkedHashSet;

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v1, v0, LPt0;->A:Ljava/util/LinkedHashSet;

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v1, v0, LPt0;->B:Ljava/util/LinkedHashSet;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, LPt0;->C:Ljava/util/ArrayList;

    new-instance v1, Lj41;

    invoke-direct {v1}, Lj41;-><init>()V

    iput-object v1, v0, LPt0;->D:Lj41;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, LPt0;->E:Ljava/util/ArrayList;

    new-instance v1, Lj41;

    invoke-direct {v1}, Lj41;-><init>()V

    iput-object v1, v0, LPt0;->F:Lj41;

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-static {v1}, Ljava/util/Collections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v1

    const-string v2, "synchronizedSet(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, LPt0;->I:Ljava/util/Set;

    new-instance v1, LPt0$a;

    invoke-direct {v1, v0}, LPt0$a;-><init>(LPt0;)V

    iput-object v1, v0, LPt0;->J:LPt0$a;

    return-void
.end method

.method public static final A(LPt0;LYs0;Lbt0;LAF;)Ljava/lang/Object;
    .locals 11

    iget-object v0, p0, LPt0;->B:Ljava/util/LinkedHashSet;

    instance-of v1, p3, LMt0;

    if-eqz v1, :cond_0

    move-object v1, p3

    check-cast v1, LMt0;

    iget v2, v1, LMt0;->k:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LMt0;->k:I

    :goto_0
    move-object v9, v1

    goto :goto_1

    :cond_0
    new-instance v1, LMt0;

    invoke-direct {v1, p0, p3}, LMt0;-><init>(LPt0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object p3, v9, LMt0;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v9, LMt0;->k:I

    const/4 v3, 0x1

    sget-object v10, LTi2;->a:LTi2;

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v9, LMt0;->h:Ljava/lang/String;

    iget-object p1, v9, LMt0;->g:LYs0;

    iget-object p2, v9, LMt0;->f:LPt0;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v7, p0

    move-object p0, p2

    goto/16 :goto_3

    :catch_0
    move-object v7, p0

    move-object p0, p2

    goto/16 :goto_4

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p3, LWs0;->a:LWs0;

    iget-object v2, p0, LPt0;->q:LYm0;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v2}, LWs0;->a(LYs0;LYm0;)Ljava/lang/String;

    move-result-object v5

    iget-object p3, p1, LYs0;->d:Ljava/util/Set;

    if-nez v5, :cond_3

    goto/16 :goto_5

    :cond_3
    iget-object v7, p2, Lbt0;->a:Ljava/lang/String;

    iget-object v2, p1, LYs0;->e:Lpt0;

    iget-boolean v2, v2, Lpt0;->f:Z

    if-eqz v2, :cond_4

    if-eqz v7, :cond_4

    invoke-interface {p3, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_2

    :cond_4
    invoke-static {v0, v7}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_5

    :cond_5
    :goto_2
    if-eqz v7, :cond_6

    invoke-interface {v0, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-interface {p3, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :cond_6
    :try_start_1
    iget-object p3, p0, LPt0;->l:LBm0;

    iget-object v0, p0, LPt0;->d:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, LPt0;->g:Lip0;

    check-cast v2, Lw22;

    iget-object v2, v2, Lw22;->e:Lq22;

    invoke-virtual {v2}, Lq22;->a()LGo0;

    move-result-object v2

    check-cast v2, Li22;

    invoke-virtual {v2}, Li22;->a()Ljava/lang/String;

    move-result-object v4

    iget-object v6, p1, LYs0;->a:Ljava/lang/String;

    iget-boolean v8, p2, Lbt0;->h:Z

    iput-object p0, v9, LMt0;->f:LPt0;

    iput-object p1, v9, LMt0;->g:LYs0;

    iput-object v7, v9, LMt0;->h:Ljava/lang/String;

    iput v3, v9, LMt0;->k:I

    move-object v2, p3

    check-cast v2, LOs0;

    move-object v3, v0

    invoke-virtual/range {v2 .. v9}, LOs0;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_7

    return-object v1

    :cond_7
    :goto_3
    iget-object p2, p0, LPt0;->j:LKm0;

    iget-object p3, p0, LPt0;->B:Ljava/util/LinkedHashSet;

    check-cast p2, Lku0;

    iget-object p2, p2, Lku0;->a:LCo0;

    const-string v0, "PREFS_OS_CLICKED_CLICK_IDS_IAMS"

    check-cast p2, Llr1;

    invoke-virtual {p2, v0, p3}, Llr1;->g(Ljava/lang/String;Ljava/util/Set;)V
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_1

    return-object v10

    :catch_1
    :goto_4
    iget-object p0, p0, LPt0;->B:Ljava/util/LinkedHashSet;

    invoke-static {p0}, LCg2;->k(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object p0

    invoke-interface {p0, v7}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    if-eqz v7, :cond_8

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p0, p1, LYs0;->d:Ljava/util/Set;

    invoke-interface {p0, v7}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    :cond_8
    :goto_5
    return-object v10
.end method

.method public static final B(LPt0;LYs0;Lht0;LAF;)Ljava/lang/Object;
    .locals 10

    iget-object v0, p0, LPt0;->A:Ljava/util/LinkedHashSet;

    instance-of v1, p3, LNt0;

    if-eqz v1, :cond_0

    move-object v1, p3

    check-cast v1, LNt0;

    iget v2, v1, LNt0;->j:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LNt0;->j:I

    :goto_0
    move-object v8, v1

    goto :goto_1

    :cond_0
    new-instance v1, LNt0;

    invoke-direct {v1, p0, p3}, LNt0;-><init>(LPt0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object p3, v8, LNt0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v8, LNt0;->j:I

    const/4 v3, 0x1

    sget-object v9, LTi2;->a:LTi2;

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v8, LNt0;->g:Ljava/lang/String;

    iget-object p1, v8, LNt0;->f:LPt0;

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    move-object p2, p0

    move-object p0, p1

    goto/16 :goto_2

    :catch_0
    move-object p2, p0

    move-object p0, p1

    goto/16 :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p3, LWs0;->a:LWs0;

    iget-object v2, p0, LPt0;->q:LYm0;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v2}, LWs0;->a(LYs0;LYm0;)Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_3

    return-object v9

    :cond_3
    iget-object v7, p2, Lht0;->a:Ljava/lang/String;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p3, p1, LYs0;->a:Ljava/lang/String;

    invoke-static {p3, v7, p2}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_4

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "InAppMessagesManager: Already sent page impression for id: "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LPS0;->f(Ljava/lang/String;)V

    return-object v9

    :cond_4
    invoke-interface {v0, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :try_start_1
    iget-object p3, p0, LPt0;->l:LBm0;

    iget-object v0, p0, LPt0;->d:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, LPt0;->g:Lip0;

    check-cast v2, Lw22;

    iget-object v2, v2, Lw22;->e:Lq22;

    invoke-virtual {v2}, Lq22;->a()LGo0;

    move-result-object v2

    check-cast v2, Li22;

    invoke-virtual {v2}, Li22;->a()Ljava/lang/String;

    move-result-object v4

    iget-object v6, p1, LYs0;->a:Ljava/lang/String;

    iput-object p0, v8, LNt0;->f:LPt0;

    iput-object p2, v8, LNt0;->g:Ljava/lang/String;

    iput v3, v8, LNt0;->j:I

    move-object v2, p3

    check-cast v2, LOs0;

    move-object v3, v0

    invoke-virtual/range {v2 .. v8}, LOs0;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    :cond_5
    :goto_2
    iget-object p1, p0, LPt0;->j:LKm0;

    iget-object p3, p0, LPt0;->A:Ljava/util/LinkedHashSet;

    check-cast p1, Lku0;

    iget-object p1, p1, Lku0;->a:LCo0;

    const-string v0, "PREFS_OS_PAGE_IMPRESSIONED_IAMS"

    check-cast p1, Llr1;

    invoke-virtual {p1, v0, p3}, Llr1;->g(Ljava/lang/String;Ljava/util/Set;)V
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_1

    return-object v9

    :catch_1
    :goto_3
    iget-object p0, p0, LPt0;->A:Ljava/util/LinkedHashSet;

    invoke-interface {p0, p2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    return-object v9
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public static final v(LPt0;LYs0;Ljava/util/ArrayList;LP32;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessagesManager.beginProcessingPrompts: IAM showing prompts from IAM: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LPt0;->o:LCm0;

    check-cast v0, LPs0;

    invoke-virtual {v0}, LPs0;->a()V

    invoke-virtual {p0, p1, p2, p3}, LPt0;->L(LYs0;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final w(LPt0;LuK1;LAF;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "InAppMessagesManager: Processing triggers added early on cold start: "

    instance-of v3, v1, LHt0;

    if-eqz v3, :cond_0

    move-object v3, v1

    check-cast v3, LHt0;

    iget v4, v3, LHt0;->m:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, LHt0;->m:I

    :goto_0
    move-object v9, v3

    goto :goto_1

    :cond_0
    new-instance v3, LHt0;

    invoke-direct {v3, v0, v1}, LHt0;-><init>(LPt0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v1, v9, LHt0;->k:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v9, LHt0;->m:I

    const/4 v10, 0x4

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v11, 0x1

    const/4 v12, 0x0

    if-eqz v4, :cond_5

    if-eq v4, v11, :cond_4

    if-eq v4, v6, :cond_3

    if-eq v4, v5, :cond_2

    if-ne v4, v10, :cond_1

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_8

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v9, LHt0;->f:LPt0;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_3
    iget-object v0, v9, LHt0;->f:LPt0;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_4
    iget-object v0, v9, LHt0;->j:Lj41;

    iget-object v4, v9, LHt0;->i:Ljava/lang/String;

    iget-object v7, v9, LHt0;->h:Ljava/lang/String;

    iget-object v8, v9, LHt0;->g:LuK1;

    iget-object v13, v9, LHt0;->f:LPt0;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v1, v8

    move v8, v5

    move-object v5, v7

    move-object v7, v1

    move-object v1, v0

    move-object v0, v4

    move-object v4, v13

    goto/16 :goto_2

    :cond_5
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, v0, LPt0;->a:LWl0;

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v1}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v1

    if-nez v1, :cond_6

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_6
    iget-object v1, v0, LPt0;->d:LpD;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LoD;

    invoke-virtual {v1}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v7

    iget-object v1, v0, LPt0;->g:Lip0;

    check-cast v1, Lw22;

    iget-object v1, v1, Lw22;->e:Lq22;

    invoke-virtual {v1}, Lq22;->a()LGo0;

    move-result-object v1

    check-cast v1, Li22;

    invoke-virtual {v1}, Li22;->a()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_b

    :cond_7
    sget-object v1, Ljm0;->a:Ljm0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_13

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_b

    :cond_8
    iget-object v1, v0, LPt0;->F:Lj41;

    iput-object v0, v9, LHt0;->f:LPt0;

    move-object/from16 v8, p1

    iput-object v8, v9, LHt0;->g:LuK1;

    iput-object v7, v9, LHt0;->h:Ljava/lang/String;

    iput-object v4, v9, LHt0;->i:Ljava/lang/String;

    iput-object v1, v9, LHt0;->j:Lj41;

    iput v11, v9, LHt0;->m:I

    invoke-virtual {v1, v9}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v3, :cond_9

    goto/16 :goto_7

    :cond_9
    move-object/from16 v19, v4

    move-object v4, v0

    move-object/from16 v0, v19

    move-object/from16 v19, v8

    move v8, v5

    move-object v5, v7

    move-object/from16 v7, v19

    :goto_2
    :try_start_0
    iget-object v13, v4, LPt0;->r:Lkp0;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    iget-object v15, v4, LPt0;->G:Ljava/lang/Long;

    if-eqz v15, :cond_a

    iget-object v15, v4, LPt0;->G:Ljava/lang/Long;

    invoke-static {v15}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v15}, Ljava/lang/Long;->longValue()J

    move-result-wide v15

    sub-long v15, v13, v15

    iget-object v10, v4, LPt0;->d:LpD;

    invoke-virtual {v10}, LmV1;->a()LQ01;

    move-result-object v10

    check-cast v10, LoD;

    invoke-virtual {v10}, LoD;->getFetchIAMMinInterval()J

    move-result-wide v17

    cmp-long v10, v15, v17

    if-gez v10, :cond_a

    sget-object v0, LTi2;->a:LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1, v12}, Lj41;->g(Ljava/lang/Object;)V

    return-object v0

    :catchall_0
    move-exception v0

    goto/16 :goto_a

    :cond_a
    :try_start_1
    new-instance v10, Ljava/lang/Long;

    invoke-direct {v10, v13, v14}, Ljava/lang/Long;-><init>(J)V

    iput-object v10, v4, LPt0;->G:Ljava/lang/Long;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v1, v12}, Lj41;->g(Ljava/lang/Object;)V

    move v1, v8

    new-instance v8, LIt0;

    invoke-direct {v8, v4}, LIt0;-><init>(LPt0;)V

    iget-object v10, v4, LPt0;->u:LQq0;

    invoke-virtual {v10}, LQq0;->b()Z

    move-result v10

    if-eqz v10, :cond_c

    iput-object v4, v9, LHt0;->f:LPt0;

    iput-object v12, v9, LHt0;->g:LuK1;

    iput-object v12, v9, LHt0;->h:Ljava/lang/String;

    iput-object v12, v9, LHt0;->i:Ljava/lang/String;

    iput-object v12, v9, LHt0;->j:Lj41;

    iput v6, v9, LHt0;->m:I

    move-object v6, v0

    invoke-virtual/range {v4 .. v9}, LPt0;->E(Ljava/lang/String;Ljava/lang/String;LuK1;LIt0;LAF;)Ljava/lang/Object;

    move-result-object v1

    move-object v0, v4

    if-ne v1, v3, :cond_b

    goto/16 :goto_7

    :cond_b
    :goto_3
    check-cast v1, Ljava/util/List;

    goto :goto_5

    :cond_c
    move-object v6, v0

    move-object v0, v4

    iget-object v4, v0, LPt0;->l:LBm0;

    iput-object v0, v9, LHt0;->f:LPt0;

    iput-object v12, v9, LHt0;->g:LuK1;

    iput-object v12, v9, LHt0;->h:Ljava/lang/String;

    iput-object v12, v9, LHt0;->i:Ljava/lang/String;

    iput-object v12, v9, LHt0;->j:Lj41;

    iput v1, v9, LHt0;->m:I

    check-cast v4, LOs0;

    invoke-virtual/range {v4 .. v9}, LOs0;->f(Ljava/lang/String;Ljava/lang/String;LuK1;LIt0;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_d

    goto/16 :goto_7

    :cond_d
    :goto_4
    check-cast v1, Ljava/util/List;

    :goto_5
    if-eqz v1, :cond_12

    check-cast v1, Ljava/util/List;

    invoke-static {v1}, LCg2;->l(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, LPt0;->x:Ljava/util/List;

    iget-object v1, v0, LPt0;->I:Ljava/util/Set;

    monitor-enter v1

    :try_start_2
    iget-object v4, v0, LPt0;->I:Ljava/util/Set;

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_10

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v0, LPt0;->I:Ljava/util/Set;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LPS0;->f(Ljava/lang/String;)V

    iget-object v2, v0, LPt0;->x:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_e
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LYs0;

    iget-object v5, v0, LPt0;->E:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v5

    iget-object v6, v0, LPt0;->m:Llp0;

    iget-object v7, v0, LPt0;->I:Ljava/util/Set;

    check-cast v7, Ljava/util/Collection;

    check-cast v6, LPe2;

    invoke-virtual {v6, v4, v7}, LPe2;->b(LYs0;Ljava/util/Collection;)Z

    move-result v6

    if-eqz v5, :cond_e

    if-eqz v6, :cond_e

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "InAppMessagesManager: Setting isTriggerChanged=true for message "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v4, LYs0;->a:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LPS0;->f(Ljava/lang/String;)V

    iput-boolean v11, v4, LYs0;->h:Z

    goto :goto_6

    :catchall_1
    move-exception v0

    goto :goto_9

    :cond_f
    iget-object v2, v0, LPt0;->I:Ljava/util/Set;

    invoke-interface {v2}, Ljava/util/Set;->clear()V

    :cond_10
    iput-boolean v11, v0, LPt0;->H:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v1

    iput-object v12, v9, LHt0;->f:LPt0;

    const/4 v1, 0x4

    iput v1, v9, LHt0;->m:I

    invoke-virtual {v0, v9}, LPt0;->D(LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_11

    :goto_7
    return-object v3

    :cond_11
    :goto_8
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_9
    monitor-exit v1

    throw v0

    :cond_12
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_a
    invoke-virtual {v1, v12}, Lj41;->g(Ljava/lang/Object;)V

    throw v0

    :cond_13
    :goto_b
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public static final x(LPt0;Lbt0;)V
    .locals 7

    iget-object p0, p0, LPt0;->a:LWl0;

    iget-object v0, p1, Lbt0;->d:Ljava/lang/String;

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_7

    iget-object p1, p1, Lbt0;->c:LZs0;

    sget-object v1, LZs0;->BROWSER:LZs0;

    const/4 v2, 0x1

    if-ne p1, v1, :cond_6

    sget-object p1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    check-cast p0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p0, p0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result p1

    sub-int/2addr p1, v2

    const/4 v1, 0x0

    move v3, v1

    move v4, v3

    :goto_0
    if-gt v3, p1, :cond_5

    if-nez v4, :cond_0

    move v5, v3

    goto :goto_1

    :cond_0
    move v5, p1

    :goto_1
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x20

    invoke-static {v5, v6}, Lbz0;->u(II)I

    move-result v5

    if-gtz v5, :cond_1

    move v5, v2

    goto :goto_2

    :cond_1
    move v5, v1

    :goto_2
    if-nez v4, :cond_3

    if-nez v5, :cond_2

    move v4, v2

    goto :goto_0

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    if-nez v5, :cond_4

    goto :goto_3

    :cond_4
    add-int/lit8 p1, p1, -0x1

    goto :goto_0

    :cond_5
    :goto_3
    add-int/2addr p1, v2

    invoke-virtual {v0, v3, p1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    const-string v0, "parse(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/onesignal/common/AndroidUtils;->h(Landroid/net/Uri;)Landroid/content/Intent;

    move-result-object p1

    invoke-static {p0, p1}, LPt0;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V

    return-void

    :cond_6
    sget-object v1, LZs0;->IN_APP_WEBVIEW:LZs0;

    if-ne p1, v1, :cond_7

    sget-object p1, Lue1;->a:Lue1;

    check-cast p0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p0, p0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Lue1$a;

    invoke-direct {p1, v0, v2, p0}, Lue1$a;-><init>(Ljava/lang/String;ZLandroid/content/Context;)V

    const-string v0, "com.android.chrome"

    invoke-static {p0, v0, p1}, LGI;->a(Landroid/content/Context;Ljava/lang/String;LQI;)Z

    :cond_7
    return-void
.end method

.method public static final y(LPt0;Ljava/lang/String;Ljava/util/ArrayList;LAF;)Ljava/lang/Object;
    .locals 14

    move-object/from16 v0, p3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v1, v0, LKt0;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LKt0;

    iget v2, v1, LKt0;->j:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LKt0;->j:I

    goto :goto_0

    :cond_0
    new-instance v1, LKt0;

    invoke-direct {v1, p0, v0}, LKt0;-><init>(LPt0;LyF;)V

    :goto_0
    iget-object v0, v1, LKt0;->h:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LKt0;->j:I

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v3, :cond_3

    if-eq v3, v6, :cond_2

    if-eq v3, v5, :cond_2

    if-ne v3, v4, :cond_1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    :goto_1
    iget-object p0, v1, LKt0;->g:Ljava/util/Iterator;

    iget-object v3, v1, LKt0;->f:LPt0;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    move-object v13, v1

    move-object v0, v3

    goto :goto_2

    :cond_3
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, p0, LPt0;->c:LMm0;

    check-cast v0, Lnv0;

    invoke-virtual {v0, p1}, Lnv0;->h(Ljava/lang/String;)V

    invoke-virtual/range {p2 .. p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-object v13, v0

    move-object v0, p0

    move-object p0, v13

    move-object v13, v1

    :cond_4
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lgt0;

    iget-object v8, v1, Lgt0;->a:Ljava/lang/String;

    iget-boolean v3, v1, Lgt0;->c:Z

    if-eqz v3, :cond_5

    iget-object v1, v0, LPt0;->h:Lao0;

    iput-object v0, v13, LKt0;->f:LPt0;

    iput-object p0, v13, LKt0;->g:Ljava/util/Iterator;

    iput v6, v13, LKt0;->j:I

    check-cast v1, Lbh1;

    iget-object v3, v1, Lbh1;->a:LMm0;

    check-cast v3, Lnv0;

    invoke-virtual {v3}, Lnv0;->d()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v1, v8, v3, v13}, Lbh1;->h(Ljava/lang/String;Ljava/util/ArrayList;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_4

    goto :goto_3

    :cond_5
    iget v9, v1, Lgt0;->b:F

    const/4 v1, 0x0

    cmpl-float v1, v9, v1

    if-lez v1, :cond_6

    iget-object v1, v0, LPt0;->h:Lao0;

    iput-object v0, v13, LKt0;->f:LPt0;

    iput-object p0, v13, LKt0;->g:Ljava/util/Iterator;

    iput v5, v13, LKt0;->j:I

    move-object v7, v1

    check-cast v7, Lbh1;

    iget-object v1, v7, Lbh1;->a:LMm0;

    check-cast v1, Lnv0;

    invoke-virtual {v1}, Lnv0;->d()Ljava/util/ArrayList;

    move-result-object v12

    const-wide/16 v10, 0x0

    invoke-virtual/range {v7 .. v13}, Lbh1;->d(Ljava/lang/String;FJLjava/util/List;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_4

    goto :goto_3

    :cond_6
    iget-object v1, v0, LPt0;->h:Lao0;

    iput-object v0, v13, LKt0;->f:LPt0;

    iput-object p0, v13, LKt0;->g:Ljava/util/Iterator;

    iput v4, v13, LKt0;->j:I

    move-object v7, v1

    check-cast v7, Lbh1;

    iget-object v1, v7, Lbh1;->a:LMm0;

    check-cast v1, Lnv0;

    invoke-virtual {v1}, Lnv0;->d()Ljava/util/ArrayList;

    move-result-object v12

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    invoke-virtual/range {v7 .. v13}, Lbh1;->d(Ljava/lang/String;FJLjava/util/List;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_4

    :goto_3
    return-object v2

    :cond_7
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final z(LPt0;LYs0;Lbt0;LP32;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LPt0;->w:LF20;

    invoke-virtual {v0}, LF20;->c()Z

    move-result v1

    sget-object v2, LTi2;->a:LTi2;

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object p0, p0, LPt0;->c:LMm0;

    iget-object v1, p1, LYs0;->a:Ljava/lang/String;

    check-cast p0, Lnv0;

    invoke-virtual {p0, v1}, Lnv0;->h(Ljava/lang/String;)V

    new-instance p0, Lat0;

    invoke-direct {p0, p1, p2}, Lat0;-><init>(LYs0;Lbt0;)V

    new-instance p1, LLt0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LLt0;-><init>(Lat0;LyF;)V

    sget-object p0, LJU;->a:LAP;

    sget-object p0, LlV0;->a:Lqj0;

    new-instance v1, LE20;

    invoke-direct {v1, v0, p1, p2}, LE20;-><init>(LF20;Lkotlin/jvm/functions/Function2;LyF;)V

    invoke-static {p0, v1, p3}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    if-ne p0, p1, :cond_1

    goto :goto_0

    :cond_1
    move-object p0, v2

    :goto_0
    if-ne p0, p1, :cond_2

    return-object p0

    :cond_2
    :goto_1
    return-object v2
.end method


# virtual methods
.method public final C(LAF;)Ljava/lang/Object;
    .locals 14

    const-string v0, "InAppMessagesManager.attemptToShowInAppMessage: "

    instance-of v1, p1, LEt0;

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, LEt0;

    iget v2, v1, LEt0;->k:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LEt0;->k:I

    goto :goto_0

    :cond_0
    new-instance v1, LEt0;

    invoke-direct {v1, p0, p1}, LEt0;-><init>(LPt0;LyF;)V

    :goto_0
    iget-object p1, v1, LEt0;->i:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LEt0;->k:I

    const/4 v4, 0x5

    const/4 v5, 0x4

    const/4 v6, 0x3

    const/4 v7, 0x1

    sget-object v8, LTi2;->a:LTi2;

    const/4 v9, 0x2

    const/4 v10, 0x0

    if-eqz v3, :cond_6

    if-eq v3, v7, :cond_5

    if-eq v3, v9, :cond_4

    if-eq v3, v6, :cond_3

    if-eq v3, v5, :cond_2

    if-ne v3, v4, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v8

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v8

    :cond_3
    iget-object v0, v1, LEt0;->g:LYE1;

    iget-object v3, v1, LEt0;->f:LPt0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_4
    iget-object v3, v1, LEt0;->h:Lj41;

    iget-object v9, v1, LEt0;->g:LYE1;

    iget-object v11, v1, LEt0;->f:LPt0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v11

    move-object v11, v3

    move-object v3, p1

    move-object p1, v9

    goto :goto_2

    :cond_5
    iget-object v3, v1, LEt0;->f:LPt0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_6
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v1, LEt0;->f:LPt0;

    iput v7, v1, LEt0;->k:I

    iget-object p1, p0, LPt0;->a:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p1, v1}, Lcom/onesignal/core/internal/application/impl/a;->k(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_7

    goto/16 :goto_5

    :cond_7
    move-object v3, p0

    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_8

    const-string p1, "InAppMessagesManager.attemptToShowInAppMessage: In app message not showing due to system condition not correct"

    invoke-static {p1, v10}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v8

    :cond_8
    new-instance p1, LYE1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iget-object v11, v3, LPt0;->D:Lj41;

    iput-object v3, v1, LEt0;->f:LPt0;

    iput-object p1, v1, LEt0;->g:LYE1;

    iput-object v11, v1, LEt0;->h:Lj41;

    iput v9, v1, LEt0;->k:I

    invoke-virtual {v11, v1}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v2, :cond_9

    goto/16 :goto_5

    :cond_9
    :goto_2
    :try_start_0
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v3, LPt0;->C:Ljava/util/ArrayList;

    iget-object v12, v3, LPt0;->i:Lsu0;

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v10}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-boolean v9, v12, Lsu0;->a:Z

    if-eqz v9, :cond_a

    const-string v0, "InAppMessagesManager.attemptToShowInAppMessage: In app messaging is currently paused, in app messages will not be shown!"

    invoke-static {v0, v10}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    :cond_a
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_b

    const-string v0, "InAppMessagesManager.attemptToShowInAppMessage: There are no IAMs left in the queue!"

    invoke-static {v0, v10}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    :cond_b
    iget-object v9, v12, Lsu0;->b:Ljava/lang/String;

    if-eqz v9, :cond_c

    const-string v0, "InAppMessagesManager.attemptToShowInAppMessage: There is an IAM currently showing!"

    invoke-static {v0, v10}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    :cond_c
    const-string v9, "InAppMessagesManager.attemptToShowInAppMessage: No IAM showing currently, showing first item in the queue!"

    invoke-static {v9, v10}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v9, 0x0

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p1, LYE1;->a:Ljava/lang/Object;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v0, LYs0;

    iget-object v0, v0, LYs0;->a:Ljava/lang/String;

    iput-object v0, v12, Lsu0;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_3
    invoke-virtual {v11, v10}, Lj41;->g(Ljava/lang/Object;)V

    iget-object v0, p1, LYE1;->a:Ljava/lang/Object;

    if-eqz v0, :cond_f

    iget-object v9, v3, LPt0;->o:LCm0;

    check-cast v0, LYs0;

    iput-object v3, v1, LEt0;->f:LPt0;

    iput-object p1, v1, LEt0;->g:LYE1;

    iput-object v10, v1, LEt0;->h:Lj41;

    iput v6, v1, LEt0;->k:I

    check-cast v9, LPs0;

    invoke-virtual {v9, v0, v1}, LPs0;->b(LYs0;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_d

    goto :goto_5

    :cond_d
    move-object v13, v0

    move-object v0, p1

    move-object p1, v13

    :goto_4
    check-cast p1, Ljava/lang/Boolean;

    if-nez p1, :cond_e

    iget-object p1, v3, LPt0;->i:Lsu0;

    iput-object v10, p1, Lsu0;->b:Ljava/lang/String;

    iget-object p1, v0, LYE1;->a:Ljava/lang/Object;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, LYs0;

    iput-object v10, v1, LEt0;->f:LPt0;

    iput-object v10, v1, LEt0;->g:LYE1;

    iput v5, v1, LEt0;->k:I

    invoke-virtual {v3, p1, v1}, LPt0;->J(LYs0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_f

    goto :goto_5

    :cond_e
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_f

    iget-object p1, v3, LPt0;->i:Lsu0;

    iput-object v10, p1, Lsu0;->b:Ljava/lang/String;

    iget-object p1, v3, LPt0;->x:Ljava/util/List;

    check-cast p1, Ljava/util/Collection;

    iget-object v5, v0, LYE1;->a:Ljava/lang/Object;

    check-cast p1, Ljava/util/Collection;

    invoke-static {p1}, LCg2;->k(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object p1

    invoke-interface {p1, v5}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    iget-object p1, v0, LYE1;->a:Ljava/lang/Object;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, LYs0;

    iput-object v10, v1, LEt0;->f:LPt0;

    iput-object v10, v1, LEt0;->g:LYE1;

    iput v4, v1, LEt0;->k:I

    invoke-virtual {v3, p1, v7, v1}, LPt0;->G(LYs0;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_f

    :goto_5
    return-object v2

    :cond_f
    return-object v8

    :goto_6
    invoke-virtual {v11, v10}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method

.method public final D(LAF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p1, LFt0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LFt0;

    iget v1, v0, LFt0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LFt0;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LFt0;

    invoke-direct {v0, p0, p1}, LFt0;-><init>(LPt0;LyF;)V

    :goto_0
    iget-object p1, v0, LFt0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LFt0;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v2, v0, LFt0;->g:Ljava/util/Iterator;

    iget-object v4, v0, LFt0;->f:LPt0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "InAppMessagesManager.evaluateInAppMessages()"

    const/4 v2, 0x0

    invoke-static {p1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, p0, LPt0;->x:Ljava/util/List;

    monitor-enter v2

    :try_start_0
    iget-object v4, p0, LPt0;->x:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_3
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LYs0;

    iget-object v6, p0, LPt0;->m:Llp0;

    check-cast v6, LPe2;

    invoke-virtual {v6, v5}, LPe2;->a(LYs0;)Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {p0, v5}, LPt0;->K(LYs0;)V

    iget-object v6, p0, LPt0;->y:Ljava/util/LinkedHashSet;

    iget-object v7, v5, LYs0;->a:Ljava/lang/String;

    invoke-interface {v6, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3

    iget-object v6, v5, LYs0;->j:Ljava/util/Date;

    if-nez v6, :cond_4

    const/4 v6, 0x0

    goto :goto_2

    :cond_4
    new-instance v7, Ljava/util/Date;

    invoke-direct {v7}, Ljava/util/Date;-><init>()V

    invoke-virtual {v6, v7}, Ljava/util/Date;->before(Ljava/util/Date;)Z

    move-result v6

    :goto_2
    if-nez v6, :cond_3

    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_5
    monitor-exit v2

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v4, p0

    move-object v2, p1

    :cond_6
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LYs0;

    iput-object v4, v0, LFt0;->f:LPt0;

    iput-object v2, v0, LFt0;->g:Ljava/util/Iterator;

    iput v3, v0, LFt0;->j:I

    invoke-virtual {v4, p1, v0}, LPt0;->J(LYs0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    return-object v1

    :cond_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_4
    monitor-exit v2

    throw p1
.end method

.method public final E(Ljava/lang/String;Ljava/lang/String;LuK1;LIt0;LAF;)Ljava/lang/Object;
    .locals 14

    move-object/from16 v0, p5

    instance-of v1, v0, LGt0;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LGt0;

    iget v2, v1, LGt0;->k:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LGt0;->k:I

    :goto_0
    move-object v10, v1

    goto :goto_1

    :cond_0
    new-instance v1, LGt0;

    invoke-direct {v1, p0, v0}, LGt0;-><init>(LPt0;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v10, LGt0;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v10, LGt0;->k:I

    const/4 v3, 0x1

    const/4 v11, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-boolean p1, v10, LGt0;->h:Z

    iget-object v1, v10, LGt0;->g:Ljava/lang/String;

    iget-object v2, v10, LGt0;->f:LPt0;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception v0

    goto/16 :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, p0, LPt0;->u:LQq0;

    invoke-virtual {v0}, LQq0;->a()Z

    move-result v12

    iget-object v0, p0, LPt0;->f:LLq0;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LKq0;

    invoke-virtual {v0}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v13

    iget-object v0, p0, LPt0;->f:LLq0;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LKq0;

    invoke-virtual {v0}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v0

    if-eqz v12, :cond_3

    if-eqz v13, :cond_3

    new-instance v0, LUe2;

    iget-object v2, p0, LPt0;->t:LQD0;

    invoke-virtual {v2, v13}, LQD0;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "external_id"

    invoke-direct {v0, v4, v13, v2}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    new-instance v2, LUe2;

    const-string v4, "onesignal_id"

    invoke-direct {v2, v4, v0, v11}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v0, v2

    :goto_2
    iget-object v2, v0, LUe2;->a:Ljava/lang/Object;

    move-object v4, v2

    check-cast v4, Ljava/lang/String;

    iget-object v2, v0, LUe2;->b:Ljava/lang/Object;

    move-object v5, v2

    check-cast v5, Ljava/lang/String;

    iget-object v0, v0, LUe2;->c:Ljava/lang/Object;

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    :try_start_1
    iget-object v0, p0, LPt0;->l:LBm0;

    iput-object p0, v10, LGt0;->f:LPt0;

    iput-object v13, v10, LGt0;->g:Ljava/lang/String;

    iput-boolean v12, v10, LGt0;->h:Z

    iput v3, v10, LGt0;->k:I
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_2

    :try_start_2
    move-object v2, v0

    check-cast v2, LOs0;

    move-object v3, p1

    move-object/from16 v6, p2

    move-object/from16 v7, p3

    move-object/from16 v8, p4

    invoke-virtual/range {v2 .. v10}, LOs0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LuK1;Lte0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_1

    if-ne v0, v1, :cond_4

    return-object v1

    :cond_4
    move-object v2, p0

    move p1, v12

    move-object v1, v13

    :goto_3
    :try_start_3
    check-cast v0, Ljava/util/List;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_3
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_3 .. :try_end_3} :catch_0

    return-object v0

    :catch_1
    move-exception v0

    move-object p1, v0

    :goto_4
    move-object v2, p0

    move p1, v12

    move-object v1, v13

    goto :goto_5

    :catch_2
    move-exception v0

    goto :goto_4

    :goto_5
    const-string v3, "InAppMessagesManager: IAM fetch returned "

    if-eqz p1, :cond_5

    if-eqz v1, :cond_5

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", awaiting JWT refresh for "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v11}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v11, v2, LPt0;->G:Ljava/lang/Long;

    goto :goto_6

    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v0, Lcom/onesignal/common/exceptions/BackendException;->b:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v11}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_6
    return-object v11
.end method

.method public final F(Ljava/util/Collection;Z)V
    .locals 7

    iget-object v0, p0, LPt0;->x:Ljava/util/List;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LPt0;->x:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LYs0;

    iget-object v3, p0, LPt0;->E:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v3

    iget-object v4, p0, LPt0;->m:Llp0;

    check-cast v4, LPe2;

    invoke-virtual {v4, v2, p1}, LPe2;->b(LYs0;Ljava/util/Collection;)Z

    move-result v4

    iget-object v5, p0, LPt0;->m:Llp0;

    check-cast v5, LPe2;

    invoke-virtual {v5, v2}, LPe2;->e(LYs0;)Z

    move-result v5

    iget-boolean v6, v2, LYs0;->h:Z

    if-nez v6, :cond_0

    if-eqz v3, :cond_0

    if-nez v4, :cond_1

    if-eqz p2, :cond_0

    if-eqz v5, :cond_0

    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "InAppMessagesManager.makeRedisplayMessagesAvailableWithTriggers: Trigger changed for message: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v3, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v3, 0x1

    iput-boolean v3, v2, LYs0;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p1
.end method

.method public final G(LYs0;ZLAF;)Ljava/lang/Object;
    .locals 9

    instance-of v0, p3, LQt0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LQt0;

    iget v1, v0, LQt0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LQt0;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LQt0;

    invoke-direct {v0, p0, p3}, LQt0;-><init>(LPt0;LyF;)V

    :goto_0
    iget-object p3, v0, LQt0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LQt0;->j:I

    const/4 v3, 0x3

    const/4 v4, 0x1

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x2

    const/4 v7, 0x0

    if-eqz v2, :cond_4

    if-eq v2, v4, :cond_3

    if-eq v2, v6, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v5

    :cond_3
    iget-object p1, v0, LQt0;->g:LYs0;

    iget-object p2, v0, LQt0;->f:LPt0;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p3, p1, LYs0;->k:Z

    if-nez p3, :cond_6

    iget-object p3, p1, LYs0;->a:Ljava/lang/String;

    iget-object v2, p0, LPt0;->y:Ljava/util/LinkedHashSet;

    invoke-interface {v2, p3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    if-nez p2, :cond_5

    iget-object p2, p0, LPt0;->j:LKm0;

    check-cast p2, Lku0;

    iget-object p2, p2, Lku0;->a:LCo0;

    const-string p3, "PREFS_OS_DISPLAYED_IAMS"

    check-cast p2, Llr1;

    invoke-virtual {p2, p3, v2}, Llr1;->g(Ljava/lang/String;Ljava/util/Set;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p2

    new-instance v2, Ljava/lang/Long;

    invoke-direct {v2, p2, p3}, Ljava/lang/Long;-><init>(J)V

    iget-object p2, p0, LPt0;->i:Lsu0;

    iput-object v2, p2, Lsu0;->c:Ljava/lang/Long;

    iput-object p0, v0, LQt0;->f:LPt0;

    iput-object p1, v0, LQt0;->g:LYs0;

    iput v4, v0, LQt0;->j:I

    invoke-virtual {p0, p1, v0}, LPt0;->I(LYs0;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_5

    goto :goto_3

    :cond_5
    move-object p2, p0

    :goto_1
    new-instance p3, Ljava/lang/StringBuilder;

    const-string v2, "InAppMessagesManager.messageWasDismissed: dismissedMessages: "

    invoke-direct {p3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p2, LPt0;->y:Ljava/util/LinkedHashSet;

    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3, v7}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :cond_6
    move-object p2, p0

    :goto_2
    iget-object p3, p2, LPt0;->v:LF20;

    iget-object v2, p2, LPt0;->i:Lsu0;

    iget-object v4, p2, LPt0;->c:LMm0;

    check-cast v4, Lnv0;

    const-string v8, "InfluenceManager.onInAppMessageDismissed()"

    invoke-static {v8, v7}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v4}, Lnv0;->c()LPv;

    move-result-object v4

    invoke-virtual {v4}, LPv;->k()V

    iget-object v4, v2, Lsu0;->d:Llt0;

    if-eqz v4, :cond_7

    const-string p1, "InAppMessagesManager.messageWasDismissed: Stop evaluateMessageDisplayQueue because prompt is currently displayed"

    invoke-static {p1, v7}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v5

    :cond_7
    invoke-virtual {p3}, LF20;->c()Z

    move-result v4

    if-eqz v4, :cond_8

    new-instance v4, LRt0;

    invoke-direct {v4, p1}, LRt0;-><init>(LYs0;)V

    invoke-virtual {p3, v4}, LF20;->b(Lkotlin/jvm/functions/Function1;)V

    :cond_8
    iput-object v7, v2, Lsu0;->b:Ljava/lang/String;

    iget-object p1, p2, LPt0;->C:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_9

    const-string p1, "InAppMessagesManager.messageWasDismissed: In app message on queue available, attempting to show"

    invoke-static {p1, v7}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v7, v0, LQt0;->f:LPt0;

    iput-object v7, v0, LQt0;->g:LYs0;

    iput v6, v0, LQt0;->j:I

    invoke-virtual {p2, v0}, LPt0;->C(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_a

    goto :goto_3

    :cond_9
    const-string p1, "InAppMessagesManager.messageWasDismissed: In app message dismissed evaluating messages"

    invoke-static {p1, v7}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v7, v0, LQt0;->f:LPt0;

    iput-object v7, v0, LQt0;->g:LYs0;

    iput v3, v0, LQt0;->j:I

    invoke-virtual {p2, v0}, LPt0;->D(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_a

    :goto_3
    return-object v1

    :cond_a
    return-object v5
.end method

.method public final H(Ljava/lang/String;)V
    .locals 2

    const-string v0, "newTriggerKey"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessagesManager.onTriggerChanged(newTriggerKey: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {p1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, LPt0;->F(Ljava/util/Collection;Z)V

    new-instance p1, Lau0;

    invoke-direct {p1, p0, v1}, Lau0;-><init>(LPt0;LyF;)V

    const/4 v0, 0x0

    invoke-static {p1, v0}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public final I(LYs0;LAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p2, Lfu0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lfu0;

    iget v1, v0, Lfu0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lfu0;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Lfu0;

    invoke-direct {v0, p0, p2}, Lfu0;-><init>(LPt0;LyF;)V

    :goto_0
    iget-object p2, v0, Lfu0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lfu0;->j:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v5, :cond_1

    iget-object p1, v0, Lfu0;->g:LYs0;

    iget-object v0, v0, Lfu0;->f:LPt0;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    const/16 p2, 0x3e8

    int-to-long v8, p2

    div-long/2addr v6, v8

    iget-object p2, p1, LYs0;->e:Lpt0;

    iput-wide v6, p2, Lpt0;->b:J

    iget v2, p2, Lpt0;->c:I

    add-int/2addr v2, v5

    iput v2, p2, Lpt0;->c:I

    const/4 p2, 0x0

    iput-boolean p2, p1, LYs0;->h:Z

    iput-boolean v5, p1, LYs0;->g:Z

    iput-object p0, v0, Lfu0;->f:LPt0;

    iput-object p1, v0, Lfu0;->g:LYs0;

    iput v5, v0, Lfu0;->j:I

    iget-object p2, p0, LPt0;->k:LLm0;

    check-cast p2, Llu0;

    new-instance v2, Landroid/content/ContentValues;

    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    const-string v5, "message_id"

    iget-object v6, p1, LYs0;->a:Ljava/lang/String;

    invoke-virtual {v2, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v5, p1, LYs0;->e:Lpt0;

    iget v6, v5, Lpt0;->c:I

    new-instance v7, Ljava/lang/Integer;

    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    const-string v6, "display_quantity"

    invoke-virtual {v2, v6, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    iget-wide v5, v5, Lpt0;->b:J

    new-instance v7, Ljava/lang/Long;

    invoke-direct {v7, v5, v6}, Ljava/lang/Long;-><init>(J)V

    const-string v5, "last_display"

    invoke-virtual {v2, v5, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    iget-object v5, p1, LYs0;->d:Ljava/util/Set;

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "click_ids"

    invoke-virtual {v2, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean v5, p1, LYs0;->g:Z

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const-string v6, "displayed_in_session"

    invoke-virtual {v2, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    sget-object v5, LJU;->a:LAP;

    sget-object v5, LIO;->b:LIO;

    new-instance v6, Lru0;

    invoke-direct {v6, p2, v2, p1, v4}, Lru0;-><init>(Llu0;Landroid/content/ContentValues;LYs0;LyF;)V

    invoke-static {v5, v6, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    goto :goto_1

    :cond_3
    move-object p2, v3

    :goto_1
    if-ne p2, v1, :cond_4

    return-object v1

    :cond_4
    move-object v0, p0

    :goto_2
    iget-object p2, v0, LPt0;->j:LKm0;

    iget-object v1, v0, LPt0;->E:Ljava/util/ArrayList;

    iget-object v0, v0, LPt0;->i:Lsu0;

    iget-object v0, v0, Lsu0;->c:Ljava/lang/Long;

    check-cast p2, Lku0;

    iget-object p2, p2, Lku0;->a:LCo0;

    check-cast p2, Llr1;

    const-string v2, "OneSignal"

    const-string v5, "PREFS_OS_IAM_LAST_DISMISSED_TIME"

    invoke-virtual {p2, v0, v2, v5}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result p2

    const/4 v0, -0x1

    if-eq p2, v0, :cond_5

    invoke-virtual {v1, p2, p1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_5
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_3
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "InAppMessagesManager.persistInAppMessage: "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " with msg array data: "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v3
.end method

.method public final J(LYs0;LAF;)Ljava/lang/Object;
    .locals 8

    const-string v0, "InAppMessagesManager.queueMessageForDisplay: In app message with id: "

    instance-of v1, p2, Lgu0;

    if-eqz v1, :cond_0

    move-object v1, p2

    check-cast v1, Lgu0;

    iget v2, v1, Lgu0;->k:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lgu0;->k:I

    goto :goto_0

    :cond_0
    new-instance v1, Lgu0;

    invoke-direct {v1, p0, p2}, Lgu0;-><init>(LPt0;LyF;)V

    :goto_0
    iget-object p2, v1, Lgu0;->i:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, Lgu0;->k:I

    const/4 v4, 0x1

    const/4 v5, 0x2

    if-eqz v3, :cond_3

    if-eq v3, v4, :cond_2

    if-ne v3, v5, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v1, Lgu0;->h:Lj41;

    iget-object v3, v1, Lgu0;->g:LYs0;

    iget-object v4, v1, Lgu0;->f:LPt0;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v3

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v1, Lgu0;->f:LPt0;

    iput-object p1, v1, Lgu0;->g:LYs0;

    iget-object p2, p0, LPt0;->D:Lj41;

    iput-object p2, v1, Lgu0;->h:Lj41;

    iput v4, v1, Lgu0;->k:I

    invoke-virtual {p2, v1}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_4

    goto :goto_3

    :cond_4
    move-object v4, p0

    :goto_1
    const/4 v3, 0x0

    :try_start_0
    iget-object v6, v4, LPt0;->C:Ljava/util/ArrayList;

    invoke-virtual {v6, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_5

    iget-object v6, v4, LPt0;->i:Lsu0;

    iget-object v6, v6, Lsu0;->b:Ljava/lang/String;

    iget-object v7, p1, LYs0;->a:Ljava/lang/String;

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_5

    iget-object v6, v4, LPt0;->C:Ljava/util/ArrayList;

    invoke-virtual {v6, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, LYs0;->a:Ljava/lang/String;

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ", added to the queue"

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_5
    :goto_2
    invoke-virtual {p2, v3}, Lj41;->g(Ljava/lang/Object;)V

    iput-object v3, v1, Lgu0;->f:LPt0;

    iput-object v3, v1, Lgu0;->g:LYs0;

    iput-object v3, v1, Lgu0;->h:Lj41;

    iput v5, v1, Lgu0;->k:I

    invoke-virtual {v4, v1}, LPt0;->C(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_6

    :goto_3
    return-object v2

    :cond_6
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_5
    invoke-virtual {p2, v3}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method

.method public final K(LYs0;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v1, LYs0;->a:Ljava/lang/String;

    iget-object v3, v1, LYs0;->e:Lpt0;

    iget-object v4, v0, LPt0;->y:Ljava/util/LinkedHashSet;

    invoke-interface {v4, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    iget-object v6, v0, LPt0;->E:Ljava/util/ArrayList;

    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v7

    if-eqz v5, :cond_6

    const/4 v5, -0x1

    if-eq v7, v5, :cond_6

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LYs0;

    iget-object v6, v5, LYs0;->e:Lpt0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v7, "displayStats"

    invoke-static {v6, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-wide v7, v6, Lpt0;->b:J

    iput-wide v7, v3, Lpt0;->b:J

    iget v6, v6, Lpt0;->c:I

    iput v6, v3, Lpt0;->c:I

    iget-boolean v5, v5, LYs0;->g:Z

    iput-boolean v5, v1, LYs0;->g:Z

    iget-object v5, v0, LPt0;->m:Llp0;

    check-cast v5, LPe2;

    invoke-virtual {v5, v1}, LPe2;->e(LYs0;)Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_0

    iget-boolean v5, v1, LYs0;->g:Z

    xor-int/2addr v5, v6

    goto :goto_2

    :cond_0
    iget-boolean v5, v1, LYs0;->g:Z

    if-nez v5, :cond_1

    iget-object v5, v1, LYs0;->c:Ljava/lang/Object;

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_1

    move v5, v6

    goto :goto_0

    :cond_1
    const/4 v5, 0x0

    :goto_0
    iget-boolean v8, v1, LYs0;->h:Z

    if-nez v8, :cond_3

    if-eqz v5, :cond_2

    goto :goto_1

    :cond_2
    const/4 v5, 0x0

    goto :goto_2

    :cond_3
    :goto_1
    move v5, v6

    :goto_2
    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "InAppMessagesManager.setDataForRedisplay: "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v9, " triggerHasChanged: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    invoke-static {v8, v9}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz v5, :cond_6

    iget-wide v10, v3, Lpt0;->e:J

    iget-wide v12, v3, Lpt0;->b:J

    const-wide/16 v14, 0x0

    cmp-long v5, v12, v14

    if-gez v5, :cond_4

    goto :goto_3

    :cond_4
    iget-object v5, v3, Lpt0;->a:Lkp0;

    check-cast v5, LHa2;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    const/16 v5, 0x3e8

    int-to-long v14, v5

    div-long/2addr v12, v14

    iget-wide v14, v3, Lpt0;->b:J

    sub-long v14, v12, v14

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v8, "OSInAppMessage lastDisplayTime: "

    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v6, v3, Lpt0;->b:J

    invoke-virtual {v5, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v6, " currentTimeInSeconds: "

    const-string v7, " diffInSeconds: "

    invoke-static {v5, v6, v12, v13, v7}, LLz;->x(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    invoke-virtual {v5, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v6, " displayDelay: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v9}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    cmp-long v5, v14, v10

    if-ltz v5, :cond_6

    :goto_3
    iget v5, v3, Lpt0;->c:I

    iget v3, v3, Lpt0;->d:I

    if-ge v5, v3, :cond_5

    const/4 v6, 0x1

    goto :goto_4

    :cond_5
    const/4 v6, 0x0

    :goto_4
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "OSInAppMessage shouldDisplayAgain: "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v9}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz v6, :cond_6

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "InAppMessagesManager.setDataForRedisplay message available for redisplay: "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v9}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-interface {v4, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    iget-object v3, v0, LPt0;->z:Ljava/util/LinkedHashSet;

    invoke-interface {v3, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    iget-object v2, v0, LPt0;->A:Ljava/util/LinkedHashSet;

    invoke-interface {v2}, Ljava/util/Set;->clear()V

    iget-object v3, v0, LPt0;->j:LKm0;

    check-cast v3, Lku0;

    iget-object v3, v3, Lku0;->a:LCo0;

    const-string v4, "PREFS_OS_PAGE_IMPRESSIONED_IAMS"

    check-cast v3, Llr1;

    invoke-virtual {v3, v4, v2}, Llr1;->g(Ljava/lang/String;Ljava/util/Set;)V

    iget-object v1, v1, LYs0;->d:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->clear()V

    :cond_6
    return-void
.end method

.method public final L(LYs0;Ljava/util/List;LAF;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p3, Liu0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Liu0;

    iget v1, v0, Liu0;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Liu0;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, Liu0;

    invoke-direct {v0, p0, p3}, Liu0;-><init>(LPt0;LyF;)V

    :goto_0
    iget-object p3, v0, Liu0;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Liu0;->l:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    const/4 v5, 0x2

    const/4 v6, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v5, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Liu0;->i:Ljava/util/Iterator;

    iget-object p2, v0, Liu0;->h:Ljava/util/List;

    check-cast p2, Ljava/util/List;

    iget-object v2, v0, Liu0;->g:LYs0;

    iget-object v7, v0, Liu0;->f:LPt0;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object v10, v0

    move-object v0, p2

    move-object p2, v2

    :goto_1
    move-object v2, v10

    goto :goto_3

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    move-object v7, p2

    move-object p2, p1

    move-object p1, p3

    move-object p3, v7

    move-object v7, p0

    :cond_4
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llt0;

    iget-boolean v8, v2, Llt0;->a:Z

    if-nez v8, :cond_4

    iget-object v8, v7, LPt0;->i:Lsu0;

    iput-object v2, v8, Lsu0;->d:Llt0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v9, "InAppMessagesManager.showMultiplePrompts: IAM prompt to handle: "

    invoke-direct {v2, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v9, v8, Lsu0;->d:Llt0;

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v6}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v2, v8, Lsu0;->d:Llt0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iput-boolean v4, v2, Llt0;->a:Z

    iget-object v2, v8, Lsu0;->d:Llt0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v7, v0, Liu0;->f:LPt0;

    iput-object p2, v0, Liu0;->g:LYs0;

    move-object v8, p3

    check-cast v8, Ljava/util/List;

    iput-object v8, v0, Liu0;->h:Ljava/util/List;

    iput-object p1, v0, Liu0;->i:Ljava/util/Iterator;

    iput v4, v0, Liu0;->l:I

    invoke-virtual {v2, v0}, Llt0;->b(LAF;)Ljava/lang/Enum;

    move-result-object v2

    if-ne v2, v1, :cond_5

    goto/16 :goto_5

    :cond_5
    move-object v10, v0

    move-object v0, p3

    move-object p3, v2

    goto :goto_1

    :goto_3
    check-cast p3, Llt0$a;

    iget-object v8, v7, LPt0;->i:Lsu0;

    iput-object v6, v8, Lsu0;->d:Llt0;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "InAppMessagesManager.showMultiplePrompts: IAM prompt to handle finished with result: "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v6}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-boolean v8, p2, LYs0;->k:Z

    if-eqz v8, :cond_6

    sget-object v8, Llt0$a;->LOCATION_PERMISSIONS_MISSING_MANIFEST:Llt0$a;

    if-ne p3, v8, :cond_6

    iget-object p1, v7, LPt0;->a:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p3, p1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    const v4, 0x7f130131

    invoke-virtual {p3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p3

    const-string v4, "getString(...)"

    invoke-static {p3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v8, p1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    const v9, 0x7f130130

    invoke-virtual {v8, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Landroid/app/AlertDialog$Builder;

    iget-object p1, p1, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    invoke-direct {v4, p1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    invoke-virtual {v4, p3}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    invoke-virtual {p1, v8}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    new-instance p3, LDt0;

    invoke-direct {p3, v7, p2, v0}, LDt0;-><init>(LPt0;LYs0;Ljava/util/List;)V

    const v0, 0x104000a

    invoke-virtual {p1, v0, p3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    move-object v0, v2

    goto :goto_4

    :cond_6
    move-object p3, v0

    move-object v0, v2

    goto/16 :goto_2

    :cond_7
    :goto_4
    iget-object p1, v7, LPt0;->i:Lsu0;

    iget-object p1, p1, Lsu0;->d:Llt0;

    if-nez p1, :cond_8

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p3, "InAppMessagesManager.showMultiplePrompts: No IAM prompt to handle, dismiss message: "

    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p3, p2, LYs0;->a:Ljava/lang/String;

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v6}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v6, v0, Liu0;->f:LPt0;

    iput-object v6, v0, Liu0;->g:LYs0;

    iput-object v6, v0, Liu0;->h:Ljava/util/List;

    iput-object v6, v0, Liu0;->i:Ljava/util/Iterator;

    iput v5, v0, Liu0;->l:I

    const/4 p1, 0x0

    invoke-virtual {v7, p2, p1, v0}, LPt0;->G(LYs0;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    :goto_5
    return-object v1

    :cond_8
    return-object v3
.end method

.method public final a(Ljava/util/ArrayList;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessagesManager.removeTriggers(keys: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p0, v0}, LPt0;->r(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final b(LHm0;)V
    .locals 2

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessagesManager.removeLifecycleListener(listener: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LPt0;->v:LF20;

    invoke-virtual {v0, p1}, LF20;->e(Ljava/lang/Object;)V

    return-void
.end method

.method public final c(LT01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LT01;->c:Ljava/lang/String;

    const-string p2, "appId"

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    new-instance p1, LJt0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LJt0;-><init>(LPt0;LyF;)V

    const/4 p2, 0x1

    invoke-static {p1, p2}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public final d(LGm0;)V
    .locals 2

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessagesManager.removeClickListener(listener: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LPt0;->w:LF20;

    invoke-virtual {v0, p1}, LF20;->e(Ljava/lang/Object;)V

    return-void
.end method

.method public final e(J)V
    .locals 0

    return-void
.end method

.method public final f()V
    .locals 0

    return-void
.end method

.method public final g()V
    .locals 0

    return-void
.end method

.method public final h(LQ01;Ljava/lang/String;)V
    .locals 1

    check-cast p1, LoD;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "tag"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LJt0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LJt0;-><init>(LPt0;LyF;)V

    const/4 p2, 0x1

    invoke-static {p1, p2}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public final i(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    const-string v0, "InAppMessagesManager: Tracking trigger added early on cold start: "

    const-string v1, "key"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "value"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "InAppMessagesManager.addTrigger(key: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", value: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x29

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v1, p0, LPt0;->I:Ljava/util/Set;

    monitor-enter v1

    :try_start_0
    iget-boolean v2, p0, LPt0;->H:Z

    if-nez v2, :cond_0

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LPS0;->f(Ljava/lang/String;)V

    iget-object v0, p0, LPt0;->I:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    iget-object v0, p0, LPt0;->n:LRe2;

    invoke-virtual {v0, p1}, Lc11;->e(Ljava/lang/String;)LQ01;

    move-result-object v0

    check-cast v0, LQe2;

    const/4 v1, 0x4

    if-eqz v0, :cond_1

    const-string p1, "value"

    invoke-static {v0, p1, p2, v1}, LQ01;->w(LQ01;Ljava/lang/String;Ljava/lang/Object;I)V

    return-void

    :cond_1
    new-instance v0, LQe2;

    invoke-direct {v0}, LQe2;-><init>()V

    invoke-virtual {v0, p1}, LQ01;->z(Ljava/lang/String;)V

    const-string v2, "key"

    const/16 v3, 0xc

    invoke-static {v0, v2, p1, v3}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    const-string p1, "value"

    invoke-static {v0, p1, p2, v1}, LQ01;->w(LQ01;Ljava/lang/String;Ljava/lang/Object;I)V

    iget-object p1, p0, LPt0;->n:LRe2;

    const-string p2, "NORMAL"

    invoke-virtual {p1, v0, p2}, Lc11;->a(LQ01;Ljava/lang/String;)V

    return-void

    :goto_1
    monitor-exit v1

    throw p1
.end method

.method public final j(Ljava/util/HashMap;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessagesManager.addTriggers(triggers: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p0, v1, v0}, LPt0;->i(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final k(Z)V
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessagesManager.setPaused(value: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LPt0;->i:Lsu0;

    iget-boolean v2, v0, Lsu0;->a:Z

    iput-boolean p1, v0, Lsu0;->a:Z

    if-eqz p1, :cond_0

    iget-object v0, v0, Lsu0;->b:Ljava/lang/String;

    if-eqz v0, :cond_0

    new-instance v0, Lcu0;

    invoke-direct {v0, p0, v1}, Lcu0;-><init>(LPt0;LyF;)V

    invoke-static {v0}, LLV1;->g0(Lkotlin/jvm/functions/Function1;)V

    :cond_0
    if-eqz v2, :cond_1

    if-nez p1, :cond_1

    new-instance p1, Leu0;

    invoke-direct {p1, p0, v1}, Leu0;-><init>(LPt0;LyF;)V

    const/4 v0, 0x0

    invoke-static {p1, v0}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :cond_1
    return-void
.end method

.method public final l(Lfp0;LT01;)V
    .locals 1

    const-string v0, "subscription"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "args"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p1, p1, LGo0;

    if-eqz p1, :cond_1

    iget-object p1, p2, LT01;->b:Ljava/lang/String;

    const-string p2, "id"

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, LJt0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LJt0;-><init>(LPt0;LyF;)V

    const/4 p2, 0x1

    invoke-static {p1, p2}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final m()V
    .locals 2

    const-string v0, "InAppMessagesManager.clearTriggers()"

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LPt0;->I:Ljava/util/Set;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, LPt0;->H:Z

    if-nez v1, :cond_0

    iget-object v1, p0, LPt0;->I:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    iget-object v0, p0, LPt0;->n:LRe2;

    const-string v1, "NORMAL"

    invoke-virtual {v0, v1}, Lc11;->c(Ljava/lang/String;)V

    return-void

    :goto_1
    monitor-exit v0

    throw v1
.end method

.method public final n(Lfp0;)V
    .locals 1

    const-string v0, "subscription"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final o(Lfp0;)V
    .locals 1

    const-string v0, "subscription"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final p(Z)V
    .locals 0

    return-void
.end method

.method public final q()V
    .locals 3

    iget-object v0, p0, LPt0;->E:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LYs0;

    const/4 v2, 0x0

    iput-boolean v2, v1, LYs0;->g:Z

    goto :goto_0

    :cond_0
    new-instance v0, LJt0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LJt0;-><init>(LPt0;LyF;)V

    const/4 v1, 0x1

    invoke-static {v0, v1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public final r(Ljava/lang/String;)V
    .locals 2

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessagesManager.removeTrigger(key: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LPt0;->I:Ljava/util/Set;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, LPt0;->H:Z

    if-nez v1, :cond_0

    iget-object v1, p0, LPt0;->I:Ljava/util/Set;

    invoke-interface {v1, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    iget-object v0, p0, LPt0;->n:LRe2;

    const-string v1, "NORMAL"

    invoke-virtual {v0, p1, v1}, Lc11;->k(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :goto_1
    monitor-exit v0

    throw p1
.end method

.method public final s(LHm0;)V
    .locals 2

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessagesManager.addLifecycleListener(listener: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LPt0;->v:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method

.method public final start()V
    .locals 5

    iget-object v0, p0, LPt0;->j:LKm0;

    check-cast v0, Lku0;

    iget-object v0, v0, Lku0;->a:LCo0;

    move-object v1, v0

    check-cast v1, Llr1;

    const-string v2, "PREFS_OS_DISPLAYED_IAMS"

    invoke-virtual {v1, v2}, Llr1;->d(Ljava/lang/String;)Ljava/util/Set;

    move-result-object v1

    if-eqz v1, :cond_0

    iget-object v2, p0, LPt0;->y:Ljava/util/LinkedHashSet;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v2, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    :cond_0
    check-cast v0, Llr1;

    const-string v1, "OneSignal"

    sget-object v2, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    const-string v3, "PREFS_OS_IAM_LAST_DISMISSED_TIME"

    const/4 v4, 0x0

    invoke-virtual {v0, v1, v3, v2, v4}, Llr1;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    if-eqz v0, :cond_1

    iget-object v1, p0, LPt0;->i:Lsu0;

    iput-object v0, v1, Lsu0;->c:Ljava/lang/Long;

    :cond_1
    iget-object v0, p0, LPt0;->g:Lip0;

    check-cast v0, Lw22;

    invoke-virtual {v0, p0}, Lw22;->i(Ljava/lang/Object;)V

    iget-object v0, p0, LPt0;->d:LpD;

    invoke-virtual {v0, p0}, LmV1;->e(Ldp0;)V

    iget-object v0, p0, LPt0;->p:LEm0;

    check-cast v0, LF20;

    invoke-virtual {v0, p0}, LF20;->i(Ljava/lang/Object;)V

    iget-object v0, p0, LPt0;->m:Llp0;

    check-cast v0, LPe2;

    invoke-virtual {v0, p0}, LPe2;->i(Ljava/lang/Object;)V

    iget-object v0, p0, LPt0;->b:Lbp0;

    check-cast v0, LHR1;

    invoke-virtual {v0, p0}, LHR1;->i(Ljava/lang/Object;)V

    iget-object v0, p0, LPt0;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v0, p0}, Lcom/onesignal/core/internal/application/impl/a;->b(LVl0;)V

    iget-object v0, p0, LPt0;->f:LLq0;

    iget-object v1, p0, LPt0;->J:LPt0$a;

    invoke-virtual {v0, v1}, LmV1;->e(Ldp0;)V

    iget-object v0, p0, LPt0;->t:LQD0;

    iget-object v0, v0, LQD0;->d:LF20;

    invoke-virtual {v0, p0}, LF20;->i(Ljava/lang/Object;)V

    new-instance v0, Lju0;

    invoke-direct {v0, p0, v4}, Lju0;-><init>(LPt0;LyF;)V

    const/4 v1, 0x1

    invoke-static {v0, v1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method

.method public final t(LGm0;)V
    .locals 2

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "InAppMessagesManager.addClickListener(listener: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LPt0;->w:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method

.method public final u()Z
    .locals 1

    iget-object v0, p0, LPt0;->i:Lsu0;

    iget-boolean v0, v0, Lsu0;->a:Z

    return v0
.end method
