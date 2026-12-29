.class public final synthetic Lio/sentry/android/replay/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/I1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LYE1;


# direct methods
.method public synthetic constructor <init>(LYE1;I)V
    .locals 0

    iput p2, p0, Lio/sentry/android/replay/k;->a:I

    iput-object p1, p0, Lio/sentry/android/replay/k;->b:LYE1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final h(Lio/sentry/f0;)V
    .locals 2

    iget v0, p0, Lio/sentry/android/replay/k;->a:I

    iget-object v1, p0, Lio/sentry/android/replay/k;->b:LYE1;

    packed-switch v0, :pswitch_data_0

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Lio/sentry/f0;->t()Ljava/util/Queue;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, v1, LYE1;->a:Ljava/lang/Object;

    return-void

    :pswitch_0
    sget v0, Lio/sentry/android/replay/ReplayIntegration;->p:I

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Lio/sentry/f0;->getScreen()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    const/16 v0, 0x2e

    invoke-static {v0, p1, p1}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, v1, LYE1;->a:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
