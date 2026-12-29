.class public final LTh1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW01;
.implements Lt41;
.implements LBy;
.implements LAw2;


# static fields
.field public static a:LTh1;


# direct methods
.method public static c(LEg2;LOA0;LHU1;LtI0;)LIg2;
    .locals 6

    const-string v0, "typeAttr"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeParameterUpperBoundEraser"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean p2, p1, LOA0;->c:Z

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, LPA0;->a:LPA0;

    const/4 v4, 0x0

    const/16 v5, 0x3d

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p1

    invoke-static/range {v0 .. v5}, LOA0;->a(LOA0;LPA0;ZLjava/util/Set;LKU1;I)LOA0;

    move-result-object p1

    :goto_0
    iget-object p2, p1, LOA0;->b:LPA0;

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p2, :cond_2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_2

    const/4 p0, 0x2

    if-ne p2, p0, :cond_1

    new-instance p0, LIZ1;

    sget-object p1, LRl2;->c:LRl2;

    invoke-direct {p0, p3, p1}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object p0

    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_2
    invoke-interface {p0}, LEg2;->s()LRl2;

    move-result-object p2

    iget-boolean p2, p2, LRl2;->b:Z

    if-nez p2, :cond_3

    new-instance p1, LIZ1;

    sget-object p2, LRl2;->c:LRl2;

    invoke-static {p0}, LIR;->e(LlM;)LhI0;

    move-result-object p0

    invoke-virtual {p0}, LhI0;->o()LKU1;

    move-result-object p0

    invoke-direct {p1, p0, p2}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object p1

    :cond_3
    invoke-virtual {p3}, LtI0;->r0()Lig2;

    move-result-object p2

    invoke-interface {p2}, Lig2;->getParameters()Ljava/util/List;

    move-result-object p2

    const-string v0, "getParameters(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_4

    new-instance p0, LIZ1;

    sget-object p1, LRl2;->e:LRl2;

    invoke-direct {p0, p3, p1}, LIZ1;-><init>(LtI0;LRl2;)V

    return-object p0

    :cond_4
    invoke-static {p0, p1}, LUg2;->k(LEg2;LOA0;)LIg2;

    move-result-object p0

    return-object p0
.end method

.method public static d(Ljava/lang/String;)LUh1;
    .locals 2

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toLowerCase(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, -0x48916256

    if-eq v0, v1, :cond_4

    const v1, -0x361a1933

    if-eq v0, v1, :cond_2

    const v1, 0x1bd1f072

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "visible"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    sget-object p0, LUh1;->b:LUh1;

    return-object p0

    :cond_2
    const-string v0, "scroll"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    sget-object p0, LUh1;->d:LUh1;

    return-object p0

    :cond_4
    const-string v0, "hidden"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    :goto_0
    const/4 p0, 0x0

    return-object p0

    :cond_5
    sget-object p0, LUh1;->c:LUh1;

    return-object p0
.end method


# virtual methods
.method public G(LTs;)LV01;
    .locals 3

    new-instance v0, Ls12;

    const-class v1, Landroid/net/Uri;

    const-class v2, Landroid/content/res/AssetFileDescriptor;

    invoke-virtual {p1, v1, v2}, LTs;->Q(Ljava/lang/Class;Ljava/lang/Class;)LV01;

    move-result-object p1

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Ls12;-><init>(LV01;I)V

    return-object v0
.end method

.method public a(I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ProbeCommands::GetVoIPResponse(): progress: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void
.end method

.method public a(Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;)V
    .locals 0

    .line 2
    return-void
.end method

.method public b()J
    .locals 2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    return-wide v0
.end method

.method public getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "topDidAppear"

    return-object v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    const-string v0, "onDidAppear"

    return-object v0
.end method
