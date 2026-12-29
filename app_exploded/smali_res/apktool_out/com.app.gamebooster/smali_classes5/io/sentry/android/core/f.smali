.class public final synthetic Lio/sentry/android/core/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/android/core/ActivityLifecycleIntegration;

.field public final synthetic c:Lio/sentry/p0;

.field public final synthetic d:Lio/sentry/p0;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/p0;Lio/sentry/p0;I)V
    .locals 0

    iput p4, p0, Lio/sentry/android/core/f;->a:I

    iput-object p1, p0, Lio/sentry/android/core/f;->b:Lio/sentry/android/core/ActivityLifecycleIntegration;

    iput-object p2, p0, Lio/sentry/android/core/f;->c:Lio/sentry/p0;

    iput-object p3, p0, Lio/sentry/android/core/f;->d:Lio/sentry/p0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Lio/sentry/android/core/f;->a:I

    iget-object v1, p0, Lio/sentry/android/core/f;->d:Lio/sentry/p0;

    iget-object v2, p0, Lio/sentry/android/core/f;->c:Lio/sentry/p0;

    iget-object v3, p0, Lio/sentry/android/core/f;->b:Lio/sentry/android/core/ActivityLifecycleIntegration;

    packed-switch v0, :pswitch_data_0

    sget v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->v:I

    invoke-virtual {v3, v2, v1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->i(Lio/sentry/p0;Lio/sentry/p0;)V

    return-void

    :pswitch_0
    sget v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->v:I

    invoke-virtual {v3, v2, v1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->i(Lio/sentry/p0;Lio/sentry/p0;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
