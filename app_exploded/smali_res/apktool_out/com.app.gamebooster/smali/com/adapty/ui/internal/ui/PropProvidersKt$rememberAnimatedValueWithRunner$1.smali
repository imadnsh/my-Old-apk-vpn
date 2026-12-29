.class final Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.PropProvidersKt$rememberAnimatedValueWithRunner$1"
    f = "PropProviders.kt"
    l = {
        0x90,
        0x97,
        0x9f,
        0xa1,
        0xa3,
        0xa4,
        0xa6
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/PropProvidersKt;->rememberAnimatedValueWithRunner(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $anim:LMb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LMb;"
        }
    .end annotation
.end field

.field final synthetic $animations:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field final synthetic $animationsDisabled:Z

.field final synthetic $hasFiniteEnd:Z

.field final synthetic $initialValue:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field final synthetic $playedSequences:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $runner:Lcom/adapty/ui/internal/ui/AnimationRunner;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adapty/ui/internal/ui/AnimationRunner<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic $seq:J

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/AnimationRunner;JLjava/util/Set;ZLjava/util/List;Ljava/lang/Object;LMb;ZLyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/AnimationRunner<",
            "TT;>;J",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;Z",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "TT;>;>;TT;",
            "LMb;",
            "Z",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$runner:Lcom/adapty/ui/internal/ui/AnimationRunner;

    iput-wide p2, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$seq:J

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$playedSequences:Ljava/util/Set;

    iput-boolean p5, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$hasFiniteEnd:Z

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$animations:Ljava/util/List;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$initialValue:Ljava/lang/Object;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$anim:LMb;

    iput-boolean p9, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$animationsDisabled:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p10}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$runner:Lcom/adapty/ui/internal/ui/AnimationRunner;

    iget-wide v2, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$seq:J

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$playedSequences:Ljava/util/Set;

    iget-boolean v5, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$hasFiniteEnd:Z

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$animations:Ljava/util/List;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$initialValue:Ljava/lang/Object;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$anim:LMb;

    iget-boolean v9, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$animationsDisabled:Z

    move-object v10, p2

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;-><init>(Lcom/adapty/ui/internal/ui/AnimationRunner;JLjava/util/Set;ZLjava/util/List;Ljava/lang/Object;LMb;ZLyF;)V

    return-object v0
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->label:I

    const-wide/16 v2, 0x0

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x0

    packed-switch v1, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$2:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/internal/ui/AnimationPrimitive;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$1:Ljava/lang/Object;

    check-cast v6, Lcom/adapty/ui/internal/ui/AnimationRunner$Step;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$0:Ljava/lang/Object;

    check-cast v7, Lcom/adapty/ui/internal/ui/AnimationRunner;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_8

    :pswitch_1
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$1:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/internal/ui/AnimationRunner$Step;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$0:Ljava/lang/Object;

    check-cast v6, Lcom/adapty/ui/internal/ui/AnimationRunner;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_a

    :pswitch_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$2:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/internal/ui/AnimationPrimitive;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$1:Ljava/lang/Object;

    check-cast v6, Lcom/adapty/ui/internal/ui/AnimationRunner$Step;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$0:Ljava/lang/Object;

    check-cast v7, Lcom/adapty/ui/internal/ui/AnimationRunner;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_7

    :pswitch_3
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$0:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/internal/ui/AnimationRunner;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v4

    :pswitch_5
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$runner:Lcom/adapty/ui/internal/ui/AnimationRunner;

    if-nez v1, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-wide v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$seq:J

    cmp-long p1, v6, v2

    if-ltz p1, :cond_7

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$playedSequences:Ljava/util/Set;

    new-instance v8, Ljava/lang/Long;

    invoke-direct {v8, v6, v7}, Ljava/lang/Long;-><init>(J)V

    invoke-interface {p1, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_7

    iget-boolean p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$hasFiniteEnd:Z

    if-eqz p1, :cond_7

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$animations:Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    move-object v1, v5

    check-cast v1, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v2

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v1

    add-int/2addr v1, v2

    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v6

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getDurationMillis()I

    move-result v3

    add-int/2addr v3, v6

    if-ge v1, v3, :cond_4

    move-object v5, v2

    move v1, v3

    :cond_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_3

    :goto_0
    check-cast v5, Lcom/adapty/ui/internal/ui/attributes/Animation;

    if-nez v5, :cond_5

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$initialValue:Ljava/lang/Object;

    goto :goto_1

    :cond_5
    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getRepeatMode()Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    move-result-object p1

    sget-object v1, Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;->PingPong:Lcom/adapty/ui/internal/ui/attributes/Animation$RepeatMode;

    if-ne p1, v1, :cond_6

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object p1

    goto :goto_1

    :cond_6
    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getEnd()Ljava/lang/Object;

    move-result-object p1

    :goto_1
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$anim:LMb;

    const/4 v2, 0x1

    iput v2, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->label:I

    invoke-virtual {v1, p0, p1}, LMb;->e(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_f

    goto/16 :goto_9

    :cond_7
    iget-wide v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$seq:J

    cmp-long p1, v6, v2

    if-ltz p1, :cond_8

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$playedSequences:Ljava/util/Set;

    new-instance v8, Ljava/lang/Long;

    invoke-direct {v8, v6, v7}, Ljava/lang/Long;-><init>(J)V

    invoke-interface {p1, v8}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :cond_8
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$animations:Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-nez v6, :cond_9

    move-object v6, v5

    goto :goto_2

    :cond_9
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-nez v7, :cond_a

    goto :goto_2

    :cond_a
    move-object v7, v6

    check-cast v7, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v7}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v7

    :cond_b
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Lcom/adapty/ui/internal/ui/attributes/Animation;

    invoke-virtual {v9}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStartDelayMillis()I

    move-result v9

    if-le v7, v9, :cond_c

    move-object v6, v8

    move v7, v9

    :cond_c
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-nez v8, :cond_b

    :goto_2
    check-cast v6, Lcom/adapty/ui/internal/ui/attributes/Animation;

    if-eqz v6, :cond_d

    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/attributes/Animation;->getStart()Ljava/lang/Object;

    move-result-object p1

    goto :goto_3

    :cond_d
    move-object p1, v5

    :goto_3
    if-eqz p1, :cond_e

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$anim:LMb;

    invoke-virtual {v6}, LMb;->d()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_e

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$anim:LMb;

    iput-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$0:Ljava/lang/Object;

    const/4 v7, 0x2

    iput v7, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->label:I

    invoke-virtual {v6, p0, p1}, LMb;->e(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_e

    goto/16 :goto_9

    :cond_e
    :goto_4
    move-object v6, v1

    :goto_5
    invoke-virtual {v6}, Lcom/adapty/ui/internal/ui/AnimationRunner;->next()Lcom/adapty/ui/internal/ui/AnimationRunner$Step;

    move-result-object v1

    if-nez v1, :cond_10

    :cond_f
    :goto_6
    return-object v4

    :cond_10
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/AnimationRunner$Step;->getPrimitive()Lcom/adapty/ui/internal/ui/AnimationPrimitive;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;->isSnap()Z

    move-result v7

    if-eqz v7, :cond_13

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;->getDelayMillis()J

    move-result-wide v7

    cmp-long v7, v7, v2

    if-lez v7, :cond_12

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;->getDelayMillis()J

    move-result-wide v7

    iput-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$0:Ljava/lang/Object;

    iput-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$1:Ljava/lang/Object;

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$2:Ljava/lang/Object;

    const/4 v9, 0x3

    iput v9, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->label:I

    invoke-static {v7, v8, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v0, :cond_11

    goto/16 :goto_9

    :cond_11
    move-object v7, v6

    move-object v6, v1

    move-object v1, p1

    :goto_7
    move-object p1, v1

    move-object v1, v6

    move-object v6, v7

    :cond_12
    iget-object v7, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$anim:LMb;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;->getTo()Ljava/lang/Object;

    move-result-object p1

    iput-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$0:Ljava/lang/Object;

    iput-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$1:Ljava/lang/Object;

    iput-object v5, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$2:Ljava/lang/Object;

    const/4 v8, 0x4

    iput v8, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->label:I

    invoke-virtual {v7, p0, p1}, LMb;->e(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_18

    goto :goto_9

    :cond_13
    iget-boolean v7, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$animationsDisabled:Z

    if-eqz v7, :cond_17

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;->getDelayMillis()J

    move-result-wide v7

    const-wide/16 v9, 0x1f4

    cmp-long v11, v7, v9

    if-gez v11, :cond_14

    move-wide v7, v9

    :cond_14
    iput-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$0:Ljava/lang/Object;

    iput-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$1:Ljava/lang/Object;

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$2:Ljava/lang/Object;

    const/4 v9, 0x5

    iput v9, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->label:I

    invoke-static {v7, v8, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v0, :cond_15

    goto :goto_9

    :cond_15
    move-object v7, v6

    move-object v6, v1

    move-object v1, p1

    :goto_8
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$anim:LMb;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;->getTo()Ljava/lang/Object;

    move-result-object v1

    iput-object v7, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$0:Ljava/lang/Object;

    iput-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$1:Ljava/lang/Object;

    iput-object v5, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$2:Ljava/lang/Object;

    const/4 v8, 0x6

    iput v8, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->label:I

    invoke-virtual {p1, p0, v1}, LMb;->e(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_16

    goto :goto_9

    :cond_16
    move-object v1, v6

    move-object v6, v7

    goto :goto_a

    :cond_17
    iget-object v7, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->$anim:LMb;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;->getTo()Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;->getDurationMillis()I

    move-result v9

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;->getDelayMillis()J

    move-result-wide v10

    long-to-int v10, v10

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/AnimationPrimitive;->getEasing()LNY;

    move-result-object p1

    new-instance v11, Llf2;

    invoke-direct {v11, v9, v10, p1}, Llf2;-><init>(IILNY;)V

    iput-object v6, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$0:Ljava/lang/Object;

    iput-object v1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->L$1:Ljava/lang/Object;

    const/4 p1, 0x7

    iput p1, p0, Lcom/adapty/ui/internal/ui/PropProvidersKt$rememberAnimatedValueWithRunner$1;->label:I

    invoke-static {v7, v8, v11, p0}, LMb;->c(LMb;Ljava/lang/Object;Lid;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_18

    :goto_9
    return-object v0

    :cond_18
    :goto_a
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/AnimationRunner$Step;->getMarkPlayed()Lte0;

    move-result-object p1

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    goto/16 :goto_5

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method
