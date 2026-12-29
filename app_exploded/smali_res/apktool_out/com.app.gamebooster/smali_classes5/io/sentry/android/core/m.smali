.class public final Lio/sentry/android/core/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/android/core/F;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/F;I)V
    .locals 0

    iput p2, p0, Lio/sentry/android/core/m;->a:I

    iput-object p1, p0, Lio/sentry/android/core/m;->b:Lio/sentry/android/core/F;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Lio/sentry/android/core/m;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/core/m;->b:Lio/sentry/android/core/F;

    check-cast v0, Lio/sentry/android/core/p;

    const-wide/16 v1, 0x1388

    invoke-virtual {v0, v1, v2}, LXx2;->a(J)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/core/m;->b:Lio/sentry/android/core/F;

    check-cast v0, Lio/sentry/android/core/n;

    const-wide/16 v1, 0x1388

    invoke-virtual {v0, v1, v2}, Lio/sentry/logger/d;->a(J)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
