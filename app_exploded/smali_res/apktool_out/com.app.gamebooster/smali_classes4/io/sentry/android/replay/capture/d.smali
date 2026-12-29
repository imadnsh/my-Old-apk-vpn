.class public final Lio/sentry/android/replay/capture/d;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lio/sentry/android/replay/capture/e;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/replay/capture/e;I)V
    .locals 0

    iput p2, p0, Lio/sentry/android/replay/capture/d;->i:I

    iput-object p1, p0, Lio/sentry/android/replay/capture/d;->j:Lio/sentry/android/replay/capture/e;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lio/sentry/android/replay/capture/d;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lio/sentry/android/replay/capture/j;

    const-string v0, "segment"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lio/sentry/android/replay/capture/h;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/sentry/android/replay/capture/d;->j:Lio/sentry/android/replay/capture/e;

    iget-object v1, v0, Lio/sentry/android/replay/capture/e;->y:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Lio/sentry/android/replay/capture/c;->i()I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {v0, p1}, Lio/sentry/android/replay/capture/c;->k(I)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Lio/sentry/android/replay/capture/j;

    const-string v0, "segment"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lio/sentry/android/replay/capture/h;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lio/sentry/android/replay/capture/d;->j:Lio/sentry/android/replay/capture/e;

    iget-object v1, v0, Lio/sentry/android/replay/capture/e;->y:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Lio/sentry/android/replay/capture/c;->i()I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {v0, p1}, Lio/sentry/android/replay/capture/c;->k(I)V

    :cond_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
