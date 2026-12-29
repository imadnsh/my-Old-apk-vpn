.class public final Loh1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lco0;


# instance fields
.field public final a:Lkm0;


# direct methods
.method public constructor <init>(Lkm0;)V
    .locals 1

    const-string v0, "_databaseProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Loh1;->a:Lkm0;

    return-void
.end method

.method public static final a(Loh1;Lpv0;Lqh1;Lqh1;Ljava/lang/String;Lph1;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p0, Ldh1;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p0, p0, p1

    const/4 p1, 0x1

    const/4 v0, 0x0

    if-eq p0, p1, :cond_2

    const/4 p1, 0x2

    if-eq p0, p1, :cond_0

    return-void

    :cond_0
    new-instance p0, Lorg/json/JSONArray;

    invoke-direct {p0, p4}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    iput-object p0, p3, Lqh1;->b:Lorg/json/JSONArray;

    if-eqz p5, :cond_1

    iput-object p3, p5, Lph1;->b:Lqh1;

    return-void

    :cond_1
    new-instance p0, Lph1;

    invoke-direct {p0, v0, p3}, Lph1;-><init>(Lqh1;Lqh1;)V

    return-void

    :cond_2
    new-instance p0, Lorg/json/JSONArray;

    invoke-direct {p0, p4}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    iput-object p0, p2, Lqh1;->b:Lorg/json/JSONArray;

    if-eqz p5, :cond_3

    iput-object p2, p5, Lph1;->a:Lqh1;

    return-void

    :cond_3
    new-instance p0, Lph1;

    invoke-direct {p0, p2, v0}, Lph1;-><init>(Lqh1;Lqh1;)V

    return-void
.end method

.method public static b(Ljava/util/ArrayList;Lorg/json/JSONArray;Ljv0;)V
    .locals 4

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    :try_start_0
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    new-instance v3, LXs;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-direct {v3, v2, p2}, LXs;-><init>(Ljava/lang/String;Ljv0;)V

    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v2

    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public final c(LQg1;LAF;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LJU;->a:LAP;

    sget-object v0, LIO;->b:LIO;

    new-instance v1, Lfh1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lfh1;-><init>(Loh1;LQg1;LyF;)V

    invoke-static {v0, v1, p2}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final d(LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p1, Lgh1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lgh1;

    iget v1, v0, Lgh1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lgh1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lgh1;

    invoke-direct {v0, p0, p1}, Lgh1;-><init>(Loh1;LyF;)V

    :goto_0
    iget-object p1, v0, Lgh1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lgh1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lgh1;->f:Ljava/util/ArrayList;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v4, Lih1;

    const/4 v5, 0x0

    invoke-direct {v4, p0, p1, v5}, Lih1;-><init>(Loh1;Ljava/util/List;LyF;)V

    iput-object p1, v0, Lgh1;->f:Ljava/util/ArrayList;

    iput v3, v0, Lgh1;->i:I

    invoke-static {v2, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    return-object p1
.end method

.method public final e(Ljava/lang/String;Ljava/util/List;LAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p3, Ljh1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Ljh1;

    iget v1, v0, Ljh1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Ljh1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Ljh1;

    invoke-direct {v0, p0, p3}, Ljh1;-><init>(Loh1;LyF;)V

    :goto_0
    iget-object p3, v0, Ljh1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Ljh1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Ljh1;->f:Ljava/util/ArrayList;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    sget-object p3, LJU;->a:LAP;

    sget-object p3, LIO;->b:LIO;

    new-instance v4, Llh1;

    const/4 v9, 0x0

    move-object v7, p0

    move-object v6, p1

    move-object v5, p2

    invoke-direct/range {v4 .. v9}, Llh1;-><init>(Ljava/util/List;Ljava/lang/String;Loh1;Ljava/util/List;LyF;)V

    iput-object v8, v0, Ljh1;->f:Ljava/util/ArrayList;

    iput v3, v0, Ljh1;->i:I

    invoke-static {p3, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    return-object v8
.end method
