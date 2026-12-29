.class public final LNU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LvG1;


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public b:LOU;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNU;->a:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    iget-object v0, p0, LNU;->a:Lkotlin/jvm/functions/Function1;

    sget-object v1, LGz0;->b:LPU;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LOU;

    iput-object v0, p0, LNU;->b:LOU;

    return-void
.end method

.method public final d()V
    .locals 0

    return-void
.end method

.method public final f()V
    .locals 1

    iget-object v0, p0, LNU;->b:LOU;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LOU;->dispose()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LNU;->b:LOU;

    return-void
.end method
