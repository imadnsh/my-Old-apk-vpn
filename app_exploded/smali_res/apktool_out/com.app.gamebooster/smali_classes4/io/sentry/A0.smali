.class public final synthetic Lio/sentry/A0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/D0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/L0;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/L0;I)V
    .locals 0

    iput p2, p0, Lio/sentry/A0;->a:I

    iput-object p1, p0, Lio/sentry/A0;->b:Lio/sentry/L0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final g()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lio/sentry/A0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/A0;->b:Lio/sentry/L0;

    invoke-virtual {v0}, Lio/sentry/L0;->g()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lio/sentry/A0;->b:Lio/sentry/L0;

    invoke-virtual {v0}, Lio/sentry/L0;->nextString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
