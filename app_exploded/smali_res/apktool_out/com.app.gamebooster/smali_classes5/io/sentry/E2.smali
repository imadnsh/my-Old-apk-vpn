.class public final synthetic Lio/sentry/E2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/util/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/U2;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/U2;I)V
    .locals 0

    iput p2, p0, Lio/sentry/E2;->a:I

    iput-object p1, p0, Lio/sentry/E2;->b:Lio/sentry/U2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final e()Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lio/sentry/E2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/E2;->b:Lio/sentry/U2;

    invoke-static {v0}, Lio/sentry/U2;->b(Lio/sentry/U2;)Lio/sentry/D;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Lio/sentry/N0;

    iget-object v1, p0, Lio/sentry/E2;->b:Lio/sentry/U2;

    invoke-direct {v0, v1}, Lio/sentry/N0;-><init>(Lio/sentry/U2;)V

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lio/sentry/E2;->b:Lio/sentry/U2;

    invoke-static {v0}, Lio/sentry/U2;->a(Lio/sentry/U2;)Lio/sentry/C;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
