.class public final LhR0;
.super Leh;
.source "SourceFile"


# instance fields
.field public final synthetic a:LcR0;


# direct methods
.method public constructor <init>(LcR0;)V
    .locals 0

    iput-object p1, p0, LhR0;->a:LcR0;

    invoke-direct {p0}, Leh;-><init>()V

    return-void
.end method


# virtual methods
.method public final p(Z)V
    .locals 3

    if-eqz p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, LhR0;->a:LcR0;

    iget-object v0, p1, LcR0;->b:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->b:LF20;

    invoke-virtual {v0, p0}, LF20;->e(Ljava/lang/Object;)V

    sget-object v0, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    iget-object v1, p1, LcR0;->e:Ljava/lang/String;

    iget-object v2, p1, LcR0;->b:LWl0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x1

    invoke-static {v1, v0, v2}, Lcom/onesignal/common/AndroidUtils;->e(Ljava/lang/String;ZLWl0;)Z

    move-result v0

    iget-object v1, p1, LcR0;->c:LUq2;

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v1, v2}, LUq2;->a(Ljava/lang/Object;)V

    iget-object p1, p1, LcR0;->d:LF20;

    new-instance v1, LgR0;

    invoke-direct {v1, v0}, LgR0;-><init>(Z)V

    invoke-virtual {p1, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
