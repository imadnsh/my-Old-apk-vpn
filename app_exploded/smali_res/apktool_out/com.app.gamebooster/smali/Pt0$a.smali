.class public final LPt0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldp0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LPt0;-><init>(LWl0;Lbp0;LMm0;LpD;Lop0;LLq0;Lip0;Lao0;Lsu0;LKm0;LLm0;LBm0;Llp0;LRe2;LCm0;LEm0;LYm0;Lkp0;Lcm0;LQD0;LQq0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LPt0;


# direct methods
.method public constructor <init>(LPt0;)V
    .locals 0

    iput-object p1, p0, LPt0$a;->a:LPt0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final c(LT01;Ljava/lang/String;)V
    .locals 2

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p1, LT01;->c:Ljava/lang/String;

    const-string v0, "onesignal_id"

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    iget-object p2, p1, LT01;->d:Ljava/lang/Object;

    const-string v0, "null cannot be cast to non-null type kotlin.String"

    invoke-static {p2, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Ljava/lang/String;

    iget-object p1, p1, LT01;->e:Ljava/lang/Object;

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/String;

    sget-object v0, Ljm0;->a:Ljm0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, Ljm0;->b(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-static {p1}, Ljm0;->b(Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_0

    new-instance p2, LOt0;

    iget-object v0, p0, LPt0$a;->a:LPt0;

    const/4 v1, 0x0

    invoke-direct {p2, v0, p1, v1}, LOt0;-><init>(LPt0;Ljava/lang/String;LyF;)V

    const/4 p1, 0x1

    invoke-static {p2, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :cond_0
    return-void
.end method

.method public final h(LQ01;Ljava/lang/String;)V
    .locals 1

    check-cast p1, LKq0;

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "tag"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LPt0$a;->a:LPt0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, LPt0$a;->a:LPt0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method
