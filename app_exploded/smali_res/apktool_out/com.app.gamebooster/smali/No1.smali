.class public final LNo1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LHG;

.field public final b:Landroid/content/Context;

.field public final c:LnP1;

.field public final d:LJQ0;

.field public final e:Lj41;

.field public f:Landroid/view/textclassifier/TextClassifier;

.field public final g:LOl1;

.field public final h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LHG;Landroid/content/Context;LnP1;LJQ0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNo1;->a:LHG;

    iput-object p2, p0, LNo1;->b:Landroid/content/Context;

    iput-object p3, p0, LNo1;->c:LnP1;

    iput-object p4, p0, LNo1;->d:LJQ0;

    new-instance p1, Lj41;

    invoke-direct {p1}, Lj41;-><init>()V

    iput-object p1, p0, LNo1;->e:Lj41;

    const/4 p1, 0x0

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LNo1;->g:LOl1;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNo1;->h:Ljava/lang/Object;

    return-void
.end method

.method public static final a(LNo1;Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;LAF;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p5

    iget-object v2, v0, LNo1;->e:Lj41;

    iget-object v3, v0, LNo1;->g:LOl1;

    instance-of v4, v1, LGo1;

    if-eqz v4, :cond_0

    move-object v4, v1

    check-cast v4, LGo1;

    iget v5, v4, LGo1;->l:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, LGo1;->l:I

    goto :goto_0

    :cond_0
    new-instance v4, LGo1;

    invoke-direct {v4, v0, v1}, LGo1;-><init>(LNo1;LAF;)V

    :goto_0
    iget-object v1, v4, LGo1;->j:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v4, LGo1;->l:I

    sget-object v7, LTi2;->a:LTi2;

    const/4 v8, 0x2

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v6, :cond_3

    if-eq v6, v9, :cond_2

    if-ne v6, v8, :cond_1

    iget-wide v5, v4, LGo1;->i:J

    iget-object v2, v4, LGo1;->h:Lj41;

    iget-object v0, v4, LGo1;->g:Ljava/lang/Object;

    check-cast v0, Landroid/view/textclassifier/TextClassification;

    iget-object v4, v4, LGo1;->f:Ljava/lang/CharSequence;

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-wide v11, v4, LGo1;->i:J

    iget-object v6, v4, LGo1;->h:Lj41;

    iget-object v13, v4, LGo1;->g:Ljava/lang/Object;

    check-cast v13, Landroid/view/textclassifier/TextClassifier;

    iget-object v14, v4, LGo1;->f:Ljava/lang/CharSequence;

    check-cast v14, Ljava/lang/CharSequence;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/CharSequence;

    iput-object v1, v4, LGo1;->f:Ljava/lang/CharSequence;

    move-object/from16 v1, p4

    iput-object v1, v4, LGo1;->g:Ljava/lang/Object;

    iput-object v2, v4, LGo1;->h:Lj41;

    move-wide/from16 v11, p2

    iput-wide v11, v4, LGo1;->i:J

    iput v9, v4, LGo1;->l:I

    invoke-virtual {v2, v4}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v5, :cond_4

    goto :goto_4

    :cond_4
    move-object/from16 v14, p1

    move-object v13, v1

    move-object v6, v2

    :goto_1
    :try_start_0
    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LY62;

    if-eqz v1, :cond_6

    sget-object v15, LPo1;->a:LD02;

    iget-wide v8, v1, LY62;->b:J

    invoke-static {v11, v12, v8, v9}, Lv92;->b(JJ)Z

    move-result v8

    if-eqz v8, :cond_5

    iget-object v1, v1, LY62;->a:Ljava/lang/CharSequence;

    invoke-static {v14, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_5

    const/4 v1, 0x1

    :goto_2
    const/4 v15, 0x1

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_6

    :cond_5
    const/4 v1, 0x0

    goto :goto_2

    :goto_3
    if-ne v1, v15, :cond_6

    invoke-virtual {v6, v10}, Lj41;->g(Ljava/lang/Object;)V

    return-object v7

    :cond_6
    invoke-virtual {v6, v10}, Lj41;->g(Ljava/lang/Object;)V

    invoke-static {}, Ldy;->p()V

    invoke-static {v11, v12}, Lv92;->f(J)I

    move-result v1

    invoke-static {v11, v12}, Lv92;->e(J)I

    move-result v6

    invoke-static {v14, v1, v6}, Ldy;->m(Ljava/lang/CharSequence;II)Landroid/view/textclassifier/TextClassification$Request$Builder;

    move-result-object v1

    invoke-virtual {v0}, LNo1;->b()Landroid/os/LocaleList;

    move-result-object v0

    invoke-static {v1, v0}, LFo1;->k(Landroid/view/textclassifier/TextClassification$Request$Builder;Landroid/os/LocaleList;)Landroid/view/textclassifier/TextClassification$Request$Builder;

    move-result-object v0

    invoke-static {v0}, LFo1;->l(Landroid/view/textclassifier/TextClassification$Request$Builder;)Landroid/view/textclassifier/TextClassification$Request;

    move-result-object v0

    invoke-static {v13, v0}, LFo1;->m(Landroid/view/textclassifier/TextClassifier;Landroid/view/textclassifier/TextClassification$Request;)Landroid/view/textclassifier/TextClassification;

    move-result-object v0

    move-object v1, v14

    check-cast v1, Ljava/lang/CharSequence;

    iput-object v1, v4, LGo1;->f:Ljava/lang/CharSequence;

    iput-object v0, v4, LGo1;->g:Ljava/lang/Object;

    iput-object v2, v4, LGo1;->h:Lj41;

    iput-wide v11, v4, LGo1;->i:J

    const/4 v1, 0x2

    iput v1, v4, LGo1;->l:I

    invoke-virtual {v2, v4}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v5, :cond_7

    :goto_4
    return-object v5

    :cond_7
    move-wide v5, v11

    move-object v4, v14

    :goto_5
    :try_start_1
    new-instance v1, LY62;

    invoke-direct {v1, v4, v5, v6, v0}, LY62;-><init>(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassification;)V

    invoke-virtual {v3, v1}, LOl1;->setValue(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual {v2, v10}, Lj41;->g(Ljava/lang/Object;)V

    return-object v7

    :catchall_1
    move-exception v0

    invoke-virtual {v2, v10}, Lj41;->g(Ljava/lang/Object;)V

    throw v0

    :goto_6
    invoke-virtual {v6, v10}, Lj41;->g(Ljava/lang/Object;)V

    throw v0
.end method


# virtual methods
.method public final b()Landroid/os/LocaleList;
    .locals 4

    const/4 v0, 0x0

    iget-object v1, p0, LNo1;->d:LJQ0;

    if-eqz v1, :cond_1

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v1, v1, LJQ0;->a:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LIQ0;

    iget-object v3, v3, LIQ0;->a:Ljava/util/Locale;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-array v0, v0, [Ljava/util/Locale;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/util/Locale;

    array-length v1, v0

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/util/Locale;

    new-instance v1, Landroid/os/LocaleList;

    invoke-direct {v1, v0}, Landroid/os/LocaleList;-><init>([Ljava/util/Locale;)V

    return-object v1

    :cond_1
    new-instance v1, Landroid/os/LocaleList;

    sget-object v2, Luo1;->a:LHS;

    invoke-virtual {v2}, LHS;->C()LJQ0;

    move-result-object v2

    iget-object v2, v2, LJQ0;->a:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIQ0;

    iget-object v0, v0, LIQ0;->a:Ljava/util/Locale;

    filled-new-array {v0}, [Ljava/util/Locale;

    move-result-object v0

    invoke-direct {v1, v0}, Landroid/os/LocaleList;-><init>([Ljava/util/Locale;)V

    return-object v1
.end method
