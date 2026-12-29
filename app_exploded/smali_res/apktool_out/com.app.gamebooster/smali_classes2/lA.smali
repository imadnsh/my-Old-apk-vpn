.class public final LlA;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:LHG;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lws1;

.field public final synthetic d:LA90;

.field public final synthetic e:LP32;

.field public final synthetic f:LaB0;


# direct methods
.method public constructor <init>(LHG;Ljava/lang/Object;Lws1;LA90;LHe0;LaB0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlA;->a:LHG;

    iput-object p2, p0, LlA;->b:Ljava/lang/Object;

    iput-object p3, p0, LlA;->c:Lws1;

    iput-object p4, p0, LlA;->d:LA90;

    check-cast p5, LP32;

    iput-object p5, p0, LlA;->e:LP32;

    iput-object p6, p0, LlA;->f:LaB0;

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p2, LkA;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LkA;

    iget v1, v0, LkA;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LkA;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LkA;

    invoke-direct {v0, p0, p2}, LkA;-><init>(LlA;LyF;)V

    :goto_0
    iget-object p2, v0, LkA;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LkA;->h:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v5, LjA;

    iget-object v10, p0, LlA;->f:LaB0;

    const/4 v11, 0x0

    iget-object v6, p0, LlA;->c:Lws1;

    iget-object v7, p0, LlA;->d:LA90;

    iget-object v8, p0, LlA;->e:LP32;

    move-object v9, p1

    invoke-direct/range {v5 .. v11}, LjA;-><init>(Lws1;LA90;LHe0;Ljava/lang/Object;LaB0;LyF;)V

    iput v4, v0, LkA;->h:I

    iget-object p1, p0, LlA;->a:LHG;

    iget-object p2, p0, LlA;->b:Ljava/lang/Object;

    invoke-static {p1, v3, p2, v5, v0}, Lth0;->d0(LHG;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    return-object v3
.end method
