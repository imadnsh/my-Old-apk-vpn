.class public final LHo1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LNo1;

.field public final synthetic i:Ljava/lang/CharSequence;

.field public final synthetic j:J


# direct methods
.method public constructor <init>(JLyF;LNo1;Ljava/lang/CharSequence;)V
    .locals 0

    iput-object p4, p0, LHo1;->h:LNo1;

    iput-object p5, p0, LHo1;->i:Ljava/lang/CharSequence;

    iput-wide p1, p0, LHo1;->j:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LHo1;

    iget-object v5, p0, LHo1;->i:Ljava/lang/CharSequence;

    iget-wide v1, p0, LHo1;->j:J

    iget-object v4, p0, LHo1;->h:LNo1;

    move-object v3, p2

    invoke-direct/range {v0 .. v5}, LHo1;-><init>(JLyF;LNo1;Ljava/lang/CharSequence;)V

    iput-object p1, v0, LHo1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Landroid/view/textclassifier/TextClassifier;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LHo1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LHo1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LHo1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LHo1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LHo1;->g:Ljava/lang/Object;

    move-object v7, p1

    check-cast v7, Landroid/view/textclassifier/TextClassifier;

    iput v2, p0, LHo1;->f:I

    iget-object v3, p0, LHo1;->h:LNo1;

    iget-object v4, p0, LHo1;->i:Ljava/lang/CharSequence;

    iget-wide v5, p0, LHo1;->j:J

    move-object v8, p0

    invoke-static/range {v3 .. v8}, LNo1;->a(LNo1;Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
