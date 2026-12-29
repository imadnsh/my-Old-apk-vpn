.class public final Lio/sentry/android/replay/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lio/sentry/android/replay/ReplayIntegration;

.field public final synthetic b:J

.field public final synthetic c:Lio/sentry/protocol/w;

.field public final synthetic d:LYE1;

.field public final synthetic e:Ljava/util/Date;


# direct methods
.method public constructor <init>(Lio/sentry/android/replay/ReplayIntegration;JLio/sentry/protocol/w;LYE1;Ljava/util/Date;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/n;->a:Lio/sentry/android/replay/ReplayIntegration;

    iput-wide p2, p0, Lio/sentry/android/replay/n;->b:J

    iput-object p4, p0, Lio/sentry/android/replay/n;->c:Lio/sentry/protocol/w;

    iput-object p5, p0, Lio/sentry/android/replay/n;->d:LYE1;

    iput-object p6, p0, Lio/sentry/android/replay/n;->e:Ljava/util/Date;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lio/sentry/android/replay/n;->a:Lio/sentry/android/replay/ReplayIntegration;

    iget-object v0, v0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/m;

    iget-wide v1, p0, Lio/sentry/android/replay/n;->b:J

    iget-object v3, p0, Lio/sentry/android/replay/n;->c:Lio/sentry/protocol/w;

    invoke-virtual {v0, v1, v2, v3}, Lio/sentry/android/replay/m;->c(JLio/sentry/protocol/w;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, v0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    iget-object v1, p0, Lio/sentry/android/replay/n;->d:LYE1;

    iget-object v2, v1, LYE1;->a:Ljava/lang/Object;

    if-ne v0, v2, :cond_0

    check-cast v2, Lio/sentry/android/replay/capture/k;

    check-cast v2, Lio/sentry/android/replay/capture/c;

    invoke-virtual {v2}, Lio/sentry/android/replay/capture/c;->i()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {v2, v0}, Lio/sentry/android/replay/capture/c;->k(I)V

    iget-object v0, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/capture/k;

    iget-object v2, p0, Lio/sentry/android/replay/n;->e:Ljava/util/Date;

    check-cast v0, Lio/sentry/android/replay/capture/c;

    invoke-virtual {v0, v2}, Lio/sentry/android/replay/capture/c;->m(Ljava/util/Date;)V

    iget-object v0, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/capture/k;

    check-cast v0, Lio/sentry/android/replay/capture/c;

    iget-object v1, v0, Lio/sentry/android/replay/capture/c;->p:Lio/sentry/android/replay/capture/b;

    sget-object v2, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v3, 0x6

    aget-object v2, v2, v3

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v0, v2, v3}, Lio/sentry/android/replay/capture/b;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
