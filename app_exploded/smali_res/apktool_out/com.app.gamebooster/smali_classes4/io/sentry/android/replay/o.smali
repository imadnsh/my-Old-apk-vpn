.class public final Lio/sentry/android/replay/o;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Lio/sentry/android/replay/ReplayIntegration;

.field public final synthetic j:J

.field public final synthetic k:Lio/sentry/protocol/w;

.field public final synthetic l:LYE1;


# direct methods
.method public constructor <init>(Lio/sentry/android/replay/ReplayIntegration;JLio/sentry/protocol/w;LYE1;)V
    .locals 0

    iput-object p1, p0, Lio/sentry/android/replay/o;->i:Lio/sentry/android/replay/ReplayIntegration;

    iput-wide p2, p0, Lio/sentry/android/replay/o;->j:J

    iput-object p4, p0, Lio/sentry/android/replay/o;->k:Lio/sentry/protocol/w;

    iput-object p5, p0, Lio/sentry/android/replay/o;->l:LYE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v6, p1

    check-cast v6, Ljava/util/Date;

    const-string p1, "newTimestamp"

    invoke-static {v6, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lio/sentry/android/replay/o;->i:Lio/sentry/android/replay/ReplayIntegration;

    iget-object p1, v1, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    new-instance v0, Lio/sentry/android/replay/n;

    iget-wide v2, p0, Lio/sentry/android/replay/o;->j:J

    iget-object v4, p0, Lio/sentry/android/replay/o;->k:Lio/sentry/protocol/w;

    iget-object v5, p0, Lio/sentry/android/replay/o;->l:LYE1;

    invoke-direct/range {v0 .. v6}, Lio/sentry/android/replay/n;-><init>(Lio/sentry/android/replay/ReplayIntegration;JLio/sentry/protocol/w;LYE1;Ljava/util/Date;)V

    invoke-virtual {p1, v0}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
