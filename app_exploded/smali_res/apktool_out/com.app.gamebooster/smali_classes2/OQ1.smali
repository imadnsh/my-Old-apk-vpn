.class public abstract LOQ1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LLQ1;

.field public static final b:LLQ1;

.field public static final c:Lyl1;

.field public static final d:Lyl1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LNL1;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, LNL1;-><init>(I)V

    sget-boolean v1, LZs;->a:Z

    if-eqz v1, :cond_0

    new-instance v2, LQz0;

    invoke-direct {v2, v0}, LQz0;-><init>(Lkotlin/jvm/functions/Function1;)V

    goto :goto_0

    :cond_0
    new-instance v2, LbA2;

    invoke-direct {v2, v0}, LbA2;-><init>(Lkotlin/jvm/functions/Function1;)V

    :goto_0
    sput-object v2, LOQ1;->a:LLQ1;

    new-instance v0, LNL1;

    const/16 v2, 0x14

    invoke-direct {v0, v2}, LNL1;-><init>(I)V

    if-eqz v1, :cond_1

    new-instance v2, LQz0;

    invoke-direct {v2, v0}, LQz0;-><init>(Lkotlin/jvm/functions/Function1;)V

    goto :goto_1

    :cond_1
    new-instance v2, LbA2;

    invoke-direct {v2, v0}, LbA2;-><init>(Lkotlin/jvm/functions/Function1;)V

    :goto_1
    sput-object v2, LOQ1;->b:LLQ1;

    new-instance v0, LML1;

    const/16 v2, 0x1d

    invoke-direct {v0, v2}, LML1;-><init>(I)V

    if-eqz v1, :cond_2

    new-instance v2, Lgz2;

    invoke-direct {v2, v0}, Lgz2;-><init>(Lkotlin/jvm/functions/Function2;)V

    goto :goto_2

    :cond_2
    new-instance v2, LQz0;

    invoke-direct {v2, v0}, LQz0;-><init>(Lkotlin/jvm/functions/Function2;)V

    :goto_2
    sput-object v2, LOQ1;->c:Lyl1;

    new-instance v0, LNQ1;

    const/4 v2, 0x0

    invoke-direct {v0, v2}, LNQ1;-><init>(I)V

    if-eqz v1, :cond_3

    new-instance v1, Lgz2;

    invoke-direct {v1, v0}, Lgz2;-><init>(Lkotlin/jvm/functions/Function2;)V

    goto :goto_3

    :cond_3
    new-instance v1, LQz0;

    invoke-direct {v1, v0}, LQz0;-><init>(Lkotlin/jvm/functions/Function2;)V

    :goto_3
    sput-object v1, LOQ1;->d:Lyl1;

    return-void
.end method
