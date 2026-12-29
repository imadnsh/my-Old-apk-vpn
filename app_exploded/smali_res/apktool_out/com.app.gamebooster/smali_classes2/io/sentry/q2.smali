.class public final Lio/sentry/q2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/c2;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lio/sentry/q2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final now()Lio/sentry/b2;
    .locals 1

    iget v0, p0, Lio/sentry/q2;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lio/sentry/C2;

    invoke-direct {v0}, Lio/sentry/C2;-><init>()V

    return-object v0

    :pswitch_0
    new-instance v0, Lio/sentry/p2;

    invoke-direct {v0}, Lio/sentry/p2;-><init>()V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
