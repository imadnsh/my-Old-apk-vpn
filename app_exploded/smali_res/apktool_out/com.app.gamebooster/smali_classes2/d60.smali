.class public final Ld60;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld60$a;
    }
.end annotation


# static fields
.field public static final b:Ld60$a;


# instance fields
.field public final a:Lrm0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld60$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ld60$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Ld60;->b:Ld60$a;

    return-void
.end method

.method public constructor <init>(Lrm0;)V
    .locals 1

    const-string v0, "http"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld60;->a:Lrm0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p4, Le60;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Le60;

    iget v1, v0, Le60;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Le60;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Le60;

    invoke-direct {v0, p0, p4}, Le60;-><init>(Ld60;LyF;)V

    :goto_0
    iget-object p4, v0, Le60;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Le60;->h:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p4, Ljf2;->a:Ljf2;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p4, "appId"

    invoke-static {p1, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_3

    goto :goto_2

    :cond_3
    const/4 v2, 0x0

    :goto_1
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result v5

    const/16 v6, 0x2f

    if-ge v2, v5, :cond_6

    invoke-virtual {p4, v2}, Ljava/lang/String;->charAt(I)C

    move-result v5

    if-eq v5, v6, :cond_5

    const/16 v6, 0x3f

    if-eq v5, v6, :cond_5

    const/16 v6, 0x23

    if-ne v5, v6, :cond_4

    goto :goto_2

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_5
    :goto_2
    sget-object p1, LCG1;->f:LCG1$a;

    sget-object p2, LEG1;->INVALID_APP_ID:LEG1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, v3, v3}, LCG1$a;->a(LEG1;Ljava/lang/Integer;Ljava/lang/String;)LCG1;

    move-result-object p1

    return-object p1

    :cond_6
    sget-object p4, Ljf2;->a:Ljf2;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p4, "label"

    invoke-static {p3, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p4, Ljf2;->b:LcG1;

    invoke-virtual {p4, p3}, LcG1;->c(Ljava/lang/CharSequence;)Z

    move-result p4

    if-nez p4, :cond_7

    sget-object p1, LCG1;->f:LCG1$a;

    sget-object p2, LEG1;->INVALID_SDK_VERSION:LEG1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, v3, v3}, LCG1$a;->a(LEG1;Ljava/lang/Integer;Ljava/lang/String;)LCG1;

    move-result-object p1

    return-object p1

    :cond_7
    const-string p4, "platform"

    invoke-static {p2, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljf2;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p2}, Ljf2;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p3}, Ljf2;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    new-instance p4, Ljava/lang/StringBuilder;

    const-string v2, "apps/"

    invoke-direct {p4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "/sdk/features/"

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput v4, v0, Le60;->h:I

    iget-object p2, p0, Ld60;->a:Lrm0;

    check-cast p2, Lg60;

    invoke-virtual {p2, p1, v0}, Lg60;->a(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_8

    return-object v1

    :cond_8
    :goto_3
    check-cast p4, Lh60;

    iget-object p1, p4, Lh60;->b:Ljava/lang/String;

    iget p2, p4, Lh60;->a:I

    const/16 p3, 0xc8

    sget-object p4, Ld60;->b:Ld60$a;

    if-eq p2, p3, :cond_a

    const/16 p3, 0xc9

    if-eq p2, p3, :cond_a

    const/16 p3, 0xca

    if-eq p2, p3, :cond_a

    const/16 p3, 0x130

    if-ne p2, p3, :cond_9

    goto :goto_4

    :cond_9
    sget-object p3, LCG1;->f:LCG1$a;

    sget-object v0, LEG1;->NON_SUCCESS_HTTP:LEG1;

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, p2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ld60$a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1, p1}, LCG1$a;->a(LEG1;Ljava/lang/Integer;Ljava/lang/String;)LCG1;

    move-result-object p1

    return-object p1

    :cond_a
    :goto_4
    if-eqz p1, :cond_f

    invoke-static {p1}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result p3

    if-eqz p3, :cond_b

    goto :goto_9

    :cond_b
    sget-object p3, Li60;->a:Li60;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    sget-object p3, Li60;->b:LXB0;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LTB0;->a:LTB0;

    invoke-virtual {p3, v0, p1}, LtB0;->b(LyF0;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LOB0;

    instance-of v0, p3, LfC0;

    if-eqz v0, :cond_c

    check-cast p3, LfC0;

    goto :goto_5

    :cond_c
    move-object p3, v3

    :goto_5
    if-nez p3, :cond_d

    :catchall_0
    :goto_6
    move-object v6, v3

    goto :goto_7

    :cond_d
    invoke-static {p3}, Li60;->a(LfC0;)LDG1;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_6

    :goto_7
    if-eqz v6, :cond_e

    sget-object p1, LCG1;->f:LCG1$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, LCG1;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v5, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v10}, LCG1;-><init>(ZLDG1;LEG1;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    goto :goto_8

    :cond_e
    sget-object p3, LCG1;->f:LCG1$a;

    sget-object v0, LEG1;->INVALID_JSON:LEG1;

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, p2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ld60$a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1, p1}, LCG1$a;->a(LEG1;Ljava/lang/Integer;Ljava/lang/String;)LCG1;

    move-result-object v4

    :goto_8
    return-object v4

    :cond_f
    :goto_9
    sget-object p3, LCG1;->f:LCG1$a;

    sget-object v0, LEG1;->EMPTY_BODY:LEG1;

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, p2}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ld60$a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1, p1}, LCG1$a;->a(LEG1;Ljava/lang/Integer;Ljava/lang/String;)LCG1;

    move-result-object p1

    return-object p1
.end method
