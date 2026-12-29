.class public final LMo1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lj41;

.field public g:LNo1;

.field public h:Ljava/lang/CharSequence;

.field public i:J

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/CharSequence;

.field public final synthetic m:J

.field public final synthetic n:LNo1;


# direct methods
.method public constructor <init>(JLyF;LNo1;Ljava/lang/CharSequence;)V
    .locals 0

    iput-object p5, p0, LMo1;->l:Ljava/lang/CharSequence;

    iput-wide p1, p0, LMo1;->m:J

    iput-object p4, p0, LMo1;->n:LNo1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LMo1;

    iget-wide v1, p0, LMo1;->m:J

    iget-object v4, p0, LMo1;->n:LNo1;

    iget-object v5, p0, LMo1;->l:Ljava/lang/CharSequence;

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, LMo1;-><init>(JLyF;LNo1;Ljava/lang/CharSequence;)V

    iput-object p1, v0, LMo1;->k:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Landroid/view/textclassifier/TextClassifier;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LMo1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LMo1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LMo1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LMo1;->j:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-wide v0, p0, LMo1;->i:J

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-wide v0, p0, LMo1;->i:J

    iget-object v2, p0, LMo1;->h:Ljava/lang/CharSequence;

    check-cast v2, Ljava/lang/CharSequence;

    iget-object v3, p0, LMo1;->g:LNo1;

    iget-object v4, p0, LMo1;->f:Lj41;

    iget-object v5, p0, LMo1;->k:Ljava/lang/Object;

    check-cast v5, Landroid/view/textclassifier/TextSelection;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LMo1;->k:Ljava/lang/Object;

    move-object v8, p1

    check-cast v8, Landroid/view/textclassifier/TextClassifier;

    invoke-static {}, LFo1;->u()V

    iget-wide v4, p0, LMo1;->m:J

    invoke-static {v4, v5}, Lv92;->f(J)I

    move-result p1

    invoke-static {v4, v5}, Lv92;->e(J)I

    move-result v1

    iget-object v4, p0, LMo1;->l:Ljava/lang/CharSequence;

    invoke-static {v4, p1, v1}, LFo1;->r(Ljava/lang/CharSequence;II)Landroid/view/textclassifier/TextSelection$Request$Builder;

    move-result-object p1

    iget-object v1, p0, LMo1;->n:LNo1;

    invoke-virtual {v1}, LNo1;->b()Landroid/os/LocaleList;

    move-result-object v5

    invoke-static {p1, v5}, LFo1;->q(Landroid/view/textclassifier/TextSelection$Request$Builder;Landroid/os/LocaleList;)Landroid/view/textclassifier/TextSelection$Request$Builder;

    move-result-object p1

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1f

    if-lt v5, v6, :cond_3

    invoke-static {p1}, LLo1;->y(Landroid/view/textclassifier/TextSelection$Request$Builder;)V

    :cond_3
    invoke-static {p1}, LFo1;->s(Landroid/view/textclassifier/TextSelection$Request$Builder;)Landroid/view/textclassifier/TextSelection$Request;

    move-result-object p1

    invoke-static {v8, p1}, LFo1;->t(Landroid/view/textclassifier/TextClassifier;Landroid/view/textclassifier/TextSelection$Request;)Landroid/view/textclassifier/TextSelection;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/textclassifier/TextSelection;->getSelectionStartIndex()I

    move-result v7

    invoke-virtual {p1}, Landroid/view/textclassifier/TextSelection;->getSelectionEndIndex()I

    move-result v9

    invoke-static {v7, v9}, Lbv2;->g(II)J

    move-result-wide v9

    if-lt v5, v6, :cond_5

    invoke-static {p1}, LLo1;->q(Landroid/view/textclassifier/TextSelection;)Landroid/view/textclassifier/TextClassification;

    move-result-object v5

    if-eqz v5, :cond_5

    iget-object v2, v1, LNo1;->e:Lj41;

    iput-object p1, p0, LMo1;->k:Ljava/lang/Object;

    iput-object v2, p0, LMo1;->f:Lj41;

    iput-object v1, p0, LMo1;->g:LNo1;

    move-object v5, v4

    check-cast v5, Ljava/lang/CharSequence;

    iput-object v5, p0, LMo1;->h:Ljava/lang/CharSequence;

    iput-wide v9, p0, LMo1;->i:J

    iput v3, p0, LMo1;->j:I

    invoke-virtual {v2, p0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_4

    goto :goto_1

    :cond_4
    move-object v0, v4

    move-object v4, v2

    move-object v2, v0

    move-object v5, p1

    move-object v3, v1

    move-wide v0, v9

    :goto_0
    const/4 p1, 0x0

    :try_start_0
    new-instance v6, LY62;

    invoke-static {v5}, LLo1;->q(Landroid/view/textclassifier/TextSelection;)Landroid/view/textclassifier/TextClassification;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v6, v2, v0, v1, v5}, LY62;-><init>(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassification;)V

    iget-object v2, v3, LNo1;->g:LOl1;

    invoke-virtual {v2, v6}, LOl1;->setValue(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v4, p1}, Lj41;->g(Ljava/lang/Object;)V

    goto :goto_2

    :catchall_0
    move-exception v0

    invoke-virtual {v4, p1}, Lj41;->g(Ljava/lang/Object;)V

    throw v0

    :cond_5
    iput-wide v9, p0, LMo1;->i:J

    iput v2, p0, LMo1;->j:I

    iget-object v4, p0, LMo1;->n:LNo1;

    iget-object v5, p0, LMo1;->l:Ljava/lang/CharSequence;

    move-wide v6, v9

    move-object v9, p0

    invoke-static/range {v4 .. v9}, LNo1;->a(LNo1;Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    :goto_1
    return-object v0

    :cond_6
    move-wide v0, v6

    :goto_2
    new-instance p1, Lv92;

    invoke-direct {p1, v0, v1}, Lv92;-><init>(J)V

    return-object p1
.end method
