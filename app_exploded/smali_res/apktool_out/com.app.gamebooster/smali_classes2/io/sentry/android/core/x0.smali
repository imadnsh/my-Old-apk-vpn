.class public final synthetic Lio/sentry/android/core/x0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/R1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lio/sentry/android/core/x0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 3

    iget v0, p0, Lio/sentry/android/core/x0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, Lio/sentry/U2;->getBeforeSend()Lio/sentry/H2;

    move-result-object v0

    new-instance v1, Lcl2;

    const/16 v2, 0x1d

    invoke-direct {v1, v0, v2}, Lcl2;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v1}, Lio/sentry/U2;->setBeforeSend(Lio/sentry/H2;)V

    return-void

    :pswitch_0
    sget-object v0, Lio/sentry/react/g;->q:Lio/sentry/react/b;

    invoke-virtual {p1, v0}, Lio/sentry/U2;->setLogger(Lio/sentry/ILogger;)V

    return-void

    :pswitch_1
    sget-object p1, Lio/sentry/android/core/z0;->b:Lio/sentry/util/a;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
